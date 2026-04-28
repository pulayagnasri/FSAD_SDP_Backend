package com.homestay.controller;

import com.homestay.dto.HomestayDto;
import com.homestay.service.WishlistService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {

    private final WishlistService wishlistService;
    public WishlistController(WishlistService wishlistService) { this.wishlistService = wishlistService; }

    @PostMapping("/{homestayId}")
    @PreAuthorize("hasRole('TOURIST')")
    public ResponseEntity<Void> add(@PathVariable Long homestayId, Principal principal) {
        wishlistService.addToWishlist(homestayId, principal.getName());
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{homestayId}")
    @PreAuthorize("hasRole('TOURIST')")
    public ResponseEntity<Void> remove(@PathVariable Long homestayId, Principal principal) {
        wishlistService.removeFromWishlist(homestayId, principal.getName());
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    @PreAuthorize("hasRole('TOURIST')")
    public ResponseEntity<List<HomestayDto.Response>> getWishlist(Principal principal) {
        return ResponseEntity.ok(wishlistService.getWishlist(principal.getName()));
    }
}
