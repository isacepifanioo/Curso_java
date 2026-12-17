package com.example.curso_chatgpt_spring.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TagRequestDto(@NotBlank @Size(min = 2, max = 30, message = "precisa ter entre 2 a 30 caractere") String name) {
}
