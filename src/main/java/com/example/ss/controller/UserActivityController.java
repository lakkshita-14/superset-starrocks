package com.example.ss.controller;

import com.example.ss.service.UserActivityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/activities")
public class UserActivityController {

    private final UserActivityService service;

    public UserActivityController(UserActivityService service) {
        this.service = service;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadCsv(
            @RequestParam("file") MultipartFile file) {
        try {
            service.uploadCsv(file);
            return ResponseEntity.ok(" File uploaded successfully! Records inserted into StarRocks.");
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(" Upload failed: " + e.getMessage());
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("   SS Application is running!");
    }
}