package com.smarthire.applicationservice.repository;

import com.smarthire.applicationservice.model.JobApplicant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<JobApplicant,Integer> {
}
