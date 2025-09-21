package com.crimemapper.repository;

import com.crimemapper.entity.Crime;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CrimeRepository extends JpaRepository<Crime, Long> {
    
    List<Crime> findByCrimeType(String crimeType);
    
    List<Crime> findByDistrict(String district);
    
    List<Crime> findByCity(String city);
    
    List<Crime> findByIsVerified(Boolean isVerified);
    
    @Query("SELECT c FROM Crime c WHERE c.occurredAt BETWEEN :startDate AND :endDate")
    List<Crime> findByOccurredAtBetween(@Param("startDate") LocalDateTime startDate, 
                                       @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT c FROM Crime c WHERE " +
           "6371 * acos(cos(radians(:lat)) * cos(radians(c.latitude)) * " +
           "cos(radians(c.longitude) - radians(:lng)) + " +
           "sin(radians(:lat)) * sin(radians(c.latitude))) <= :radiusKm")
    List<Crime> findCrimesWithinRadius(@Param("lat") Double latitude, 
                                      @Param("lng") Double longitude, 
                                      @Param("radiusKm") Double radiusKm);
    
    @Query("SELECT c FROM Crime c WHERE c.latitude BETWEEN :minLat AND :maxLat " +
           "AND c.longitude BETWEEN :minLng AND :maxLng")
    List<Crime> findCrimesInBounds(@Param("minLat") Double minLat, 
                                  @Param("maxLat") Double maxLat,
                                  @Param("minLng") Double minLng, 
                                  @Param("maxLng") Double maxLng);
    
    @Query("SELECT c.crimeType, COUNT(c) FROM Crime c GROUP BY c.crimeType")
    List<Object[]> getCrimeTypeStatistics();
    
    @Query("SELECT c.district, COUNT(c) FROM Crime c GROUP BY c.district")
    List<Object[]> getDistrictStatistics();
}
