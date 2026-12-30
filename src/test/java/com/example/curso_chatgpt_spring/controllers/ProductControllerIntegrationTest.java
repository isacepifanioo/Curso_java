package com.example.curso_chatgpt_spring.controllers;

import com.example.curso_chatgpt_spring.entity.Category;
import com.example.curso_chatgpt_spring.entity.Product;
import com.example.curso_chatgpt_spring.repository.CategoryRepository;
import com.example.curso_chatgpt_spring.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestComponent;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MvcResult;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
public class ProductControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgreSQLContainer = new PostgreSQLContainer("postgres:17");

    @Test
    public void deveSalvarProdutoNoRepositoryBuscarPorId() throws Exception {
        Category category = new Category();
        category.setName("maça");
        Category categorySave = this.categoryRepository.save(category);

        Product product = new Product();
        product.setNome("Notebook");
        product.setPrice(2400.00D);
        product.setStock(150);
        product.setCategory(categorySave);
        product.setTags(List.of());

        Product save = this.productRepository.save(product);

        assertNotNull(save.getId());

        mockMvc.perform(get("/api/product/1")).andExpect(status().isOk());

    }

    @Test
    public void deveSalvarProduct() throws Exception {
        Category category = new Category();
        category.setName("tecnologia");
        this.categoryRepository.save(category);

        String json = """
                    {
                        "name": "Notebook",
                        "price": 2400.0,
                        "stock": 150,
                        "category": "tecnologia",
                        "tags": []
                    }
                """;
        MvcResult mvcResult = mockMvc.perform(post(("/api/product")).with(user("user").roles("ADMIN"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Notebook"))
                .andExpect(jsonPath("$.id").exists()).andReturn();


        ObjectMapper objectMapper = new ObjectMapper();
        String result = mvcResult.getResponse().getContentAsString();
        Long id = objectMapper.readTree(result).get("id").asLong();

        Product product = this.productRepository.findById(id).orElseThrow();

        assertNotNull(product.getId());
        assertEquals("Notebook", product.getNome());

    }

}
