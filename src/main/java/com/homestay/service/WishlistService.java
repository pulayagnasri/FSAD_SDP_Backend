package com.homestay.service;

import com.homestay.dto.HomestayDto;
import com.homestay.entity.*;
import com.homestay.exception.*;
import com.homestay.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class WishlistService {

    private final WishlistRepository wishlistRepository;
    private final HomestayRepository homestayRepository;
    private final UserRepository userRepository;
    private final HomestayService homestayService;

    public WishlistService(WishlistRepository wishlistRepository, HomestayRepository homestayRepository,
                           UserRepository userRepository, HomestayService homestayService) {
        this.wishlistRepository = wishlistRepository;
        this.homestayRepository = homestayRepository;
        this.userRepository = userRepository;
        this.homestayService = homestayService;
    }

    public void addToWishlist(Long homestayId, String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        Homestay homestay = homestayRepository.findById(homestayId)
                .orElseThrow(() -> new ResourceNotFoundException("Homestay not found"));
        if (wishlistRepository.existsByUserIdAndHomestayId(user.getId(), homestayId))
            throw new BadRequestException("Already in wishlist");
        wishlistRepository.save(Wishlist.builder().user(user).homestay(homestay).build());
    }

    @Transactional
    public void removeFromWishlist(Long homestayId, String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        wishlistRepository.deleteByUserIdAndHomestayId(user.getId(), homestayId);
    }

    public List<HomestayDto.Response> getWishlist(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        return wishlistRepository.findByUserId(user.getId()).stream()
                .map(w -> homestayService.toResponse(w.getHomestay()))
                .collect(Collectors.toList());
    }
}
