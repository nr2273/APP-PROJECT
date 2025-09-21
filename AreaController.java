package com.crimemapper.controller;

import com.crimemapper.entity.Area;
import com.crimemapper.service.AreaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/areas")
public class AreaController {
    
    @Autowired
    private AreaService areaService;
    
    @GetMapping
    public ResponseEntity<List<Area>> getAllAreas() {
        List<Area> areas = areaService.getAllAreas();
        return ResponseEntity.ok(areas);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Area> getAreaById(@PathVariable Long id) {
        Optional<Area> area = areaService.getAreaById(id);
        return area.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<Area> getAreaByName(@PathVariable String name) {
        Optional<Area> area = areaService.getAreaByName(name);
        return area.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/district/{district}")
    public ResponseEntity<List<Area>> getAreasByDistrict(@PathVariable String district) {
        List<Area> areas = areaService.getAreasByDistrict(district);
        return ResponseEntity.ok(areas);
    }
    
    @GetMapping("/city/{city}")
    public ResponseEntity<List<Area>> getAreasByCity(@PathVariable String city) {
        List<Area> areas = areaService.getAreasByCity(city);
        return ResponseEntity.ok(areas);
    }
    
    @GetMapping("/radius")
    public ResponseEntity<List<Area>> getAreasInRadius(
            @RequestParam Double latitude,
            @RequestParam Double longitude,
            @RequestParam Double radiusKm) {
        List<Area> areas = areaService.getAreasInRadius(latitude, longitude, radiusKm);
        return ResponseEntity.ok(areas);
    }
    
    @GetMapping("/safest")
    public ResponseEntity<List<Area>> getSafestAreas(@RequestParam(defaultValue = "70.0") Double minScore) {
        List<Area> areas = areaService.getSafestAreas(minScore);
        return ResponseEntity.ok(areas);
    }
    
    @GetMapping("/least-safe")
    public ResponseEntity<List<Area>> getLeastSafeAreas(@RequestParam(defaultValue = "30.0") Double maxScore) {
        List<Area> areas = areaService.getLeastSafeAreas(maxScore);
        return ResponseEntity.ok(areas);
    }
    
    @PostMapping
    public ResponseEntity<Area> createArea(@RequestBody Area area) {
        Area createdArea = areaService.createArea(area);
        return ResponseEntity.ok(createdArea);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Area> updateArea(@PathVariable Long id, @RequestBody Area area) {
        Optional<Area> existingArea = areaService.getAreaById(id);
        if (!existingArea.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        area.setId(id);
        Area updatedArea = areaService.updateArea(area);
        return ResponseEntity.ok(updatedArea);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArea(@PathVariable Long id) {
        Optional<Area> area = areaService.getAreaById(id);
        if (!area.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        areaService.deleteArea(id);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/update-safety-scores")
    public ResponseEntity<String> updateSafetyScores() {
        areaService.updateAreaSafetyScores();
        return ResponseEntity.ok("Safety scores updated successfully");
    }
}
