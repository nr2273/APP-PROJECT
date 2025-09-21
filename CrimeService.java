package com.crimemapper.service;

import com.crimemapper.entity.Crime;
import com.crimemapper.entity.User;
import com.crimemapper.repository.CrimeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CrimeService {
    
    @Autowired
    private CrimeRepository crimeRepository;
    
    public Crime createCrime(Crime crime, User reportedBy) {
        crime.setReportedBy(reportedBy);
        if (crime.getOccurredAt() == null) {
            crime.setOccurredAt(LocalDateTime.now());
        }
        return crimeRepository.save(crime);
    }
    
    public List<Crime> getAllCrimes() {
        return crimeRepository.findAll();
    }
    
    public Optional<Crime> getCrimeById(Long id) {
        return crimeRepository.findById(id);
    }
    
    public List<Crime> getCrimesByType(String crimeType) {
        return crimeRepository.findByCrimeType(crimeType);
    }
    
    public List<Crime> getCrimesByDistrict(String district) {
        return crimeRepository.findByDistrict(district);
    }
    
    public List<Crime> getCrimesByCity(String city) {
        return crimeRepository.findByCity(city);
    }
    
    public List<Crime> getCrimesInRadius(Double latitude, Double longitude, Double radiusKm) {
        return crimeRepository.findCrimesWithinRadius(latitude, longitude, radiusKm);
    }
    
    public List<Crime> getCrimesInBounds(Double minLat, Double maxLat, Double minLng, Double maxLng) {
        return crimeRepository.findCrimesInBounds(minLat, maxLat, minLng, maxLng);
    }
    
    public List<Crime> getCrimesByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return crimeRepository.findByOccurredAtBetween(startDate, endDate);
    }
    
    public List<Crime> getVerifiedCrimes() {
        return crimeRepository.findByIsVerified(true);
    }
    
    public List<Crime> getUnverifiedCrimes() {
        return crimeRepository.findByIsVerified(false);
    }
    
    public Crime updateCrime(Crime crime) {
        return crimeRepository.save(crime);
    }
    
    public void deleteCrime(Long id) {
        crimeRepository.deleteById(id);
    }
    
    public List<Object[]> getCrimeTypeStatistics() {
        return crimeRepository.getCrimeTypeStatistics();
    }
    
    public List<Object[]> getDistrictStatistics() {
        return crimeRepository.getDistrictStatistics();
    }
}
