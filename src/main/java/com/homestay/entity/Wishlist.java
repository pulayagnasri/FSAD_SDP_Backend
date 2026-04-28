package com.homestay.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "wishlist", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"user_id", "homestay_id"})
})
public class Wishlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "homestay_id", nullable = false)
    private Homestay homestay;

    public Wishlist() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Homestay getHomestay() { return homestay; }
    public void setHomestay(Homestay homestay) { this.homestay = homestay; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private User user; private Homestay homestay;
        public Builder user(User u) { this.user = u; return this; }
        public Builder homestay(Homestay h) { this.homestay = h; return this; }
        public Wishlist build() {
            Wishlist w = new Wishlist();
            w.user = user; w.homestay = homestay;
            return w;
        }
    }
}
