package com.example.curso_chatgpt_spring.controllers;

import com.example.curso_chatgpt_spring.dtos.CategoryRequestDto;
import com.example.curso_chatgpt_spring.dtos.CategoryResponseDto;
import com.example.curso_chatgpt_spring.entity.Category;
import com.example.curso_chatgpt_spring.services.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponseDto>> getCategory() {
        List<CategoryResponseDto> categories = this.categoryService.getCategories();
        return ResponseEntity.ok(categories);
    }

    @PostMapping
    public ResponseEntity<Category> saveCategory(@Valid @RequestBody CategoryRequestDto categoryRequestDto) {
        Category category = this.categoryService.saveCategory(categoryRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(category);
    }
}
