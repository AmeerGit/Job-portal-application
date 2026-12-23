package com.easybytes.section7.dto;

public record ContactRequestDto(
        String name,
        String email,
        String subject,
        String message,
        String userType
) {
}