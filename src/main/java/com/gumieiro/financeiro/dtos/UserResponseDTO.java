package com.gumieiro.financeiro.dtos;

import java.time.LocalDateTime;

public record UserResponseDTO(
        String id,
        String email,
        String name,
        LocalDateTime createdAt,
        LocalDateTime updatedAt) {
}
