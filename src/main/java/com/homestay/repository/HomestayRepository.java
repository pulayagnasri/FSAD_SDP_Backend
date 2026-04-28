package com.homestay.repository;

import com.homestay.entity.Homestay;
import com.homestay.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

public interface HomestayRepository extends JpaRepository<Homestay, Long> {

    List<Homestay> findByHost(User host);

    List<Homestay> findByStatus(Homestay.Status status);

    @Query("SELECT h FROM Homestay h WHERE h.status = 'APPROVED' AND h.available = true " +
           "AND (:location IS NULL OR LOWER(h.location) LIKE LOWER(CONCAT('%', :location, '%'))) " +
           "AND (:minPrice IS NULL OR h.price >= :minPrice) " +
           "AND (:maxPrice IS NULL OR h.price <= :maxPrice) " +
           "AND (:amenities IS NULL OR LOWER(h.amenities) LIKE LOWER(CONCAT('%', :amenities, '%'))) " +
           "AND (:category IS NULL OR LOWER(h.category) = LOWER(:category))")
    List<Homestay> searchHomestays(@Param("location") String location,
                                   @Param("minPrice") BigDecimal minPrice,
                                   @Param("maxPrice") BigDecimal maxPrice,
                                   @Param("amenities") String amenities,
                                   @Param("category") String category);

    long countByStatus(Homestay.Status status);
}
