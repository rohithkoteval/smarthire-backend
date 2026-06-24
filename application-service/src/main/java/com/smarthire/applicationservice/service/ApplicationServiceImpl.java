package com.smarthire.applicationservice.service;

import com.smarthire.applicationservice.model.JobApplicant;
import com.smarthire.applicationservice.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ApplicationServiceImpl implements ApplicationService{
    @Autowired
    ApplicationRepository applicationRepository;

    @Transactional
    public void apply(JobApplicant jobApplicant){
        applicationRepository.save(jobApplicant);
        //Notification placeholder I am keeping for saftey
    }
}
