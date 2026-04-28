package com.homestay.service;

import com.homestay.dto.BookingDto;
import com.homestay.entity.*;
import com.homestay.exception.*;
import com.homestay.repository.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final HomestayRepository homestayRepository;
    private final UserRepository userRepository;

    public BookingService(BookingRepository bookingRepository, HomestayRepository homestayRepository,
                          UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.homestayRepository = homestayRepository;
        this.userRepository = userRepository;
    }

    public BookingDto.Response create(BookingDto.Request req, String email) {
        User tourist = userRepository.findByEmail(email).orElseThrow();
        Homestay homestay = homestayRepository.findById(req.getHomestayId())
                .orElseThrow(() -> new ResourceNotFoundException("Homestay not found"));
        if (homestay.getStatus() != Homestay.Status.APPROVED || !homestay.isAvailable())
            throw new BadRequestException("Homestay is not available for booking");
        if (req.getCheckIn().isAfter(req.getCheckOut()) || req.getCheckIn().equals(req.getCheckOut()))
            throw new BadRequestException("Invalid check-in/check-out dates");
        if (bookingRepository.existsOverlappingBooking(homestay.getId(), req.getCheckIn(), req.getCheckOut()))
            throw new BadRequestException("Homestay is already booked for selected dates");

        long nights = ChronoUnit.DAYS.between(req.getCheckIn(), req.getCheckOut());
        BigDecimal totalPrice = homestay.getPrice().multiply(BigDecimal.valueOf(nights));

        Booking booking = Booking.builder().tourist(tourist).homestay(homestay)
                .checkIn(req.getCheckIn()).checkOut(req.getCheckOut()).totalPrice(totalPrice).build();
        return toResponse(bookingRepository.save(booking));
    }

    public BookingDto.Response updateStatus(Long id, Booking.Status status, String email) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
        boolean isHost = booking.getHomestay().getHost().getEmail().equals(email);
        boolean isTourist = booking.getTourist().getEmail().equals(email);
        if (!isHost && !isTourist) throw new BadRequestException("Not authorized");
        if (isTourist && status != Booking.Status.CANCELLED) throw new BadRequestException("Tourists can only cancel");
        booking.setStatus(status);
        return toResponse(bookingRepository.save(booking));
    }

    public List<BookingDto.Response> getMyBookings(String email) {
        User tourist = userRepository.findByEmail(email).orElseThrow();
        return bookingRepository.findByTourist(tourist).stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<BookingDto.Response> getHostBookings(String email) {
        User host = userRepository.findByEmail(email).orElseThrow();
        return bookingRepository.findByHost(host).stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<BookingDto.Response> getAllBookings() {
        return bookingRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    private BookingDto.Response toResponse(Booking b) {
        BookingDto.Response res = new BookingDto.Response();
        res.setId(b.getId());
        res.setHomestayId(b.getHomestay().getId());
        res.setHomestayTitle(b.getHomestay().getTitle());
        res.setHomestayLocation(b.getHomestay().getLocation());
        res.setTouristId(b.getTourist().getId());
        res.setTouristName(b.getTourist().getName());
        res.setCheckIn(b.getCheckIn()); res.setCheckOut(b.getCheckOut());
        res.setStatus(b.getStatus()); res.setTotalPrice(b.getTotalPrice());
        res.setCreatedAt(b.getCreatedAt());
        return res;
    }
}
