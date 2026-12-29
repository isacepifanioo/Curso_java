package com.example.curso_chatgpt_spring.controllers;

import com.example.curso_chatgpt_spring.dtos.ProductRequestDto;
import com.example.curso_chatgpt_spring.dtos.ProductResponseDto;
import com.example.curso_chatgpt_spring.entity.Category;
import com.example.curso_chatgpt_spring.entity.Product;
import com.example.curso_chatgpt_spring.entity.Tag;
import com.example.curso_chatgpt_spring.services.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @Test
    public void deveBuscarProdutoPorId() throws Exception {

        Category category = new Category();
        category.setName("Eletrônicos");
        Tag tag1 = new Tag();
        Tag tag2 = new Tag();
        tag1.setNome("promoção");
        tag2.setNome("novidade");
        Product response = new Product();
        response.setId(1L);
        response.setNome("Notebook");
        response.setPrice(4500.00D);
        response.setStock(150);
        response.setCategory(category);
        response.setTags(List.of(tag1, tag2));

        when(productService.getProduct(1L)).thenReturn(response);

        mockMvc.perform(get("/api/product/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Notebook"))
                .andExpect(jsonPath("$.price").value(4500.00D))
                .andExpect(jsonPath("$.stock").value(150))
                .andExpect(jsonPath("$.category.name").value("Eletrônicos"))
                .andExpect(jsonPath("$.tags[0].nome").value("promoção"))
                .andExpect(jsonPath("$.tags[1].nome").value("novidade"))
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));

    }

    @Test
    public void deveBuscarProdutoSalvo() throws Exception{
        ProductResponseDto responseDto = new ProductResponseDto(1L, "Notebook", 4500.00D, "Eletrônicos", List.of("promoção", "novidade"));
        when(productService.saveProduct(any(ProductRequestDto.class))).thenReturn(responseDto);

        mockMvc.perform(post("/api/product")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "name": "Notebook",
                        "price": 4500.00,
                        "stock": 0,
                        "category": "Eletrônicos",
                        "tags": ["promoção", "novidade"]
                    }
                    """))
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Notebook"))
                .andExpect(jsonPath("$.price").value(4500.00D))
                .andExpect(jsonPath("$.category").value("Eletrônicos"))
                .andExpect(jsonPath("$.tags[0]").value("promoção"))
                .andExpect(jsonPath("$.tags[1]").value("novidade"));

    }

    @Test
    public void deveBuscarProdutoAtualizado() throws Exception {
        Category category = new Category();
        category.setName("Eletrônicos");
        Tag tag1 = new Tag();
        Tag tag2 = new Tag();
        tag1.setNome("promoção");
        tag2.setNome("novidade");
        Product response = new Product();
        response.setId(1L);
        response.setNome("Notebook");
        response.setPrice(4500.00D);
        response.setStock(150);
        response.setCategory(category);
        response.setTags(List.of(tag1, tag2));

        when(productService.updateProduct(anyLong(), any(ProductRequestDto.class))).thenReturn(response);

        mockMvc.perform(patch("/api/product/1")
                .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                    {
                        "name": "Notebook",
                        "price": 4500.00,
                        "stock": 0,
                        "category": "Eletrônicos",
                        "tags": ["promoção", "novidade"]
                    }
                    """))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nome").value("Notebook"))
                .andExpect(jsonPath("$.price").value(4500.00D))
                .andExpect(jsonPath("$.category.name").value("Eletrônicos"))
                .andExpect(jsonPath("$.tags[0].nome").value("promoção"))
                .andExpect(jsonPath("$.tags[1].nome").value("novidade"));
    }

    @Test
    public void deveDeletaProdutoPorIdEnviarSemCorpo() throws Exception {
        mockMvc.perform(delete("/api/product/1"))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));
        verify(productService, atLeastOnce()).removeProduct(eq(1L));
    }

}
