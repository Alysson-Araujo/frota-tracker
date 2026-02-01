package com.alysson.frotatracker.application.dto;

import com.alysson.frotatracker.domain.enums.Role;

import java.util.UUID;

public record AuthResponse(
        String token,
        String type,
        UUID userId,
        String name,
        String email,
        Role role
) {
    // Construtor conveniente com tipo padrão "Bearer"
    public AuthResponse(String token, UUID userId, String name, String email, Role role) {
        this(token, "Bearer", userId, name, email, role);
    }
}
