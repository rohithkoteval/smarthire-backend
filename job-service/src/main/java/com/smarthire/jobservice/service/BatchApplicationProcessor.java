package com.smarthire.jobservice.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@Slf4j
public class BatchApplicationProcessor {
    //Thread pool with 10 threads
    private final ExecutorService executor = Executors.newFixedThreadPool(10);
    /**
     * Process 1000 concurrent job applications using thread pool
     * Simulates: 1000 candidates applying simultaneously
     */
    public void processBatch1000Applications(){
        log.info("Starting batch processing: 1000 applications");
        long startTime = System.currentTimeMillis();
        CountDownLatch latch = new CountDownLatch(1000);
        AtomicInteger successCount = new AtomicInteger(0);
        for(int i=1;i<=100000;i++){
            final int candidateId = i;
            executor.submit(()->{
                try{
                    Thread.sleep(10);
                    successCount.getAndIncrement();
                    log.debug("✅ Processed application from candidate: {}", candidateId);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    latch.countDown();
                }
            });
        }
        try{
            latch.await(30, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        long duration = System.currentTimeMillis() - startTime;
        log.info("========================================");
        log.info("✅ BATCH COMPLETE!");
        log.info("   Applications processed: {}", successCount.get());
        log.info("   Time taken: {} ms", duration);
        log.info("   Using: 10 threads (ExecutorService)");
        log.info("========================================");
    }
}
