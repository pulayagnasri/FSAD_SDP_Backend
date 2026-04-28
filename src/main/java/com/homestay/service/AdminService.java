package com.homestay.service;

import com.homestay.dto.DashboardDto;
import com.homestay.dto.HomestayDto;
import com.homestay.dto.TouristPlaceDto;
import com.homestay.entity.*;
import com.homestay.exception.ResourceNotFoundException;
import com.homestay.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final HomestayRepository homestayRepository;
    private final BookingRepository bookingRepository;
    private final ReportRepository reportRepository;
    private final TouristPlaceRepository placeRepository;
    private final ReviewRepository reviewRepository;

    public AdminService(UserRepository userRepository, HomestayRepository homestayRepository,
                        BookingRepository bookingRepository, ReportRepository reportRepository,
                        TouristPlaceRepository placeRepository, ReviewRepository reviewRepository) {
        this.userRepository = userRepository;
        this.homestayRepository = homestayRepository;
        this.bookingRepository = bookingRepository;
        this.reportRepository = reportRepository;
        this.placeRepository = placeRepository;
        this.reviewRepository = reviewRepository;
    }

    public DashboardDto getDashboard() {
        return new DashboardDto(
                userRepository.count(),
                userRepository.countByRole(User.Role.TOURIST),
                userRepository.countByRole(User.Role.HOST),
                userRepository.countByRole(User.Role.GUIDE),
                bookingRepository.count(),
                homestayRepository.count(),
                homestayRepository.countByStatus(Homestay.Status.PENDING),
                reportRepository.findByStatus(Report.Status.OPEN).size()
        );
    }

    public List<User> getAllUsers() { return userRepository.findAll(); }

    public void deleteUser(Long id) { userRepository.deleteById(id); }

    public User toggleUserStatus(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        user.setActive(!user.isActive());
        return userRepository.save(user);
    }

    public List<Report> getAllReports() { return reportRepository.findAll(); }

    public Report updateReportStatus(Long id, Report.Status status) {
        Report report = reportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Report not found"));
        report.setStatus(status);
        return reportRepository.save(report);
    }

    public HomestayDto.Response createHomestay(HomestayDto.Request req, String adminEmail) {
        // Admin creates homestay as APPROVED, assigned to first HOST or self
        User host = userRepository.findByRole(User.Role.HOST).stream().findFirst()
                .orElseGet(() -> userRepository.findByEmail(adminEmail).orElseThrow());
        Homestay h = Homestay.builder().host(host).title(req.getTitle()).location(req.getLocation())
                .description(req.getDescription()).price(req.getPrice())
                .amenities(req.getAmenities()).category(req.getCategory())
                .latitude(req.getLatitude()).longitude(req.getLongitude()).build();
        h.setStatus(Homestay.Status.APPROVED);
        h.setImageUrl(req.getImageUrl());
        Homestay saved = homestayRepository.save(h);
        HomestayDto.Response res = new HomestayDto.Response();
        res.setId(saved.getId()); res.setTitle(saved.getTitle()); res.setLocation(saved.getLocation());
        res.setDescription(saved.getDescription()); res.setPrice(saved.getPrice());
        res.setAmenities(saved.getAmenities()); res.setCategory(saved.getCategory());
        res.setImageUrl(saved.getImageUrl()); res.setLatitude(saved.getLatitude()); res.setLongitude(saved.getLongitude());
        res.setStatus(saved.getStatus()); res.setAvailable(saved.isAvailable());
        res.setHostName(saved.getHost().getName()); res.setHostId(saved.getHost().getId());
        res.setCreatedAt(saved.getCreatedAt());
        res.setAverageRating(reviewRepository.findAverageRatingByHomestayId(saved.getId()));
        return res;
    }

    public TouristPlaceDto.Response createPlace(TouristPlaceDto.Request req, String adminEmail) {
        User guide = userRepository.findByRole(User.Role.GUIDE).stream().findFirst()
                .orElseGet(() -> userRepository.findByEmail(adminEmail).orElseThrow());
        TouristPlace place = TouristPlace.builder().guide(guide).name(req.getName())
                .location(req.getLocation()).description(req.getDescription())
                .entryFee(req.getEntryFee()).timings(req.getTimings())
                .latitude(req.getLatitude()).longitude(req.getLongitude()).category(req.getCategory()).build();
        place.setImageUrl(req.getImageUrl());
        TouristPlace saved = placeRepository.save(place);
        TouristPlaceDto.Response res = new TouristPlaceDto.Response();
        res.setId(saved.getId()); res.setName(saved.getName()); res.setLocation(saved.getLocation());
        res.setDescription(saved.getDescription()); res.setEntryFee(saved.getEntryFee());
        res.setTimings(saved.getTimings()); res.setImageUrl(saved.getImageUrl());
        res.setLatitude(saved.getLatitude()); res.setLongitude(saved.getLongitude());
        res.setCategory(saved.getCategory()); res.setGuideName(saved.getGuide().getName());
        res.setGuideId(saved.getGuide().getId());
        return res;
    }
}
