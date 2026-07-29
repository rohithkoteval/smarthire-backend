package com.smarthire.applicationservice.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class JobApplicant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String candidateName;
    String candidateEmail;
    Long jobId;
    String resumeText;
    int status;
    Date appliedAt;
}
