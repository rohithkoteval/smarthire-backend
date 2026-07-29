package com.smarthire.jobservice.controller;

import com.smarthire.jobservice.model.Job;
import com.smarthire.jobservice.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobService jobService;

    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs() {
        return ResponseEntity.ok(jobService.getAllJobs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id) {
        return ResponseEntity.ok(jobService.getJobById(id));
    }

    @PostMapping
    public ResponseEntity<Job> createJob(@RequestBody Job job, @RequestHeader("Idempotency-key") String idempotencyKey) {
        return ResponseEntity.ok(jobService.createJob(job, idempotencyKey));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{jobId}/exists")
    public ResponseEntity<Boolean> doesJobExist(@PathVariable Long jobId) {
        boolean exists = jobService.existsById(jobId);
        return ResponseEntity.ok(exists);
    }
}