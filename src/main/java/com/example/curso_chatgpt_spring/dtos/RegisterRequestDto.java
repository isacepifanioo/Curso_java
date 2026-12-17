package com.example.curso_chatgpt_spring.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterRequestDto(@NotBlank String username, @NotBlank @Email String email, @NotBlank String password) {
}
