package com.example.hr_backend.dto.auth;

public record JwtAuthResponse(
        String accessToken,
        String username,
        String tokenType) {
    // Constructor tùy chỉnh: Chỉ cần truyền token và username,
    // hệ thống sẽ tự động gán tokenType là "Bearer"
    public JwtAuthResponse(String accessToken, String username) {
        this(accessToken, username, "Bearer");
    }
}