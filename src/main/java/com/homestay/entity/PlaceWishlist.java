package com.homestay.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "place_wishlist", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "place_id"}))
public class PlaceWishlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "place_id", nullable = false)
    private TouristPlace place;

    public PlaceWishlist() {}
    public PlaceWishlist(User user, TouristPlace place) { this.user = user; this.place = place; }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public TouristPlace getPlace() { return place; }
}
