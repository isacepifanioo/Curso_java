package com.example.curso_chatgpt_spring.dtos;

import java.util.List;

public record ProductResponseDto(
     Long id,
     String name,
     double price,
     String category,
     List<String> tags
){}
