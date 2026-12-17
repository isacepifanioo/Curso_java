package com.example.curso_chatgpt_spring.dtos;

import com.example.curso_chatgpt_spring.validation.NoTest;
import jakarta.validation.constraints.*;

import java.util.List;

public record ProductRequestDto(
        @NotBlank(message = "O valor não pode estar vazio")
        @Size(min = 5, max = 100, message = "O valor precisa estar entre 5 a 100 caractere")
        @NoTest
        String name,
        @NotNull(message = "o valor não pode ser nulo")
        @Positive
        Double price,
        @NotNull(message = "o valor não pode ser nulo")
        @PositiveOrZero
        Integer stock,
        @NotBlank(message = "o valor não pode ser nulo")
        String category,
        List<@NotBlank String> tags
) {
}
