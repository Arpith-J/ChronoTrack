package com.chronotrack.controller;

import com.chronotrack.dto.ProductivityReport;
import com.chronotrack.service.ProductivityService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/productivity")
public class ProductivityController {

    private final ProductivityService service;

    public ProductivityController(ProductivityService service) {
        this.service = service;
    }

    @GetMapping("/report/{userId}")
    public ResponseEntity<ProductivityReport> getDailyReport(
            @PathVariable Long userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(service.generateDailyReport(userId, date));
    }
}