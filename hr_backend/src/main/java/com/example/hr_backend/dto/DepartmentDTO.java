package com.example.hr_backend.dto;

import java.util.UUID;

public record DepartmentDTO(
        UUID id,
        String code,
        String name,
        Integer totalEmployees // Chúng ta có thể tính toán thêm trường này để hiển thị dashboard
) {
}