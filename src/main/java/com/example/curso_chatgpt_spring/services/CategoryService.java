package com.example.curso_chatgpt_spring.services;

import com.example.curso_chatgpt_spring.dtos.CategoryRequestDto;
import com.example.curso_chatgpt_spring.dtos.CategoryResponseDto;
import com.example.curso_chatgpt_spring.entity.Category;
import com.example.curso_chatgpt_spring.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<CategoryResponseDto> getCategories() {
        return this.categoryRepository.findAll().stream().map((category) -> new CategoryResponseDto(category.getId(), category.getName())).toList();
    }

    public Category saveCategory(CategoryRequestDto categoryRequestDto) {
        Category category = new Category();
        category.setName(categoryRequestDto.name());
        return this.categoryRepository.save(category);
    }
}
