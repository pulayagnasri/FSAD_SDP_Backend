package com.homestay.repository;

import com.homestay.entity.TouristPlace;
import com.homestay.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface TouristPlaceRepository extends JpaRepository<TouristPlace, Long> {

    List<TouristPlace> findByGuide(User guide);

    List<TouristPlace> findByLocationContainingIgnoreCase(String location);

    // Find nearby places using Haversine formula (distance in km)
    @Query(value = "SELECT * FROM tourist_places t WHERE " +
           "(6371 * acos(cos(radians(:lat)) * cos(radians(t.latitude)) * " +
           "cos(radians(t.longitude) - radians(:lng)) + " +
           "sin(radians(:lat)) * sin(radians(t.latitude)))) < :radius",
           nativeQuery = true)
    List<TouristPlace> findNearbyPlaces(@Param("lat") Double lat,
                                        @Param("lng") Double lng,
                                        @Param("radius") Double radiusKm);
}
