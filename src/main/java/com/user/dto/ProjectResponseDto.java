package com.user.dto;

import java.time.LocalDate;

public record ProjectResponseDto(
        long pid,
        String name,
        String description,
        LocalDate startDate,
        LocalDate endDate,
        String clientName,
        Double budget,
        String managerName,
        String status,
        long numOfEmp



) {
}