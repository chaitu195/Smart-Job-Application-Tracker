package com.chaitanya.smart_job_application_tracker.service;

import com.chaitanya.smart_job_application_tracker.dto.ApplicationStatisticsResponse;
import com.chaitanya.smart_job_application_tracker.dto.JobApplicationRequest;
import com.chaitanya.smart_job_application_tracker.dto.JobApplicationResponse;
import com.chaitanya.smart_job_application_tracker.entity.ApplicationStatus;
import com.chaitanya.smart_job_application_tracker.entity.JobApplication;
import com.chaitanya.smart_job_application_tracker.exception.ResourceNotFoundException;
import com.chaitanya.smart_job_application_tracker.repository.JobApplicationRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobApplicationService {

        private final JobApplicationRepository repository;

        public JobApplicationService(JobApplicationRepository repository) {
                this.repository = repository;
        }

        public JobApplicationResponse create(JobApplicationRequest request) {
                JobApplication application = new JobApplication();
                updateEntity(application, request);

                return mapToResponse(repository.save(application));
        }

        public Page<JobApplicationResponse> getAll(
                        int page,
                        int size,
                        String sortBy,
                        String sortDir) {

                Sort.Direction direction = sortDir.equalsIgnoreCase("desc")
                                ? Sort.Direction.DESC
                                : Sort.Direction.ASC;

                Pageable pageable = PageRequest.of(
                                page,
                                size,
                                Sort.by(direction, sortBy));

                return repository.findAll(pageable)
                                .map(this::mapToResponse);
        }

        public JobApplicationResponse getById(Long id) {
                return mapToResponse(findEntityById(id));
        }

        public JobApplicationResponse update(
                        Long id,
                        JobApplicationRequest request) {

                JobApplication application = findEntityById(id);
                updateEntity(application, request);

                return mapToResponse(repository.save(application));
        }

        public void delete(Long id) {
                JobApplication application = findEntityById(id);
                repository.delete(application);
        }

        public List<JobApplicationResponse> searchByCompany(String name) {
                return repository
                                .findByCompanyNameContainingIgnoreCase(name)
                                .stream()
                                .map(this::mapToResponse)
                                .toList();
        }

        public List<JobApplicationResponse> searchByRole(String role) {
                return repository
                                .findByRoleContainingIgnoreCase(role)
                                .stream()
                                .map(this::mapToResponse)
                                .toList();
        }

        public List<JobApplicationResponse> filterByStatus(
                        ApplicationStatus status) {

                return repository
                                .findByStatus(status)
                                .stream()
                                .map(this::mapToResponse)
                                .toList();
        }

        public ApplicationStatisticsResponse getStatistics() {

                return new ApplicationStatisticsResponse(
                                repository.count(),
                                repository.countByStatus(ApplicationStatus.APPLIED),
                                repository.countByStatus(ApplicationStatus.ASSESSMENT),
                                repository.countByStatus(ApplicationStatus.INTERVIEW),
                                repository.countByStatus(ApplicationStatus.OFFERED),
                                repository.countByStatus(ApplicationStatus.REJECTED));
        }

        private JobApplication findEntityById(Long id) {
                return repository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Job application not found with id: " + id));
        }

        private void updateEntity(
                        JobApplication application,
                        JobApplicationRequest request) {

                application.setCompanyName(request.getCompanyName().trim());
                application.setRole(request.getRole().trim());
                application.setLocation(
                                request.getLocation() == null
                                                ? null
                                                : request.getLocation().trim());
                application.setApplicationDate(request.getApplicationDate());
                application.setStatus(request.getStatus());
                application.setNotes(
                                request.getNotes() == null
                                                ? null
                                                : request.getNotes().trim());
        }

        private JobApplicationResponse mapToResponse(
                        JobApplication application) {

                JobApplicationResponse response = new JobApplicationResponse();

                response.setId(application.getId());
                response.setCompanyName(application.getCompanyName());
                response.setRole(application.getRole());
                response.setLocation(application.getLocation());
                response.setApplicationDate(application.getApplicationDate());
                response.setStatus(application.getStatus());
                response.setNotes(application.getNotes());
                response.setCreatedAt(application.getCreatedAt());
                response.setUpdatedAt(application.getUpdatedAt());

                return response;
        }
}