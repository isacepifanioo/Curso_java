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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InOrder;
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
    public void deveRetornaUmErrorRuntimeExceptionAoTentaExecutarOMetodoSaveProduct() {
        ProductRequestDto productRequestDto = new ProductRequestDto("Notebook sasa", 2300D, 5, "Tecnologia", List.of("Eletrico", "Tecnologia"));
        when(tagRepository.findByName(anyString())).thenThrow(new RuntimeException("A tag não existe"));
        RuntimeException runtimeException = assertThrows(RuntimeException.class, () -> this.productService.saveProduct(productRequestDto));
        verify(tagRepository).findByName(anyString());
        assertEquals("A tag não existe", runtimeException.getMessage());
    }

    @Test
    public void deveSalvaProduto() {
        ProductRequestDto productRequestDto = new ProductRequestDto("Notebook sasa", 2300D, 5, "Tecnologia", List.of("Eletrico", "Tecnologia"));
        Tag tag1 = new Tag();
        Tag tag2 = new Tag();
        tag1.setNome(productRequestDto.tags().getFirst());
        tag2.setNome(productRequestDto.tags().getLast());
        Category category = new Category();
        category.setName(productRequestDto.category());
        Product product = new Product();
        product.setId((long) 1);
        product.setNome("Notebook");
        product.setPrice(productRequestDto.price());
        product.setCategory(category);
        product.setTags(List.of(tag1, tag2));


        when(this.tagRepository.findByName(eq("Eletrico"))).thenReturn(Optional.of(tag1));
        when(this.tagRepository.findByName(eq("Tecnologia"))).thenReturn(Optional.of(tag2));
        when(productRepository.save(any(Product.class))).thenReturn(product);
        when(categoryRepository.save(any(Category.class))).thenReturn(category);

        ProductResponseDto productResponseDto = productService.saveProduct(productRequestDto);
        InOrder order = inOrder(tagRepository, categoryRepository, productRepository);

        order.verify(tagRepository, times(2)).findByName(anyString());
        order.verify(categoryRepository, atLeastOnce()).save(any(Category.class));
        order.verify(productRepository, atLeastOnce()).save(any(Product.class));

        assertAll(
                () -> assertEquals(1L, productResponseDto.id()),
                () -> assertEquals("Notebook", productResponseDto.name()),
                () -> assertEquals(2300D, productResponseDto.price()),
                () -> assertEquals("Tecnologia", productResponseDto.category()),
                () -> assertEquals(List.of("Eletrico", "Tecnologia"), productResponseDto.tags())
        );
    }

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
