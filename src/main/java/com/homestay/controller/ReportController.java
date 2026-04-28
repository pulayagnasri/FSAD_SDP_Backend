package com.homestay.controller;

import com.homestay.entity.Report;
import com.homestay.exception.ResourceNotFoundException;
import com.homestay.repository.ReportRepository;
import com.homestay.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportRepository reportRepository;
    private final UserRepository userRepository;

    public ReportController(ReportRepository reportRepository, UserRepository userRepository) {
        this.reportRepository = reportRepository;
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<Report> submitReport(@RequestBody Map<String, String> body, Principal principal) {
        var user = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Report report = Report.builder()
                .reporter(user).subject(body.get("subject")).description(body.get("description")).build();
        return ResponseEntity.ok(reportRepository.save(report));
    }
}
