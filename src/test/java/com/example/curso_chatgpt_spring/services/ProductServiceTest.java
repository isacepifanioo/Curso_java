package com.example.curso_chatgpt_spring.services;

import com.example.curso_chatgpt_spring.entity.Category;
import com.example.curso_chatgpt_spring.entity.Product;
import com.example.curso_chatgpt_spring.exception.ResourceNotFoundException;
import com.example.curso_chatgpt_spring.repository.CategoryRepository;
import com.example.curso_chatgpt_spring.repository.ProductRepository;
import com.example.curso_chatgpt_spring.repository.TagRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.stubbing.OngoingStubbing;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private TagRepository tagRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    public void deveRetornaUmProdutoPorId() {
        Category category = new Category();
        category.setName("Eletronico");
        Product entity = new Product();
        entity.setId(1L);
        entity.setNome("Notebook");
        entity.setPrice(3000D);
        entity.setCategory(category);
        entity.setTags(List.of());


        when(productRepository.findById(anyLong())).thenReturn(Optional.of(entity));
        Product product = this.productService.getProduct(1L);

        verify(productRepository, times(1)).findById(anyLong());

        assertAll(
                () -> assertEquals(1L, product.getId()),
                () -> assertEquals("Notebook", product.getNome()),
                () -> assertEquals(3000D, product.getPrice()),
                () -> assertEquals("Eletronico", product.getCategory().getName()),
                () -> assertEquals(List.of(), product.getTags())
        );
    }

    @Test
    public void deveRetornaUmResourceNotFoundPreocurandoProdutoPorId() {
        when(productRepository.findById(anyLong())).thenThrow(new ResourceNotFoundException("product not found"));
        ResourceNotFoundException resourceNotFoundException = assertThrows(ResourceNotFoundException.class, () -> productService.getProduct(1L));
        assertEquals("product not found", resourceNotFoundException.getMessage());
    }

    @Test
    public void deveExcluirUmProdutoPorId() {
        this.productService.removeProduct(1L);
        verify(productRepository, atLeastOnce()).deleteById(anyLong());
    }

}
