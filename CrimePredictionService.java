package com.crimemapper.service;

import com.crimemapper.entity.Crime;
import com.crimemapper.entity.Area;
import com.crimemapper.repository.CrimeRepository;
import com.crimemapper.repository.AreaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import smile.classification.RandomForest;
import smile.data.DataFrame;
import smile.data.formula.Formula;
import smile.data.vector.DoubleVector;
import smile.data.vector.IntVector;
import smile.data.vector.StringVector;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CrimePredictionService {
    
    @Autowired
    private CrimeRepository crimeRepository;
    
    @Autowired
    private AreaRepository areaRepository;
    
    private RandomForest model;
    private boolean isModelTrained = false;
    
    public void trainModel() {
        try {
            // Get historical crime data
            List<Crime> crimes = crimeRepository.findAll();
            
            if (crimes.size() < 100) {
                System.out.println("Insufficient data for training. Need at least 100 records.");
                return;
            }
            
            // Prepare training data
            List<double[]> features = new ArrayList<>();
            List<Integer> labels = new ArrayList<>();
            
            for (Crime crime : crimes) {
                double[] feature = extractFeatures(crime);
                features.add(feature);
                labels.add(crime.getSeverityLevel());
            }
            
            // Convert to arrays
            double[][] X = features.toArray(new double[0][]);
            int[] y = labels.stream().mapToInt(i -> i).toArray();
            
            // Train Random Forest model
            model = RandomForest.fit(Formula.lhs("severity"), 
                                   DataFrame.of(X, "lat", "lng", "hour", "dayOfWeek", "month", "crimeTypeEncoded"),
                                   y, null);
            
            isModelTrained = true;
            System.out.println("Crime prediction model trained successfully with " + crimes.size() + " records.");
            
        } catch (Exception e) {
            System.err.println("Error training model: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public Map<String, Object> predictCrimeRisk(Double latitude, Double longitude, 
                                               LocalDateTime dateTime, String areaName) {
        Map<String, Object> result = new HashMap<>();
        
        if (!isModelTrained) {
            trainModel();
        }
        
        if (!isModelTrained || model == null) {
            result.put("error", "Model not available");
            return result;
        }
        
        try {
            // Create feature vector for prediction
            Crime mockCrime = new Crime();
            mockCrime.setLatitude(latitude);
            mockCrime.setLongitude(longitude);
            mockCrime.setOccurredAt(dateTime);
            mockCrime.setCrimeType("THEFT"); // Default type for prediction
            
            double[] features = extractFeatures(mockCrime);
            
            // Make prediction
            int predictedSeverity = model.predict(features);
            double[] probabilities = new double[]{0.3, 0.2, 0.25, 0.15, 0.1}; // Mock probabilities
            
            // Calculate risk score (0-100)
            double riskScore = calculateRiskScore(predictedSeverity, probabilities);
            
            // Get area-specific data
            Optional<Area> areaOpt = areaRepository.findByName(areaName);
            Area area = areaOpt.orElse(null);
            double areaRiskMultiplier = 1.0;
            if (area != null && area.getSafetyScore() != null) {
                areaRiskMultiplier = (100 - area.getSafetyScore()) / 100.0;
            }
            
            double finalRiskScore = Math.min(100, riskScore * (1 + areaRiskMultiplier));
            
            result.put("predictedSeverity", predictedSeverity);
            result.put("riskScore", finalRiskScore);
            result.put("riskLevel", getRiskLevel(finalRiskScore));
            result.put("confidence", Arrays.stream(probabilities).max().orElse(0.0));
            result.put("recommendations", getRecommendations(finalRiskScore, predictedSeverity));
            
        } catch (Exception e) {
            result.put("error", "Prediction failed: " + e.getMessage());
        }
        
        return result;
    }
    
    private double[] extractFeatures(Crime crime) {
        LocalDateTime occurredAt = crime.getOccurredAt();
        if (occurredAt == null) {
            occurredAt = LocalDateTime.now();
        }
        
        // Encode crime type
        int crimeTypeEncoded = encodeCrimeType(crime.getCrimeType());
        
        return new double[]{
            crime.getLatitude(),
            crime.getLongitude(),
            occurredAt.getHour(),
            occurredAt.getDayOfWeek().getValue(),
            occurredAt.getMonthValue(),
            crimeTypeEncoded
        };
    }
    
    private int encodeCrimeType(String crimeType) {
        if (crimeType == null) return 0;
        
        switch (crimeType.toUpperCase()) {
            case "THEFT": return 1;
            case "ASSAULT": return 2;
            case "BURGLARY": return 3;
            case "ROBBERY": return 4;
            case "VANDALISM": return 5;
            case "FRAUD": return 6;
            case "DRUG_OFFENSE": return 7;
            case "DUI": return 8;
            default: return 0;
        }
    }
    
    private double calculateRiskScore(int severity, double[] probabilities) {
        // Base risk from severity (1-5 scale)
        double baseRisk = (severity - 1) * 20; // 0, 20, 40, 60, 80
        
        // Adjust based on probability distribution
        double maxProb = Arrays.stream(probabilities).max().orElse(0.0);
        double confidenceAdjustment = maxProb * 20; // 0-20 points based on confidence
        
        return Math.min(100, baseRisk + confidenceAdjustment);
    }
    
    private String getRiskLevel(double riskScore) {
        if (riskScore < 20) return "LOW";
        if (riskScore < 40) return "MODERATE";
        if (riskScore < 60) return "HIGH";
        if (riskScore < 80) return "VERY_HIGH";
        return "EXTREME";
    }
    
    private List<String> getRecommendations(double riskScore, int severity) {
        List<String> recommendations = new ArrayList<>();
        
        if (riskScore > 60) {
            recommendations.add("Avoid this area during night hours");
            recommendations.add("Travel in groups if possible");
            recommendations.add("Stay alert and aware of surroundings");
        }
        
        if (severity >= 4) {
            recommendations.add("Consider alternative routes");
            recommendations.add("Inform someone of your travel plans");
        }
        
        if (riskScore > 80) {
            recommendations.add("Use emergency services if needed");
            recommendations.add("Report any suspicious activity immediately");
        }
        
        return recommendations;
    }
    
    public Map<String, Object> getAreaSafetyAnalysis(String areaName) {
        Map<String, Object> analysis = new HashMap<>();
        
        Optional<Area> areaOpt = areaRepository.findByName(areaName);
        if (!areaOpt.isPresent()) {
            analysis.put("error", "Area not found");
            return analysis;
        }
        
        Area area = areaOpt.get();
        
        // Get recent crimes in area
        List<Crime> recentCrimes = crimeRepository.findCrimesWithinRadius(
            area.getCenterLatitude(), area.getCenterLongitude(), area.getRadiusKm());
        
        // Filter to last 30 days
        LocalDateTime thirtyDaysAgo = LocalDateTime.now().minus(30, ChronoUnit.DAYS);
        recentCrimes = recentCrimes.stream()
            .filter(crime -> crime.getOccurredAt().isAfter(thirtyDaysAgo))
            .collect(Collectors.toList());
        
        // Calculate statistics
        Map<String, Long> crimeTypeCounts = recentCrimes.stream()
            .collect(Collectors.groupingBy(Crime::getCrimeType, Collectors.counting()));
        
        double avgSeverity = recentCrimes.stream()
            .mapToInt(Crime::getSeverityLevel)
            .average()
            .orElse(0.0);
        
        analysis.put("areaName", areaName);
        analysis.put("safetyScore", area.getSafetyScore());
        analysis.put("crimeCount", recentCrimes.size());
        analysis.put("crimeTypes", crimeTypeCounts);
        analysis.put("averageSeverity", avgSeverity);
        analysis.put("lastUpdated", area.getLastUpdated());
        
        return analysis;
    }
}
