package com.example.curso_chatgpt_spring.controllers;

import com.example.curso_chatgpt_spring.entity.Category;
import com.example.curso_chatgpt_spring.entity.Product;
import com.example.curso_chatgpt_spring.repository.CategoryRepository;
import com.example.curso_chatgpt_spring.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class ProductControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    public void deveSalvarProdutoNoRepositoryBuscarPorId() throws Exception {
        Category category = new Category();
        category.setName("tecnologia");
        Category categorySave = this.categoryRepository.save(category);

        Product product = new Product();
        product.setNome("Notebook");
        product.setPrice(2400.00D);
        product.setStock(150);
        product.setCategory(categorySave);
        product.setTags(List.of());

        Product save = this.productRepository.save(product);

        assertNotNull(save.getId());
        System.out.println("save.getId() = " + save.getId());

        mockMvc.perform(get("/api/product/1"))
                .andExpect(status().isOk());

    }

}
