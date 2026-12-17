package com.example.curso_chatgpt_spring.controllers;

import com.example.curso_chatgpt_spring.dtos.TagRequestDto;
import com.example.curso_chatgpt_spring.dtos.TagResponseDto;
import com.example.curso_chatgpt_spring.services.TagService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tag")
public class TagController {
    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    @GetMapping
    public ResponseEntity<List<TagResponseDto>> getTags() {
        List<TagResponseDto> tags = this.tagService.getTags();
        return ResponseEntity.ok(tags);
    }

    @PostMapping
    public ResponseEntity<TagResponseDto> saveTag(@Valid @RequestBody TagRequestDto tagRequestDto) {
        TagResponseDto tags = this.tagService.saveTag(tagRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(tags);
    }
}
