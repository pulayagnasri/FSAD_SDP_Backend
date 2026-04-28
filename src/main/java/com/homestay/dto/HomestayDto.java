package com.homestay.dto;

import com.homestay.entity.Homestay;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class HomestayDto {

    public static class Request {
        @NotBlank private String title;
        @NotBlank private String location;
        private String description;
        @NotNull private BigDecimal price;
        private String amenities;
        private String category;
        private String imageUrl;
        private Double latitude;
        private Double longitude;

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getLocation() { return location; }
        public void setLocation(String location) { this.location = location; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal price) { this.price = price; }
        public String getAmenities() { return amenities; }
        public void setAmenities(String amenities) { this.amenities = amenities; }
        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }
        public String getImageUrl() { return imageUrl; }
        public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
        public Double getLatitude() { return latitude; }
        public void setLatitude(Double latitude) { this.latitude = latitude; }
        public Double getLongitude() { return longitude; }
        public void setLongitude(Double longitude) { this.longitude = longitude; }
    }

    public static class Response {
        private Long id; private String title; private String location;
        private String description; private BigDecimal price; private String amenities;
        private String category; private String imageUrl; private Double latitude; private Double longitude;
        private Homestay.Status status; private boolean available;
        private String hostName; private Long hostId;
        private Double averageRating; private LocalDateTime createdAt;

        public Long getId() { return id; } public void setId(Long id) { this.id = id; }
        public String getTitle() { return title; } public void setTitle(String t) { this.title = t; }
        public String getLocation() { return location; } public void setLocation(String l) { this.location = l; }
        public String getDescription() { return description; } public void setDescription(String d) { this.description = d; }
        public BigDecimal getPrice() { return price; } public void setPrice(BigDecimal p) { this.price = p; }
        public String getAmenities() { return amenities; } public void setAmenities(String a) { this.amenities = a; }
        public String getCategory() { return category; } public void setCategory(String c) { this.category = c; }
        public String getImageUrl() { return imageUrl; } public void setImageUrl(String i) { this.imageUrl = i; }
        public Double getLatitude() { return latitude; } public void setLatitude(Double lat) { this.latitude = lat; }
        public Double getLongitude() { return longitude; } public void setLongitude(Double lng) { this.longitude = lng; }
        public Homestay.Status getStatus() { return status; } public void setStatus(Homestay.Status s) { this.status = s; }
        public boolean isAvailable() { return available; } public void setAvailable(boolean a) { this.available = a; }
        public String getHostName() { return hostName; } public void setHostName(String h) { this.hostName = h; }
        public Long getHostId() { return hostId; } public void setHostId(Long h) { this.hostId = h; }
        public Double getAverageRating() { return averageRating; } public void setAverageRating(Double r) { this.averageRating = r; }
        public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime c) { this.createdAt = c; }
    }
}
