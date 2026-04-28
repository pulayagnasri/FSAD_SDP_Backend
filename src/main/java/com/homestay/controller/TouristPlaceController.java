package com.homestay.controller;

import com.homestay.dto.TouristPlaceDto;
import com.homestay.service.TouristPlaceService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/places")
public class TouristPlaceController {

    private final TouristPlaceService placeService;
    public TouristPlaceController(TouristPlaceService placeService) { this.placeService = placeService; }

    @GetMapping
    public ResponseEntity<List<TouristPlaceDto.Response>> getAll() {
        return ResponseEntity.ok(placeService.getAll());
    }

    @GetMapping("/nearby")
    public ResponseEntity<List<TouristPlaceDto.Response>> getNearby(
            @RequestParam Double lat, @RequestParam Double lng,
            @RequestParam(defaultValue = "10") Double radius) {
        return ResponseEntity.ok(placeService.getNearby(lat, lng, radius));
    }

    @PostMapping
    @PreAuthorize("hasRole('GUIDE')")
    public ResponseEntity<TouristPlaceDto.Response> create(@Valid @RequestBody TouristPlaceDto.Request req, Principal principal) {
        return ResponseEntity.ok(placeService.create(req, principal.getName()));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('GUIDE')")
    public ResponseEntity<TouristPlaceDto.Response> update(@PathVariable Long id,
                                                            @Valid @RequestBody TouristPlaceDto.Request req, Principal principal) {
        return ResponseEntity.ok(placeService.update(id, req, principal.getName()));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('GUIDE')")
    public ResponseEntity<Void> delete(@PathVariable Long id, Principal principal) {
        placeService.delete(id, principal.getName());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/my-places")
    @PreAuthorize("hasRole('GUIDE')")
    public ResponseEntity<List<TouristPlaceDto.Response>> myPlaces(Principal principal) {
        return ResponseEntity.ok(placeService.getMyPlaces(principal.getName()));
    }
}
