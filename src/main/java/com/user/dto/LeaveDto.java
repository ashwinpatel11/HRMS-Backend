package com.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record LeaveDto(
        @NotBlank(message = "Leave type is required")
        String leaveType,

        @NotBlank(message = "Reason is required")
        String reason,

        @NotNull(message = "Start date is required")
        LocalDate startDate,

        @NotNull(message = "End date is required")
        LocalDate endDate,
        long leaveDays
) {
}