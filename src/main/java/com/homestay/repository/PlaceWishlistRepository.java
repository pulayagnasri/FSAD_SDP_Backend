package com.homestay.repository;

import com.homestay.entity.PlaceWishlist;
import com.homestay.entity.TouristPlace;
import com.homestay.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PlaceWishlistRepository extends JpaRepository<PlaceWishlist, Long> {
    List<PlaceWishlist> findByUser(User user);
    Optional<PlaceWishlist> findByUserAndPlace(User user, TouristPlace place);
    boolean existsByUserAndPlace(User user, TouristPlace place);
}
