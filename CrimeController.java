package com.crimemapper.controller;

import com.crimemapper.dto.CrimeReportRequest;
import com.crimemapper.entity.Crime;
import com.crimemapper.entity.User;
import com.crimemapper.security.UserPrincipal;
import com.crimemapper.service.CrimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/crimes")
public class CrimeController {
    
    @Autowired
    private CrimeService crimeService;
    
    @GetMapping
    public ResponseEntity<List<Crime>> getAllCrimes() {
        List<Crime> crimes = crimeService.getAllCrimes();
        return ResponseEntity.ok(crimes);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Crime> getCrimeById(@PathVariable Long id) {
        Optional<Crime> crime = crimeService.getCrimeById(id);
        return crime.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/type/{crimeType}")
    public ResponseEntity<List<Crime>> getCrimesByType(@PathVariable String crimeType) {
        List<Crime> crimes = crimeService.getCrimesByType(crimeType);
        return ResponseEntity.ok(crimes);
    }
    
    @GetMapping("/district/{district}")
    public ResponseEntity<List<Crime>> getCrimesByDistrict(@PathVariable String district) {
        List<Crime> crimes = crimeService.getCrimesByDistrict(district);
        return ResponseEntity.ok(crimes);
    }
    
    @GetMapping("/city/{city}")
    public ResponseEntity<List<Crime>> getCrimesByCity(@PathVariable String city) {
        List<Crime> crimes = crimeService.getCrimesByCity(city);
        return ResponseEntity.ok(crimes);
    }
    
    @GetMapping("/radius")
    public ResponseEntity<List<Crime>> getCrimesInRadius(
            @RequestParam Double latitude,
            @RequestParam Double longitude,
            @RequestParam Double radiusKm) {
        List<Crime> crimes = crimeService.getCrimesInRadius(latitude, longitude, radiusKm);
        return ResponseEntity.ok(crimes);
    }
    
    @GetMapping("/bounds")
    public ResponseEntity<List<Crime>> getCrimesInBounds(
            @RequestParam Double minLat,
            @RequestParam Double maxLat,
            @RequestParam Double minLng,
            @RequestParam Double maxLng) {
        List<Crime> crimes = crimeService.getCrimesInBounds(minLat, maxLat, minLng, maxLng);
        return ResponseEntity.ok(crimes);
    }
    
    @GetMapping("/date-range")
    public ResponseEntity<List<Crime>> getCrimesByDateRange(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        LocalDateTime start = LocalDateTime.parse(startDate);
        LocalDateTime end = LocalDateTime.parse(endDate);
        List<Crime> crimes = crimeService.getCrimesByDateRange(start, end);
        return ResponseEntity.ok(crimes);
    }
    
    @PostMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<Crime> createCrime(@Valid @RequestBody CrimeReportRequest request,
                                           Authentication authentication) {
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        User user = new User();
        user.setId(userPrincipal.getId());
        
        Crime crime = new Crime();
        crime.setLatitude(request.getLatitude());
        crime.setLongitude(request.getLongitude());
        crime.setCrimeType(request.getCrimeType());
        crime.setDescription(request.getDescription());
        crime.setSeverityLevel(request.getSeverityLevel());
        crime.setOccurredAt(request.getOccurredAt() != null ? request.getOccurredAt() : LocalDateTime.now());
        crime.setAddress(request.getAddress());
        crime.setDistrict(request.getDistrict());
        crime.setCity(request.getCity());
        
        Crime createdCrime = crimeService.createCrime(crime, user);
        return ResponseEntity.ok(createdCrime);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Crime> updateCrime(@PathVariable Long id, @Valid @RequestBody Crime crime) {
        Optional<Crime> existingCrime = crimeService.getCrimeById(id);
        if (!existingCrime.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        crime.setId(id);
        Crime updatedCrime = crimeService.updateCrime(crime);
        return ResponseEntity.ok(updatedCrime);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteCrime(@PathVariable Long id) {
        Optional<Crime> crime = crimeService.getCrimeById(id);
        if (!crime.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        crimeService.deleteCrime(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/statistics/type")
    public ResponseEntity<List<Object[]>> getCrimeTypeStatistics() {
        List<Object[]> statistics = crimeService.getCrimeTypeStatistics();
        return ResponseEntity.ok(statistics);
    }
    
    @GetMapping("/statistics/district")
    public ResponseEntity<List<Object[]>> getDistrictStatistics() {
        List<Object[]> statistics = crimeService.getDistrictStatistics();
        return ResponseEntity.ok(statistics);
    }
}
