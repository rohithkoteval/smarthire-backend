package com.smarthire.jobservice.service;

import com.smarthire.jobservice.model.Job;
import com.smarthire.jobservice.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Service
@RequiredArgsConstructor
@Slf4j
public class JobService  {
    private final JobRepository jobRepository;
    private final RedisTemplate<String,String> redisTemplate;
    @Cacheable(value = "jobs")
    public List<Job> getAllJobs() {
        try {
            log.info("Fetching jobs from DATABASE"); // won't print if cache hit
            TimeUnit.SECONDS.sleep(10);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Thread was interrupted", e);
        }
        return jobRepository.findAll();
    }

    @Cacheable(value = "jobs", key = "#id", unless = "#result==null")
    public Job getJobById(Long id) {
        try{
        log.info("Fetching job {} from DATABASE", id);
        TimeUnit.SECONDS.sleep(10);
        }catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Thread was interrupted", e);
        }
        return jobRepository.findById(id).orElse(null);
    }

    public Job createJob(Job job,String idempotencyKey) {
        try {
            TimeUnit.SECONDS.sleep(10);
            String redisKey = "idempotency:" + idempotencyKey;
            String existingJobId = redisTemplate.opsForValue().get(redisKey);
            if (existingJobId != null) {
                log.info("Duplicate request detected for the key: {}", idempotencyKey);
                return jobRepository.findById(Long.valueOf(existingJobId)).orElseThrow();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Thread was interrupted", e);
        }
        return saveNewJob(job,idempotencyKey);
    }

    @CacheEvict(value = "jobs", allEntries = true)
    public Job saveNewJob(Job job, String redisKey) {
        Job savedJob = null;
        try {
            TimeUnit.SECONDS.sleep(10);
            savedJob = jobRepository.save(job);
            redisTemplate.opsForValue().set(redisKey, savedJob.getId().toString(), Duration.ofHours(24));
            log.info("Creating job and evicting cache");
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
            log.error("Thread was interrupted", e);
        }
        return savedJob;
    }

    @CacheEvict(value = "jobs", allEntries = true)
    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }

    public boolean existsById(Long jobId){
        try{
            TimeUnit.SECONDS.sleep(10);
        }
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
            log.error("Thread was interrupted", e);
        }
        return jobRepository.existsById(jobId);
    }
}
