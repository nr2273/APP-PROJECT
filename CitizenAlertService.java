package com.crimemapper.service;

import com.crimemapper.entity.CitizenAlert;
import com.crimemapper.entity.User;
import com.crimemapper.entity.Area;
import com.crimemapper.repository.CitizenAlertRepository;
import com.crimemapper.repository.AreaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CitizenAlertService {
    
    @Autowired
    private CitizenAlertRepository alertRepository;
    
    @Autowired
    private AreaRepository areaRepository;
    
    public CitizenAlert createAlert(CitizenAlert alert, User user) {
        alert.setUser(user);
        
        // Find the area this alert belongs to
        List<Area> nearbyAreas = areaRepository.findAreasWithinRadius(
            alert.getLatitude(), alert.getLongitude(), 5.0); // 5km radius
        
        if (!nearbyAreas.isEmpty()) {
            alert.setArea(nearbyAreas.get(0)); // Use the closest area
        }
        
        return alertRepository.save(alert);
    }
    
    public List<CitizenAlert> getAllAlerts() {
        return alertRepository.findAll();
    }
    
    public Optional<CitizenAlert> getAlertById(Long id) {
        return alertRepository.findById(id);
    }
    
    public List<CitizenAlert> getAlertsByUser(User user) {
        return alertRepository.findByUser(user);
    }
    
    public List<CitizenAlert> getAlertsByType(String alertType) {
        return alertRepository.findByAlertType(alertType);
    }
    
    public List<CitizenAlert> getVerifiedAlerts() {
        return alertRepository.findByIsVerified(true);
    }
    
    public List<CitizenAlert> getUnverifiedAlerts() {
        return alertRepository.findByIsVerified(false);
    }
    
    public List<CitizenAlert> getAlertsByStatus(CitizenAlert.AlertStatus status) {
        return alertRepository.findByStatus(status);
    }
    
    public List<CitizenAlert> getAlertsInRadius(Double latitude, Double longitude, Double radiusKm) {
        return alertRepository.findAlertsWithinRadius(latitude, longitude, radiusKm);
    }
    
    public List<CitizenAlert> getAlertsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return alertRepository.findByReportedAtBetween(startDate, endDate);
    }
    
    public CitizenAlert updateAlert(CitizenAlert alert) {
        return alertRepository.save(alert);
    }
    
    public void deleteAlert(Long id) {
        alertRepository.deleteById(id);
    }
    
    public CitizenAlert verifyAlert(Long alertId, User verifier) {
        Optional<CitizenAlert> alertOpt = alertRepository.findById(alertId);
        if (!alertOpt.isPresent()) {
            throw new RuntimeException("Alert not found");
        }
        
        CitizenAlert alert = alertOpt.get();
        alert.setIsVerified(true);
        alert.setVerifiedAt(LocalDateTime.now());
        alert.setStatus(CitizenAlert.AlertStatus.VERIFIED);
        alert.setVerificationCount(alert.getVerificationCount() + 1);
        
        return alertRepository.save(alert);
    }
    
    public CitizenAlert rejectAlert(Long alertId) {
        Optional<CitizenAlert> alertOpt = alertRepository.findById(alertId);
        if (!alertOpt.isPresent()) {
            throw new RuntimeException("Alert not found");
        }
        
        CitizenAlert alert = alertOpt.get();
        alert.setStatus(CitizenAlert.AlertStatus.REJECTED);
        
        return alertRepository.save(alert);
    }
    
    public List<Object[]> getAlertTypeStatistics() {
        return alertRepository.getAlertTypeStatistics();
    }
}
