package com.homestay.service;

import com.homestay.dto.TouristPlaceDto;
import com.homestay.entity.*;
import com.homestay.exception.*;
import com.homestay.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TouristPlaceService {

    private final TouristPlaceRepository placeRepository;
    private final UserRepository userRepository;

    public TouristPlaceService(TouristPlaceRepository placeRepository, UserRepository userRepository) {
        this.placeRepository = placeRepository;
        this.userRepository = userRepository;
    }

    public TouristPlaceDto.Response create(TouristPlaceDto.Request req, String email) {
        User guide = userRepository.findByEmail(email).orElseThrow();
        TouristPlace place = TouristPlace.builder().guide(guide).name(req.getName())
                .location(req.getLocation()).description(req.getDescription())
                .entryFee(req.getEntryFee()).timings(req.getTimings())
                .latitude(req.getLatitude()).longitude(req.getLongitude()).category(req.getCategory()).build();
        return toResponse(placeRepository.save(place), null);
    }

    public TouristPlaceDto.Response update(Long id, TouristPlaceDto.Request req, String email) {
        TouristPlace place = getOwnedPlace(id, email);
        place.setName(req.getName()); place.setLocation(req.getLocation());
        place.setDescription(req.getDescription()); place.setEntryFee(req.getEntryFee());
        place.setTimings(req.getTimings()); place.setLatitude(req.getLatitude());
        place.setLongitude(req.getLongitude()); place.setCategory(req.getCategory());
        return toResponse(placeRepository.save(place), null);
    }

    public void delete(Long id, String email) {
        placeRepository.delete(getOwnedPlace(id, email));
    }

    public List<TouristPlaceDto.Response> getAll() {
        return placeRepository.findAll().stream().map(p -> toResponse(p, null)).collect(Collectors.toList());
    }

    public List<TouristPlaceDto.Response> getNearby(Double lat, Double lng, Double radius) {
        return placeRepository.findNearbyPlaces(lat, lng, radius).stream()
                .map(p -> toResponse(p, calculateDistance(lat, lng, p.getLatitude(), p.getLongitude())))
                .collect(Collectors.toList());
    }

    public List<TouristPlaceDto.Response> getMyPlaces(String email) {
        User guide = userRepository.findByEmail(email).orElseThrow();
        return placeRepository.findByGuide(guide).stream().map(p -> toResponse(p, null)).collect(Collectors.toList());
    }

    private double calculateDistance(double lat1, double lng1, double lat2, double lng2) {
        double R = 6371;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLng = Math.toRadians(lng2 - lng1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                Math.sin(dLng / 2) * Math.sin(dLng / 2);
        return R * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }

    private TouristPlace getOwnedPlace(Long id, String email) {
        TouristPlace place = placeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Place not found"));
        if (!place.getGuide().getEmail().equals(email)) throw new BadRequestException("Not authorized");
        return place;
    }

    private TouristPlaceDto.Response toResponse(TouristPlace p, Double distance) {
        TouristPlaceDto.Response res = new TouristPlaceDto.Response();
        res.setId(p.getId()); res.setName(p.getName()); res.setLocation(p.getLocation());
        res.setDescription(p.getDescription()); res.setEntryFee(p.getEntryFee());
        res.setTimings(p.getTimings()); res.setImageUrl(p.getImageUrl());
        res.setLatitude(p.getLatitude()); res.setLongitude(p.getLongitude());
        res.setCategory(p.getCategory()); res.setGuideName(p.getGuide().getName());
        res.setGuideId(p.getGuide().getId()); res.setDistanceKm(distance);
        return res;
    }
}
