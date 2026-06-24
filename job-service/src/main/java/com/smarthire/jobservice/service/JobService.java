package com.smarthire.jobservice.service;

import com.smarthire.jobservice.model.Job;
import com.smarthire.jobservice.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class JobService  {
    private final JobRepository jobRepository;
    @Cacheable(value = "jobs")
    public List<Job> getAllJobs() {
        log.info("Fetching jobs from DATABASE"); // won't print if cache hit
        return jobRepository.findAll();
    }

    @Cacheable(value = "jobs", key = "#id", unless = "#result==null")
    public Job getJobById(Long id) {
        log.info("Fetching job {} from DATABASE", id);
        return jobRepository.findById(id).orElse(null);
    }

    @CacheEvict(value = "jobs", allEntries = true)
    public Job createJob(Job job) {
        log.info("Creating job and evicting cache");
        return jobRepository.save(job);
    }

    @CacheEvict(value = "jobs", allEntries = true)
    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }
}
