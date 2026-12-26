package com.example.curso_chatgpt_spring.services;

import com.example.curso_chatgpt_spring.entity.Category;
import com.example.curso_chatgpt_spring.entity.Product;
import com.example.curso_chatgpt_spring.repository.CategoryRepository;
import com.example.curso_chatgpt_spring.repository.ProductRepository;
import com.example.curso_chatgpt_spring.repository.TagRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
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

}
