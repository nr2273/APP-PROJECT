package com.crimemapper.repository;

import com.crimemapper.entity.Area;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AreaRepository extends JpaRepository<Area, Long> {
    
    Optional<Area> findByName(String name);
    
    List<Area> findByDistrict(String district);
    
    List<Area> findByCity(String city);
    
    @Query("SELECT a FROM Area a WHERE " +
           "6371 * acos(cos(radians(:lat)) * cos(radians(a.centerLatitude)) * " +
           "cos(radians(a.centerLongitude) - radians(:lng)) + " +
           "sin(radians(:lat)) * sin(radians(a.centerLatitude))) <= :radiusKm")
    List<Area> findAreasWithinRadius(@Param("lat") Double latitude, 
                                    @Param("lng") Double longitude, 
                                    @Param("radiusKm") Double radiusKm);
    
    @Query("SELECT a FROM Area a WHERE a.safetyScore >= :minScore ORDER BY a.safetyScore DESC")
    List<Area> findSafestAreas(@Param("minScore") Double minScore);
    
    @Query("SELECT a FROM Area a WHERE a.safetyScore <= :maxScore ORDER BY a.safetyScore ASC")
    List<Area> findLeastSafeAreas(@Param("maxScore") Double maxScore);
}
