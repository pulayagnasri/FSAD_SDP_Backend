package com.homestay.controller;

import com.homestay.entity.*;
import com.homestay.exception.*;
import com.homestay.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/place-wishlist")
public class PlaceWishlistController {

    private final PlaceWishlistRepository placeWishlistRepository;
    private final UserRepository userRepository;
    private final TouristPlaceRepository placeRepository;

    public PlaceWishlistController(PlaceWishlistRepository placeWishlistRepository,
                                   UserRepository userRepository,
                                   TouristPlaceRepository placeRepository) {
        this.placeWishlistRepository = placeWishlistRepository;
        this.userRepository = userRepository;
        this.placeRepository = placeRepository;
    }

    @PostMapping("/{placeId}")
    @PreAuthorize("hasRole('TOURIST')")
    public ResponseEntity<Void> add(@PathVariable Long placeId, Principal principal) {
        User user = userRepository.findByEmail(principal.getName()).orElseThrow();
        TouristPlace place = placeRepository.findById(placeId)
                .orElseThrow(() -> new ResourceNotFoundException("Place not found"));
        if (!placeWishlistRepository.existsByUserAndPlace(user, place)) {
            placeWishlistRepository.save(new PlaceWishlist(user, place));
        }
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{placeId}")
    @PreAuthorize("hasRole('TOURIST')")
    public ResponseEntity<Void> remove(@PathVariable Long placeId, Principal principal) {
        User user = userRepository.findByEmail(principal.getName()).orElseThrow();
        TouristPlace place = placeRepository.findById(placeId)
                .orElseThrow(() -> new ResourceNotFoundException("Place not found"));
        placeWishlistRepository.findByUserAndPlace(user, place).ifPresent(placeWishlistRepository::delete);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    @PreAuthorize("hasRole('TOURIST')")
    public ResponseEntity<List<Long>> getAll(Principal principal) {
        User user = userRepository.findByEmail(principal.getName()).orElseThrow();
        List<Long> ids = placeWishlistRepository.findByUser(user).stream()
                .map(w -> w.getPlace().getId()).collect(Collectors.toList());
        return ResponseEntity.ok(ids);
    }

    @GetMapping("/details")
    @PreAuthorize("hasRole('TOURIST')")
    public ResponseEntity<List<com.homestay.dto.TouristPlaceDto.Response>> getDetails(Principal principal) {
        User user = userRepository.findByEmail(principal.getName()).orElseThrow();
        List<com.homestay.dto.TouristPlaceDto.Response> result = placeWishlistRepository.findByUser(user).stream()
                .map(w -> {
                    TouristPlace p = w.getPlace();
                    com.homestay.dto.TouristPlaceDto.Response res = new com.homestay.dto.TouristPlaceDto.Response();
                    res.setId(p.getId()); res.setName(p.getName()); res.setLocation(p.getLocation());
                    res.setDescription(p.getDescription()); res.setEntryFee(p.getEntryFee());
                    res.setTimings(p.getTimings()); res.setImageUrl(p.getImageUrl());
                    res.setLatitude(p.getLatitude()); res.setLongitude(p.getLongitude());
                    res.setCategory(p.getCategory()); res.setGuideName(p.getGuide().getName());
                    res.setGuideId(p.getGuide().getId());
                    return res;
                }).collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }
}
