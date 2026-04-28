package com.homestay.repository;

import com.homestay.entity.Booking;
import com.homestay.entity.Homestay;
import com.homestay.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByTourist(User tourist);

    List<Booking> findByHomestay(Homestay homestay);

    @Query("SELECT b FROM Booking b WHERE b.homestay.host = :host")
    List<Booking> findByHost(@Param("host") User host);

    // Check for overlapping bookings (avoid double booking)
    @Query("SELECT COUNT(b) > 0 FROM Booking b WHERE b.homestay.id = :homestayId " +
           "AND b.status IN ('PENDING', 'CONFIRMED') " +
           "AND b.checkIn < :checkOut AND b.checkOut > :checkIn")
    boolean existsOverlappingBooking(@Param("homestayId") Long homestayId,
                                     @Param("checkIn") LocalDate checkIn,
                                     @Param("checkOut") LocalDate checkOut);
}
