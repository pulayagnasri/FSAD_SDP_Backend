package com.homestay.dto;

import com.homestay.entity.Booking;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class BookingDto {

    public static class Request {
        @NotNull private Long homestayId;
        @NotNull private LocalDate checkIn;
        @NotNull private LocalDate checkOut;

        public Long getHomestayId() { return homestayId; }
        public void setHomestayId(Long homestayId) { this.homestayId = homestayId; }
        public LocalDate getCheckIn() { return checkIn; }
        public void setCheckIn(LocalDate checkIn) { this.checkIn = checkIn; }
        public LocalDate getCheckOut() { return checkOut; }
        public void setCheckOut(LocalDate checkOut) { this.checkOut = checkOut; }
    }

    public static class Response {
        private Long id; private Long homestayId; private String homestayTitle;
        private String homestayLocation; private Long touristId; private String touristName;
        private LocalDate checkIn; private LocalDate checkOut;
        private Booking.Status status; private BigDecimal totalPrice; private LocalDateTime createdAt;

        public Long getId() { return id; } public void setId(Long id) { this.id = id; }
        public Long getHomestayId() { return homestayId; } public void setHomestayId(Long h) { this.homestayId = h; }
        public String getHomestayTitle() { return homestayTitle; } public void setHomestayTitle(String h) { this.homestayTitle = h; }
        public String getHomestayLocation() { return homestayLocation; } public void setHomestayLocation(String h) { this.homestayLocation = h; }
        public Long getTouristId() { return touristId; } public void setTouristId(Long t) { this.touristId = t; }
        public String getTouristName() { return touristName; } public void setTouristName(String t) { this.touristName = t; }
        public LocalDate getCheckIn() { return checkIn; } public void setCheckIn(LocalDate c) { this.checkIn = c; }
        public LocalDate getCheckOut() { return checkOut; } public void setCheckOut(LocalDate c) { this.checkOut = c; }
        public Booking.Status getStatus() { return status; } public void setStatus(Booking.Status s) { this.status = s; }
        public BigDecimal getTotalPrice() { return totalPrice; } public void setTotalPrice(BigDecimal t) { this.totalPrice = t; }
        public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime c) { this.createdAt = c; }
    }
}
