package com.example.curso_chatgpt_spring.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
public class ProductServiceIntegrationTest {
    @Autowired
    private ProductService productService;
}
