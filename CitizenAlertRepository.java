package com.crimemapper.repository;

import com.crimemapper.entity.CitizenAlert;
import com.crimemapper.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CitizenAlertRepository extends JpaRepository<CitizenAlert, Long> {
    
    List<CitizenAlert> findByUser(User user);
    
    List<CitizenAlert> findByAlertType(String alertType);
    
    List<CitizenAlert> findByIsVerified(Boolean isVerified);
    
    List<CitizenAlert> findByStatus(CitizenAlert.AlertStatus status);
    
    @Query("SELECT a FROM CitizenAlert a WHERE a.reportedAt BETWEEN :startDate AND :endDate")
    List<CitizenAlert> findByReportedAtBetween(@Param("startDate") LocalDateTime startDate, 
                                              @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT a FROM CitizenAlert a WHERE " +
           "6371 * acos(cos(radians(:lat)) * cos(radians(a.latitude)) * " +
           "cos(radians(a.longitude) - radians(:lng)) + " +
           "sin(radians(:lat)) * sin(radians(a.latitude))) <= :radiusKm")
    List<CitizenAlert> findAlertsWithinRadius(@Param("lat") Double latitude, 
                                             @Param("lng") Double longitude, 
                                             @Param("radiusKm") Double radiusKm);
    
    @Query("SELECT a.alertType, COUNT(a) FROM CitizenAlert a GROUP BY a.alertType")
    List<Object[]> getAlertTypeStatistics();
}
