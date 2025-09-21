package com.crimemapper.controller;

import com.crimemapper.service.CrimePredictionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/ai")
public class AIController {
    
    @Autowired
    private CrimePredictionService predictionService;
    
    @PostMapping("/predict")
    public ResponseEntity<Map<String, Object>> predictCrimeRisk(
            @RequestParam Double latitude,
            @RequestParam Double longitude,
            @RequestParam(required = false) String dateTime,
            @RequestParam(required = false) String areaName) {
        
        LocalDateTime date = dateTime != null ? LocalDateTime.parse(dateTime) : LocalDateTime.now();
        String area = areaName != null ? areaName : "Unknown";
        
        Map<String, Object> prediction = predictionService.predictCrimeRisk(latitude, longitude, date, area);
        return ResponseEntity.ok(prediction);
    }
    
    @GetMapping("/area-analysis/{areaName}")
    public ResponseEntity<Map<String, Object>> getAreaSafetyAnalysis(@PathVariable String areaName) {
        Map<String, Object> analysis = predictionService.getAreaSafetyAnalysis(areaName);
        return ResponseEntity.ok(analysis);
    }
    
    @PostMapping("/train-model")
    public ResponseEntity<String> trainModel() {
        predictionService.trainModel();
        return ResponseEntity.ok("Model training initiated");
    }
}
