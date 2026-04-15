package com.example.hr_backend.dto;

import java.util.UUID;

public record EmployeeDTO(
        UUID id,
        String code,
        String fullName,
        String email,
        String departmentName,
        String positionName,
        Boolean isActive) {
}