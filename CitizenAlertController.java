package com.crimemapper.controller;

import com.crimemapper.dto.CitizenAlertRequest;
import com.crimemapper.entity.CitizenAlert;
import com.crimemapper.entity.User;
import com.crimemapper.security.UserPrincipal;
import com.crimemapper.service.CitizenAlertService;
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
@RequestMapping("/api/alerts")
public class CitizenAlertController {
    
    @Autowired
    private CitizenAlertService alertService;
    
    @GetMapping
    public ResponseEntity<List<CitizenAlert>> getAllAlerts() {
        List<CitizenAlert> alerts = alertService.getAllAlerts();
        return ResponseEntity.ok(alerts);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CitizenAlert> getAlertById(@PathVariable Long id) {
        Optional<CitizenAlert> alert = alertService.getAlertById(id);
        return alert.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/user")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<List<CitizenAlert>> getAlertsByUser(Authentication authentication) {
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        User user = new User();
        user.setId(userPrincipal.getId());
        
        List<CitizenAlert> alerts = alertService.getAlertsByUser(user);
        return ResponseEntity.ok(alerts);
    }
    
    @GetMapping("/type/{alertType}")
    public ResponseEntity<List<CitizenAlert>> getAlertsByType(@PathVariable String alertType) {
        List<CitizenAlert> alerts = alertService.getAlertsByType(alertType);
        return ResponseEntity.ok(alerts);
    }
    
    @GetMapping("/verified")
    public ResponseEntity<List<CitizenAlert>> getVerifiedAlerts() {
        List<CitizenAlert> alerts = alertService.getVerifiedAlerts();
        return ResponseEntity.ok(alerts);
    }
    
    @GetMapping("/unverified")
    public ResponseEntity<List<CitizenAlert>> getUnverifiedAlerts() {
        List<CitizenAlert> alerts = alertService.getUnverifiedAlerts();
        return ResponseEntity.ok(alerts);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<CitizenAlert>> getAlertsByStatus(@PathVariable String status) {
        CitizenAlert.AlertStatus alertStatus = CitizenAlert.AlertStatus.valueOf(status.toUpperCase());
        List<CitizenAlert> alerts = alertService.getAlertsByStatus(alertStatus);
        return ResponseEntity.ok(alerts);
    }
    
    @GetMapping("/radius")
    public ResponseEntity<List<CitizenAlert>> getAlertsInRadius(
            @RequestParam Double latitude,
            @RequestParam Double longitude,
            @RequestParam Double radiusKm) {
        List<CitizenAlert> alerts = alertService.getAlertsInRadius(latitude, longitude, radiusKm);
        return ResponseEntity.ok(alerts);
    }
    
    @GetMapping("/date-range")
    public ResponseEntity<List<CitizenAlert>> getAlertsByDateRange(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        LocalDateTime start = LocalDateTime.parse(startDate);
        LocalDateTime end = LocalDateTime.parse(endDate);
        List<CitizenAlert> alerts = alertService.getAlertsByDateRange(start, end);
        return ResponseEntity.ok(alerts);
    }
    
    @PostMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<CitizenAlert> createAlert(@Valid @RequestBody CitizenAlertRequest request,
                                                  Authentication authentication) {
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        User user = new User();
        user.setId(userPrincipal.getId());
        
        CitizenAlert alert = new CitizenAlert();
        alert.setLatitude(request.getLatitude());
        alert.setLongitude(request.getLongitude());
        alert.setAlertType(request.getAlertType());
        alert.setDescription(request.getDescription());
        alert.setSeverityLevel(request.getSeverityLevel());
        alert.setAddress(request.getAddress());
        
        CitizenAlert createdAlert = alertService.createAlert(alert, user);
        return ResponseEntity.ok(createdAlert);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<CitizenAlert> updateAlert(@PathVariable Long id, @Valid @RequestBody CitizenAlert alert) {
        Optional<CitizenAlert> existingAlert = alertService.getAlertById(id);
        if (!existingAlert.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        alert.setId(id);
        CitizenAlert updatedAlert = alertService.updateAlert(alert);
        return ResponseEntity.ok(updatedAlert);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteAlert(@PathVariable Long id) {
        Optional<CitizenAlert> alert = alertService.getAlertById(id);
        if (!alert.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        alertService.deleteAlert(id);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/{id}/verify")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CitizenAlert> verifyAlert(@PathVariable Long id, Authentication authentication) {
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        User verifier = new User();
        verifier.setId(userPrincipal.getId());
        
        CitizenAlert verifiedAlert = alertService.verifyAlert(id, verifier);
        return ResponseEntity.ok(verifiedAlert);
    }
    
    @PostMapping("/{id}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CitizenAlert> rejectAlert(@PathVariable Long id) {
        CitizenAlert rejectedAlert = alertService.rejectAlert(id);
        return ResponseEntity.ok(rejectedAlert);
    }
    
    @GetMapping("/statistics/type")
    public ResponseEntity<List<Object[]>> getAlertTypeStatistics() {
        List<Object[]> statistics = alertService.getAlertTypeStatistics();
        return ResponseEntity.ok(statistics);
    }
}
