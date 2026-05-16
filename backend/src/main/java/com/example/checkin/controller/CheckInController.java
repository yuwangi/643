package com.example.checkin.controller;

import com.example.checkin.dto.CheckInRequest;
import com.example.checkin.dto.CreateSessionRequest;
import com.example.checkin.enums.UserRole;
import com.example.checkin.entity.CheckInRecord;
import com.example.checkin.entity.CheckInSession;
import com.example.checkin.service.CheckInService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

@RestController
@RequestMapping("/api/checkin")
public class CheckInController {

    private static final Logger logger = LoggerFactory.getLogger(CheckInController.class);

    @Autowired
    private CheckInService checkInService;

    @PostMapping("/session")
    public ResponseEntity<?> createSession(@Valid @RequestBody CreateSessionRequest payload, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (!UserRole.ADMIN.name().equals(role)) {
            logger.warn("Unauthorized session creation attempt by user: {}", request.getAttribute("userId"));
            return ResponseEntity.status(403).body("拒绝访问：权限不足");
        }
        Long userId = Long.parseLong(request.getAttribute("userId").toString());
        
        try {
            CheckInSession session = checkInService.createSession(userId, payload.getName(), payload.getDuration());
            logger.info("Session created: {} by user {}", session.getId(), userId);
            return ResponseEntity.ok(session);
        } catch (Exception e) {
            logger.error("Error creating session", e);
            throw e; // Let global exception handler handle it
        }
    }

    @PostMapping("/scan")
    public ResponseEntity<?> checkIn(@Valid @RequestBody CheckInRequest payload, HttpServletRequest request) {
        Long userId = Long.parseLong(request.getAttribute("userId").toString());
        
        try {
            CheckInRecord record = checkInService.checkIn(userId, payload.getCode());
            logger.info("User {} checked in successfully", userId);
            return ResponseEntity.ok(record);
        } catch (Exception e) {
            logger.error("Error checking in", e);
            throw e;
        }
    }

    @GetMapping("/sessions")
    public ResponseEntity<?> getMySessions(HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        Long userId = Long.parseLong(request.getAttribute("userId").toString());
        if (UserRole.ADMIN.name().equals(role)) {
            return ResponseEntity.ok(checkInService.getSessionsByCreator(userId));
        } else {
             // Student: show sessions they checked in? Or show all active logic?
             // For now, return records for student
             return ResponseEntity.ok(checkInService.getRecordsByUser(userId));
        }
    }
    
    @GetMapping("/session/{sessionId}/records")
    public ResponseEntity<?> getSessionRecords(@PathVariable Long sessionId, HttpServletRequest request) {
        // Only creator should see? For now open or check creator
        // Simplified:
        return ResponseEntity.ok(checkInService.getRecordsBySession(sessionId));
    }
}
