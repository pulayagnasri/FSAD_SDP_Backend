package com.homestay.service;

import com.homestay.dto.ReviewDto;
import com.homestay.entity.*;
import com.homestay.exception.*;
import com.homestay.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final HomestayRepository homestayRepository;
    private final UserRepository userRepository;

    public ReviewService(ReviewRepository reviewRepository, HomestayRepository homestayRepository,
                         UserRepository userRepository) {
        this.reviewRepository = reviewRepository;
        this.homestayRepository = homestayRepository;
        this.userRepository = userRepository;
    }

    public ReviewDto.Response addReview(ReviewDto.Request req, String email) {
        User tourist = userRepository.findByEmail(email).orElseThrow();
        Homestay homestay = homestayRepository.findById(req.getHomestayId())
                .orElseThrow(() -> new ResourceNotFoundException("Homestay not found"));
        if (reviewRepository.existsByTouristIdAndHomestayId(tourist.getId(), homestay.getId()))
            throw new BadRequestException("You have already reviewed this homestay");
        Review review = Review.builder().tourist(tourist).homestay(homestay)
                .rating(req.getRating()).comment(req.getComment()).build();
        return toResponse(reviewRepository.save(review));
    }

    public List<ReviewDto.Response> getHomestayReviews(Long homestayId) {
        Homestay homestay = homestayRepository.findById(homestayId)
                .orElseThrow(() -> new ResourceNotFoundException("Homestay not found"));
        return reviewRepository.findByHomestay(homestay).stream().map(this::toResponse).collect(Collectors.toList());
    }

    private ReviewDto.Response toResponse(Review r) {
        ReviewDto.Response res = new ReviewDto.Response();
        res.setId(r.getId()); res.setHomestayId(r.getHomestay().getId());
        res.setTouristName(r.getTourist().getName());
        res.setRating(r.getRating()); res.setComment(r.getComment());
        res.setCreatedAt(r.getCreatedAt());
        return res;
    }
}
