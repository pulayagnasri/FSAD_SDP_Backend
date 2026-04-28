package com.homestay.controller;

import com.homestay.dto.DashboardDto;
import com.homestay.dto.HomestayDto;
import com.homestay.dto.TouristPlaceDto;
import com.homestay.entity.*;
import com.homestay.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AdminService adminService;
    public AdminController(AdminService adminService) { this.adminService = adminService; }

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardDto> getDashboard() {
        return ResponseEntity.ok(adminService.getDashboard());
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        adminService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/users/{id}/toggle-status")
    public ResponseEntity<User> toggleUserStatus(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.toggleUserStatus(id));
    }

    @GetMapping("/reports")
    public ResponseEntity<List<Report>> getAllReports() {
        return ResponseEntity.ok(adminService.getAllReports());
    }

    @PatchMapping("/reports/{id}/status")
    public ResponseEntity<Report> updateReportStatus(@PathVariable Long id, @RequestParam Report.Status status) {
        return ResponseEntity.ok(adminService.updateReportStatus(id, status));
    }

    @PostMapping("/homestays")
    public ResponseEntity<HomestayDto.Response> createHomestay(@Valid @RequestBody HomestayDto.Request req, Principal principal) {
        return ResponseEntity.ok(adminService.createHomestay(req, principal.getName()));
    }

    @PostMapping("/places")
    public ResponseEntity<TouristPlaceDto.Response> createPlace(@Valid @RequestBody TouristPlaceDto.Request req, Principal principal) {
        return ResponseEntity.ok(adminService.createPlace(req, principal.getName()));
    }
}
