package com.homestay.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public class ReviewDto {

    public static class Request {
        @NotNull private Long homestayId;
        @NotNull @Min(1) @Max(5) private Integer rating;
        private String comment;

        public Long getHomestayId() { return homestayId; }
        public void setHomestayId(Long homestayId) { this.homestayId = homestayId; }
        public Integer getRating() { return rating; }
        public void setRating(Integer rating) { this.rating = rating; }
        public String getComment() { return comment; }
        public void setComment(String comment) { this.comment = comment; }
    }

    public static class Response {
        private Long id; private Long homestayId; private String touristName;
        private Integer rating; private String comment; private LocalDateTime createdAt;

        public Long getId() { return id; } public void setId(Long id) { this.id = id; }
        public Long getHomestayId() { return homestayId; } public void setHomestayId(Long h) { this.homestayId = h; }
        public String getTouristName() { return touristName; } public void setTouristName(String t) { this.touristName = t; }
        public Integer getRating() { return rating; } public void setRating(Integer r) { this.rating = r; }
        public String getComment() { return comment; } public void setComment(String c) { this.comment = c; }
        public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime c) { this.createdAt = c; }
    }
}
