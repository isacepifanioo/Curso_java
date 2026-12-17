package com.example.curso_chatgpt_spring.services;

import com.example.curso_chatgpt_spring.dtos.ProductRequestDto;
import com.example.curso_chatgpt_spring.dtos.ProductResponseDto;
import com.example.curso_chatgpt_spring.entity.Category;
import com.example.curso_chatgpt_spring.entity.Product;
import com.example.curso_chatgpt_spring.entity.Tag;
import com.example.curso_chatgpt_spring.exception.ResourceNotFoundException;
import com.example.curso_chatgpt_spring.repository.CategoryRepository;
import com.example.curso_chatgpt_spring.repository.ProductRepository;
import com.example.curso_chatgpt_spring.repository.TagRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
    @Mock
    private ProductRepository productRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private TagRepository tagRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    public void testaCreateProduct() {
        ProductRequestDto productRequestDto = new ProductRequestDto("Mesa", 2000D, 1, "Mecanico", List.of());
        Category category = new Category();
        category.setName("Mecanico");

        Product product = new Product();
        product.setNome("Mesa");
        product.setPrice(2000D);
        product.setCategory(category);
        product.setStock(productRequestDto.stock());
        product.setTags(new ArrayList<>());



        when(productRepository.save(any(Product.class))).thenReturn(product);

        ProductResponseDto product1 = productService.saveProduct(productRequestDto);

        assertNotNull(product1);

        ArgumentCaptor<Product> captor = ArgumentCaptor.forClass(Product.class);

        verify(productRepository).save(captor.capture());

        assertEquals("Mesa", captor.getValue().getNome());
        assertEquals(2000, captor.getValue().getPrice());
    }

    @Test
    @DisplayName("Pegar o usuario no service do produto por id")
    public void testaPegarUsuario() {
        Product product = new Product();
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        Product product1 = productService.getProduct(1L);

        assertNotNull(product1);

        verify(productRepository).findById(1L);
        verify(productRepository, never()).deleteById(1L);
    }

    @Test
    public void testarPegarProdutoNaoEncontrado() {
        Product product = new Product();
        when(productRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> productService.getProduct(1L));

        verify(productRepository).findById(1L);
    }
}
