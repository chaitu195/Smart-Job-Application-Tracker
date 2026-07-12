package com.chaitanya.smart_job_application_tracker.repository;

import com.chaitanya.smart_job_application_tracker.entity.ApplicationStatus;
import com.chaitanya.smart_job_application_tracker.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByCompanyNameContainingIgnoreCase(String companyName);

    List<JobApplication> findByRoleContainingIgnoreCase(String role);

    List<JobApplication> findByStatus(ApplicationStatus status);

    long countByStatus(ApplicationStatus status);
}