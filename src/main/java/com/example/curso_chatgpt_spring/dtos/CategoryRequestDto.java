package com.example.curso_chatgpt_spring.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequestDto(@NotBlank @Size(min = 3, max = 50, message = "precisa ter entre 3 a 50 caractere") String name) {
}
