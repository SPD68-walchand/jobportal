package com.eazybytes.jobportal.dto;

import com.eazybytes.jobportal.entity.JobApplication;
import jakarta.validation.constraints.NotNull;

public record UpdateJobApplicationDto(
        @NotNull(message = "Application ID is required")
        Long applicationId,
        @NotNull(message = "status is required")
        JobApplicationStatus status,
        String notes
) {
}
