package com.smarthire.jobservice.controller;

import com.smarthire.jobservice.service.BatchApplicationProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/batch")
@RequiredArgsConstructor
public class BatchController {

    private final BatchApplicationProcessor processor;

    @PostMapping("/process-applications")
    public ResponseEntity<String> processApplications() {
        processor.processBatch1000Applications();
        return ResponseEntity.ok("Batch processing started! Check logs for results.");
    }
}
