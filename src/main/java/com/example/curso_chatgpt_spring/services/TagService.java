package com.example.curso_chatgpt_spring.services;

import com.example.curso_chatgpt_spring.dtos.TagRequestDto;
import com.example.curso_chatgpt_spring.dtos.TagResponseDto;
import com.example.curso_chatgpt_spring.entity.Tag;
import com.example.curso_chatgpt_spring.repository.TagRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagService {
    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public List<TagResponseDto> getTags() {
        return this.tagRepository.findAll().stream().map((tag) -> new TagResponseDto(tag.getId(), tag.getNome())).toList();
    }

    public TagResponseDto saveTag(TagRequestDto tagRequestDto) {
        Tag tag = new Tag();
        tag.setNome(tagRequestDto.name());
        Tag save = this.tagRepository.save(tag);
        return new TagResponseDto(save.getId(), save.getNome());
    }
}
