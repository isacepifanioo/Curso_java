package com.example.curso_chatgpt_spring.repository;

import com.example.curso_chatgpt_spring.entity.Category;
import com.example.curso_chatgpt_spring.entity.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.ActiveProfiles;

import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class ProductRepositoryTest {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    public void pegarProdutoSalvoNoRepositorio() {
        Category category = new Category();
        category.setName("Tecnologia");

        this.categoryRepository.save(category);

        Product product = new Product();
        product.setNome("Mesa novo produto");
        product.setPrice(2000D);
        product.setCategory(category);
        product.setStock(100);
        product.setTags(new ArrayList<>());

        Product productSave = productRepository.save(product);

        assertNotNull(productSave);

        List<Product> mesa = this.productRepository.findByNomeContainsIgnoreCase("Mesa novo produto");

        assertEquals("Mesa novo produto", mesa.getFirst().getNome());
        assertEquals(2000D, mesa.getFirst().getPrice());
        assertEquals(100, mesa.getFirst().getStock());
    }
}
