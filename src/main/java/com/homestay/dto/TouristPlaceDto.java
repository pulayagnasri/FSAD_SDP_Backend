package com.homestay.dto;

import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;

public class TouristPlaceDto {

    public static class Request {
        @NotBlank private String name;
        @NotBlank private String location;
        private String description; private BigDecimal entryFee;
        private String timings; private Double latitude;
        private Double longitude; private String category;
        private String imageUrl;

        public String getName() { return name; } public void setName(String n) { this.name = n; }
        public String getLocation() { return location; } public void setLocation(String l) { this.location = l; }
        public String getDescription() { return description; } public void setDescription(String d) { this.description = d; }
        public BigDecimal getEntryFee() { return entryFee; } public void setEntryFee(BigDecimal e) { this.entryFee = e; }
        public String getTimings() { return timings; } public void setTimings(String t) { this.timings = t; }
        public Double getLatitude() { return latitude; } public void setLatitude(Double lat) { this.latitude = lat; }
        public Double getLongitude() { return longitude; } public void setLongitude(Double lng) { this.longitude = lng; }
        public String getCategory() { return category; } public void setCategory(String c) { this.category = c; }
        public String getImageUrl() { return imageUrl; } public void setImageUrl(String i) { this.imageUrl = i; }
    }

    public static class Response {
        private Long id; private String name; private String location;
        private String description; private BigDecimal entryFee; private String timings;
        private String imageUrl; private Double latitude; private Double longitude;
        private String category; private String guideName; private Long guideId;
        private Double distanceKm;

        public Long getId() { return id; } public void setId(Long id) { this.id = id; }
        public String getName() { return name; } public void setName(String n) { this.name = n; }
        public String getLocation() { return location; } public void setLocation(String l) { this.location = l; }
        public String getDescription() { return description; } public void setDescription(String d) { this.description = d; }
        public BigDecimal getEntryFee() { return entryFee; } public void setEntryFee(BigDecimal e) { this.entryFee = e; }
        public String getTimings() { return timings; } public void setTimings(String t) { this.timings = t; }
        public String getImageUrl() { return imageUrl; } public void setImageUrl(String i) { this.imageUrl = i; }
        public Double getLatitude() { return latitude; } public void setLatitude(Double lat) { this.latitude = lat; }
        public Double getLongitude() { return longitude; } public void setLongitude(Double lng) { this.longitude = lng; }
        public String getCategory() { return category; } public void setCategory(String c) { this.category = c; }
        public String getGuideName() { return guideName; } public void setGuideName(String g) { this.guideName = g; }
        public Long getGuideId() { return guideId; } public void setGuideId(Long g) { this.guideId = g; }
        public Double getDistanceKm() { return distanceKm; } public void setDistanceKm(Double d) { this.distanceKm = d; }
    }
}
