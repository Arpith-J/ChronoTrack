package com.chronotrack.controller;

import com.chronotrack.dto.TimeLogRequest;
import com.chronotrack.model.TimeLog;
import com.chronotrack.service.TimeLogService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/logs")
public class TimeLogController {

    private final TimeLogService service;

    public TimeLogController(TimeLogService service) {
        this.service = service;
    }

    @PostMapping("/start")
    public ResponseEntity<TimeLog> start(@Valid @RequestBody TimeLogRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.startLog(req));
    }

    @PatchMapping("/{id}/stop")
    public ResponseEntity<TimeLog> stop(@PathVariable Long id) {
        return ResponseEntity.ok(service.stopLog(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TimeLog>> getUserLogs(@PathVariable Long userId) {
        return ResponseEntity.ok(service.getLogsByUser(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TimeLog> getLog(@PathVariable Long id) {
        return ResponseEntity.ok(service.getLogById(id));
    }
}