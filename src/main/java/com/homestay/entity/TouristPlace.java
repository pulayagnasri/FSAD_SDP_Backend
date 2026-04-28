package com.homestay.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "tourist_places")
public class TouristPlace {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "guide_id", nullable = false)
    private User guide;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String location;

    @Column(columnDefinition = "TEXT")
    private String description;

    private BigDecimal entryFee;
    private String timings;
    private String imageUrl;
    private Double latitude;
    private Double longitude;
    private String category;

    public TouristPlace() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getGuide() { return guide; }
    public void setGuide(User guide) { this.guide = guide; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getEntryFee() { return entryFee; }
    public void setEntryFee(BigDecimal entryFee) { this.entryFee = entryFee; }
    public String getTimings() { return timings; }
    public void setTimings(String timings) { this.timings = timings; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private User guide; private String name; private String location;
        private String description; private BigDecimal entryFee; private String timings;
        private Double latitude; private Double longitude; private String category;
        public Builder guide(User g) { this.guide = g; return this; }
        public Builder name(String n) { this.name = n; return this; }
        public Builder location(String l) { this.location = l; return this; }
        public Builder description(String d) { this.description = d; return this; }
        public Builder entryFee(BigDecimal e) { this.entryFee = e; return this; }
        public Builder timings(String t) { this.timings = t; return this; }
        public Builder latitude(Double lat) { this.latitude = lat; return this; }
        public Builder longitude(Double lng) { this.longitude = lng; return this; }
        public Builder category(String c) { this.category = c; return this; }
        public TouristPlace build() {
            TouristPlace p = new TouristPlace();
            p.guide = guide; p.name = name; p.location = location;
            p.description = description; p.entryFee = entryFee; p.timings = timings;
            p.latitude = latitude; p.longitude = longitude; p.category = category;
            return p;
        }
    }
}
