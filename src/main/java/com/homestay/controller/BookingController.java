package com.homestay.controller;

import com.homestay.dto.BookingDto;
import com.homestay.entity.Booking;
import com.homestay.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;
    public BookingController(BookingService bookingService) { this.bookingService = bookingService; }

    @PostMapping
    @PreAuthorize("hasRole('TOURIST')")
    public ResponseEntity<BookingDto.Response> create(@Valid @RequestBody BookingDto.Request req, Principal principal) {
        return ResponseEntity.ok(bookingService.create(req, principal.getName()));
    }

    @GetMapping("/my-bookings")
    @PreAuthorize("hasRole('TOURIST')")
    public ResponseEntity<List<BookingDto.Response>> myBookings(Principal principal) {
        return ResponseEntity.ok(bookingService.getMyBookings(principal.getName()));
    }

    @GetMapping("/host-bookings")
    @PreAuthorize("hasRole('HOST')")
    public ResponseEntity<List<BookingDto.Response>> hostBookings(Principal principal) {
        return ResponseEntity.ok(bookingService.getHostBookings(principal.getName()));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<BookingDto.Response> updateStatus(@PathVariable Long id,
                                                             @RequestParam Booking.Status status, Principal principal) {
        return ResponseEntity.ok(bookingService.updateStatus(id, status, principal.getName()));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<BookingDto.Response>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }
}
