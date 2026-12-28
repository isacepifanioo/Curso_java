package com.example.curso_chatgpt_spring.services;

import com.example.curso_chatgpt_spring.dtos.ProductRequestDto;
import com.example.curso_chatgpt_spring.dtos.ProductResponseDto;
import com.example.curso_chatgpt_spring.entity.Product;
import com.example.curso_chatgpt_spring.entity.Tag;
import com.example.curso_chatgpt_spring.repository.ProductRepository;
import com.example.curso_chatgpt_spring.repository.TagRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@ActiveProfiles("test")
public class ProductServiceIntegrationTest {
    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private TagRepository tagRepository;

    @Test
    public void deveSalvarPeloServicePegarPeloRepository() {
        ProductRequestDto productRequestDto = new ProductRequestDto("Notebook sasa", 2300D, 5, "Tecnologia", List.of("Eletrico", "Tecnologia"));

        for (String tag : productRequestDto.tags()) {
            tagRepository.findByName(tag).orElseGet(() -> {
                Tag entityTag = new Tag();
                entityTag.setNome(tag);
                return this.tagRepository.save(entityTag);
            });
        }

        ProductResponseDto productResponseDto = this.productService.saveProduct(productRequestDto);
        Product byId = this.productRepository.findById(productResponseDto.id()).orElseThrow();

        assertAll(
                () -> assertEquals(productResponseDto.id(), byId.getId()),
                () -> assertEquals(productResponseDto.name(), byId.getNome()),
                () -> assertEquals(productResponseDto.price(), byId.getPrice())
        );
    }
}
