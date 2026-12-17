package com.example.curso_chatgpt_spring.dtos;

import jakarta.validation.constraints.NotBlank;

public record RefreshTokenDto(@NotBlank String refresh) {
}
