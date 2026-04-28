package com.homestay.controller;

import com.homestay.dto.ReviewDto;
import com.homestay.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;
    public ReviewController(ReviewService reviewService) { this.reviewService = reviewService; }

    @PostMapping
    @PreAuthorize("hasRole('TOURIST')")
    public ResponseEntity<ReviewDto.Response> addReview(@Valid @RequestBody ReviewDto.Request req, Principal principal) {
        return ResponseEntity.ok(reviewService.addReview(req, principal.getName()));
    }

    @GetMapping("/homestay/{homestayId}")
    public ResponseEntity<List<ReviewDto.Response>> getHomestayReviews(@PathVariable Long homestayId) {
        return ResponseEntity.ok(reviewService.getHomestayReviews(homestayId));
    }
}
