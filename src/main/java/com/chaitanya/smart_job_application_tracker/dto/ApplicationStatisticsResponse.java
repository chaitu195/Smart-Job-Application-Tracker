package com.chaitanya.smart_job_application_tracker.dto;

public class ApplicationStatisticsResponse {

    private long totalApplications;
    private long appliedCount;
    private long assessmentCount;
    private long interviewCount;
    private long offeredCount;
    private long rejectedCount;

    public ApplicationStatisticsResponse(
            long totalApplications,
            long appliedCount,
            long assessmentCount,
            long interviewCount,
            long offeredCount,
            long rejectedCount) {

        this.totalApplications = totalApplications;
        this.appliedCount = appliedCount;
        this.assessmentCount = assessmentCount;
        this.interviewCount = interviewCount;
        this.offeredCount = offeredCount;
        this.rejectedCount = rejectedCount;
    }

    public long getTotalApplications() {
        return totalApplications;
    }

    public long getAppliedCount() {
        return appliedCount;
    }

    public long getAssessmentCount() {
        return assessmentCount;
    }

    public long getInterviewCount() {
        return interviewCount;
    }

    public long getOfferedCount() {
        return offeredCount;
    }

    public long getRejectedCount() {
        return rejectedCount;
    }
}