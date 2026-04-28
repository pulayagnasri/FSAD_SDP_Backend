package com.homestay.repository;

import com.homestay.entity.Homestay;
import com.homestay.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByHomestay(Homestay homestay);

    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.homestay.id = :homestayId")
    Double findAverageRatingByHomestayId(@Param("homestayId") Long homestayId);

    boolean existsByTouristIdAndHomestayId(Long touristId, Long homestayId);
}
