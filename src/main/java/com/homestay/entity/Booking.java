package com.homestay.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User tourist;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "homestay_id", nullable = false)
    private Homestay homestay;

    @Column(nullable = false)
    private LocalDate checkIn;

    @Column(nullable = false)
    private LocalDate checkOut;

    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;

    private BigDecimal totalPrice;
    private LocalDateTime createdAt = LocalDateTime.now();

    public enum Status { PENDING, CONFIRMED, REJECTED, CANCELLED, COMPLETED }

    public Booking() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getTourist() { return tourist; }
    public void setTourist(User tourist) { this.tourist = tourist; }
    public Homestay getHomestay() { return homestay; }
    public void setHomestay(Homestay homestay) { this.homestay = homestay; }
    public LocalDate getCheckIn() { return checkIn; }
    public void setCheckIn(LocalDate checkIn) { this.checkIn = checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
    public void setCheckOut(LocalDate checkOut) { this.checkOut = checkOut; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private User tourist; private Homestay homestay;
        private LocalDate checkIn; private LocalDate checkOut; private BigDecimal totalPrice;
        public Builder tourist(User t) { this.tourist = t; return this; }
        public Builder homestay(Homestay h) { this.homestay = h; return this; }
        public Builder checkIn(LocalDate c) { this.checkIn = c; return this; }
        public Builder checkOut(LocalDate c) { this.checkOut = c; return this; }
        public Builder totalPrice(BigDecimal p) { this.totalPrice = p; return this; }
        public Booking build() {
            Booking b = new Booking();
            b.tourist = tourist; b.homestay = homestay;
            b.checkIn = checkIn; b.checkOut = checkOut; b.totalPrice = totalPrice;
            return b;
        }
    }
}
