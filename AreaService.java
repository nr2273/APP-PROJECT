package com.crimemapper.service;

import com.crimemapper.entity.Area;
import com.crimemapper.entity.Crime;
import com.crimemapper.repository.AreaRepository;
import com.crimemapper.repository.CrimeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AreaService {
    
    @Autowired
    private AreaRepository areaRepository;
    
    @Autowired
    private CrimeRepository crimeRepository;
    
    public Area createArea(Area area) {
        return areaRepository.save(area);
    }
    
    public List<Area> getAllAreas() {
        return areaRepository.findAll();
    }
    
    public Optional<Area> getAreaById(Long id) {
        return areaRepository.findById(id);
    }
    
    public Optional<Area> getAreaByName(String name) {
        return areaRepository.findByName(name);
    }
    
    public List<Area> getAreasByDistrict(String district) {
        return areaRepository.findByDistrict(district);
    }
    
    public List<Area> getAreasByCity(String city) {
        return areaRepository.findByCity(city);
    }
    
    public List<Area> getAreasInRadius(Double latitude, Double longitude, Double radiusKm) {
        return areaRepository.findAreasWithinRadius(latitude, longitude, radiusKm);
    }
    
    public List<Area> getSafestAreas(Double minScore) {
        return areaRepository.findSafestAreas(minScore);
    }
    
    public List<Area> getLeastSafeAreas(Double maxScore) {
        return areaRepository.findLeastSafeAreas(maxScore);
    }
    
    public Area updateArea(Area area) {
        return areaRepository.save(area);
    }
    
    public void deleteArea(Long id) {
        areaRepository.deleteById(id);
    }
    
    public void updateAreaSafetyScores() {
        List<Area> areas = areaRepository.findAll();
        
        for (Area area : areas) {
            updateAreaSafetyScore(area);
        }
    }
    
    private void updateAreaSafetyScore(Area area) {
        // Get crimes in this area within the last 30 days
        LocalDateTime thirtyDaysAgo = LocalDateTime.now().minusDays(30);
        List<Crime> recentCrimes = crimeRepository.findCrimesWithinRadius(
            area.getCenterLatitude(), area.getCenterLongitude(), area.getRadiusKm());
        
        recentCrimes = recentCrimes.stream()
            .filter(crime -> crime.getOccurredAt().isAfter(thirtyDaysAgo))
            .collect(java.util.stream.Collectors.toList());
        
        // Calculate safety score based on crime density and severity
        double crimeDensity = recentCrimes.size() / (area.getRadiusKm() * area.getRadiusKm() * Math.PI);
        double avgSeverity = recentCrimes.stream()
            .mapToInt(Crime::getSeverityLevel)
            .average()
            .orElse(0.0);
        
        // Calculate safety score (0-100, higher is safer)
        double safetyScore = Math.max(0, 100 - (crimeDensity * 10) - (avgSeverity * 15));
        
        area.setSafetyScore(safetyScore);
        area.setCrimeDensity(crimeDensity);
        area.setLastUpdated(LocalDateTime.now());
        
        areaRepository.save(area);
    }
}
