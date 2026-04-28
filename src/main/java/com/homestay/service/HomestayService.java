package com.homestay.service;

import com.homestay.dto.HomestayDto;
import com.homestay.entity.*;
import com.homestay.exception.*;
import com.homestay.repository.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HomestayService {

    private final HomestayRepository homestayRepository;
    private final UserRepository userRepository;
    private final ReviewRepository reviewRepository;

    public HomestayService(HomestayRepository homestayRepository, UserRepository userRepository,
                           ReviewRepository reviewRepository) {
        this.homestayRepository = homestayRepository;
        this.userRepository = userRepository;
        this.reviewRepository = reviewRepository;
    }

    public HomestayDto.Response create(HomestayDto.Request req, String email) {
        User host = userRepository.findByEmail(email).orElseThrow();
        Homestay h = Homestay.builder().host(host).title(req.getTitle()).location(req.getLocation())
                .description(req.getDescription()).price(req.getPrice())
                .amenities(req.getAmenities()).category(req.getCategory())
                .latitude(req.getLatitude()).longitude(req.getLongitude()).build();
        return toResponse(homestayRepository.save(h));
    }

    public HomestayDto.Response update(Long id, HomestayDto.Request req, String email) {
        Homestay h = getOwnedHomestay(id, email);
        h.setTitle(req.getTitle()); h.setLocation(req.getLocation());
        h.setDescription(req.getDescription()); h.setPrice(req.getPrice());
        h.setAmenities(req.getAmenities()); h.setCategory(req.getCategory());
        h.setLatitude(req.getLatitude()); h.setLongitude(req.getLongitude());
        return toResponse(homestayRepository.save(h));
    }

    public void delete(Long id, String email) {
        homestayRepository.delete(getOwnedHomestay(id, email));
    }

    public HomestayDto.Response getById(Long id) {
        return toResponse(homestayRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Homestay not found")));
    }

    public List<HomestayDto.Response> search(String location, BigDecimal minPrice, BigDecimal maxPrice, String amenities, String category) {
        return homestayRepository.searchHomestays(location, minPrice, maxPrice, amenities, category)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<HomestayDto.Response> getMyListings(String email) {
        User host = userRepository.findByEmail(email).orElseThrow();
        return homestayRepository.findByHost(host).stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<HomestayDto.Response> getAllApproved() {
        return homestayRepository.findByStatus(Homestay.Status.APPROVED)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public HomestayDto.Response updateStatus(Long id, Homestay.Status status) {
        Homestay h = homestayRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Homestay not found"));
        h.setStatus(status);
        return toResponse(homestayRepository.save(h));
    }

    public HomestayDto.Response updateImageUrl(Long id, String imageUrl, String email) {
        Homestay h = getOwnedHomestay(id, email);
        h.setImageUrl(imageUrl);
        return toResponse(homestayRepository.save(h));
    }

    private Homestay getOwnedHomestay(Long id, String email) {
        Homestay h = homestayRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Homestay not found"));
        if (!h.getHost().getEmail().equals(email)) throw new BadRequestException("Not authorized");
        return h;
    }

    public HomestayDto.Response toResponse(Homestay h) {
        HomestayDto.Response res = new HomestayDto.Response();
        res.setId(h.getId()); res.setTitle(h.getTitle()); res.setLocation(h.getLocation());
        res.setDescription(h.getDescription()); res.setPrice(h.getPrice());
        res.setAmenities(h.getAmenities()); res.setCategory(h.getCategory());
        res.setImageUrl(h.getImageUrl());
        res.setLatitude(h.getLatitude()); res.setLongitude(h.getLongitude());
        res.setStatus(h.getStatus()); res.setAvailable(h.isAvailable());
        res.setHostName(h.getHost().getName()); res.setHostId(h.getHost().getId());
        res.setCreatedAt(h.getCreatedAt());
        res.setAverageRating(reviewRepository.findAverageRatingByHomestayId(h.getId()));
        return res;
    }
}
