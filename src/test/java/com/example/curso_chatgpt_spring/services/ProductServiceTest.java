package com.example.curso_chatgpt_spring.services;

import com.example.curso_chatgpt_spring.repository.CategoryRepository;
import com.example.curso_chatgpt_spring.repository.ProductRepository;
import com.example.curso_chatgpt_spring.repository.TagRepository;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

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

}
