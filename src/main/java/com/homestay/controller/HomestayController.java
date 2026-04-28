package com.homestay.controller;

import com.homestay.dto.HomestayDto;
import com.homestay.entity.Homestay;
import com.homestay.service.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.math.BigDecimal;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/homestays")
public class HomestayController {

    private final HomestayService homestayService;
    private final FileUploadService fileUploadService;

    public HomestayController(HomestayService homestayService, FileUploadService fileUploadService) {
        this.homestayService = homestayService;
        this.fileUploadService = fileUploadService;
    }

    @GetMapping
    public ResponseEntity<List<HomestayDto.Response>> search(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) String amenities,
            @RequestParam(required = false) String category) {
        return ResponseEntity.ok(homestayService.search(location, minPrice, maxPrice, amenities, category));
    }

    @GetMapping("/{id}")
    public ResponseEntity<HomestayDto.Response> getById(@PathVariable Long id) {
        return ResponseEntity.ok(homestayService.getById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('HOST')")
    public ResponseEntity<HomestayDto.Response> create(@Valid @RequestBody HomestayDto.Request req, Principal principal) {
        return ResponseEntity.ok(homestayService.create(req, principal.getName()));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('HOST')")
    public ResponseEntity<HomestayDto.Response> update(@PathVariable Long id,
                                                        @Valid @RequestBody HomestayDto.Request req, Principal principal) {
        return ResponseEntity.ok(homestayService.update(id, req, principal.getName()));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('HOST')")
    public ResponseEntity<Void> delete(@PathVariable Long id, Principal principal) {
        homestayService.delete(id, principal.getName());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/my-listings")
    @PreAuthorize("hasRole('HOST')")
    public ResponseEntity<List<HomestayDto.Response>> myListings(Principal principal) {
        return ResponseEntity.ok(homestayService.getMyListings(principal.getName()));
    }

    @PostMapping("/{id}/upload-image")
    @PreAuthorize("hasRole('HOST')")
    public ResponseEntity<HomestayDto.Response> uploadImage(@PathVariable Long id,
                                                             @RequestParam("file") MultipartFile file,
                                                             Principal principal) {
        String imageUrl = fileUploadService.uploadImage(file);
        return ResponseEntity.ok(homestayService.updateImageUrl(id, imageUrl, principal.getName()));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<HomestayDto.Response> updateStatus(@PathVariable Long id,
                                                              @RequestParam Homestay.Status status) {
        return ResponseEntity.ok(homestayService.updateStatus(id, status));
    }
}
