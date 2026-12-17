package com.example.curso_chatgpt_spring.services;

import com.example.curso_chatgpt_spring.dtos.ProductRequestDto;
import com.example.curso_chatgpt_spring.dtos.ProductResponseDto;
import com.example.curso_chatgpt_spring.entity.Category;
import com.example.curso_chatgpt_spring.entity.Product;
import com.example.curso_chatgpt_spring.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@ActiveProfiles("dev")
public class ProductServiceIntegrationTest {
    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    @Test
    public void TestaPegaProductSalvoNoBanco() {
        Category category = new Category();
        category.setName("tecnologia");

        ProductRequestDto productRequestDto = new ProductRequestDto("Teclado", 200D, 4, category.getName(), List.of());

        ProductResponseDto save = this.productService.saveProduct(productRequestDto);

        assertNotNull(save);

        Product productDb = this.productService.getProduct(save.id());

        assertEquals("Teclado", productDb.getNome());
    }
}
