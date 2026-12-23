package com.easybytes.section7.dto;

import java.time.Instant;

public record ContactDto(
        Long id,
        Instant createdAt,
        String createdBy,
        String email,
        String message,
        String name,
        String status,
        String subject,
        Instant updatedAt,
        String updatedBy,
        String userType
) {
}
