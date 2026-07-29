package com.smarthire.applicationservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "job-service")
public interface JobServiceClient {

    @GetMapping("/api/jobs/{id}")
    Object getJob(@PathVariable("id") Long id);

    @GetMapping("/api/jobs/{id}/exists")
    boolean doesJobExist(@PathVariable("id") Long id);

}
