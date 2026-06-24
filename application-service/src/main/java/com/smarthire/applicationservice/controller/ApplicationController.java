package com.smarthire.applicationservice.controller;

import com.smarthire.applicationservice.model.JobApplicant;
import com.smarthire.applicationservice.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/applications")
public class ApplicationController {
    private final ApplicationService applicationService;

    @PostMapping
    public ResponseEntity<String> apply(@RequestBody JobApplicant jobApplicant){
        applicationService.apply(jobApplicant);
        return ResponseEntity.status(HttpStatus.CREATED).body("Application submitted");
    }
}
