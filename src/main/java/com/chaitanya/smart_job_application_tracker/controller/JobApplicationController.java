package com.chaitanya.smart_job_application_tracker.controller;

import com.chaitanya.smart_job_application_tracker.dto.ApplicationStatisticsResponse;
import com.chaitanya.smart_job_application_tracker.dto.JobApplicationRequest;
import com.chaitanya.smart_job_application_tracker.dto.JobApplicationResponse;
import com.chaitanya.smart_job_application_tracker.entity.ApplicationStatus;
import com.chaitanya.smart_job_application_tracker.service.JobApplicationService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/applications")
public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<JobApplicationResponse> create(
            @Valid @RequestBody JobApplicationRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<Page<JobApplicationResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "applicationDate") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        return ResponseEntity.ok(
                service.getAll(page, size, sortBy, sortDir));
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobApplicationResponse> getById(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobApplicationResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody JobApplicationRequest request) {

        return ResponseEntity.ok(
                service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/company")
    public ResponseEntity<List<JobApplicationResponse>> searchByCompany(
            @RequestParam String name) {

        return ResponseEntity.ok(
                service.searchByCompany(name));
    }

    @GetMapping("/search/role")
    public ResponseEntity<List<JobApplicationResponse>> searchByRole(
            @RequestParam String role) {

        return ResponseEntity.ok(
                service.searchByRole(role));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<JobApplicationResponse>> filterByStatus(
            @PathVariable ApplicationStatus status) {

        return ResponseEntity.ok(
                service.filterByStatus(status));
    }

    @GetMapping("/statistics")
    public ResponseEntity<ApplicationStatisticsResponse> getStatistics() {

        return ResponseEntity.ok(
                service.getStatistics());
    }
}