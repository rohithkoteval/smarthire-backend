package com.smarthire.applicationservice.service;

import com.smarthire.applicationservice.client.JobServiceClient;
import com.smarthire.applicationservice.model.JobApplicant;
import com.smarthire.applicationservice.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ApplicationServiceImpl implements ApplicationService{
    @Autowired
    ApplicationRepository applicationRepository;

    @Autowired
    JobServiceClient jobServiceClient;

    @Transactional
    public void apply(JobApplicant jobApplicant){
        //SYNC call - validate job exists first.
        boolean jobExists  = jobServiceClient.doesJobExist(jobApplicant.getJobId());
        if (!jobExists) {
            throw new RuntimeException("Job " + jobApplicant.getJobId() + " does not exist");
        }
        applicationRepository.save(jobApplicant);
        //Notification placeholder I am keeping for saftey
    }
}
