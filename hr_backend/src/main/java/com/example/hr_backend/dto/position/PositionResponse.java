package com.example.hr_backend.dto.position;

import java.util.UUID;

public record PositionResponse(
        UUID id,
        String code,
        String name,
        String description,
        String level,
        UUID departmentId,
        String departmentName, // Hiển thị tên Khoa trên UI
        Boolean isActive) {
}