package com.example.curso_chatgpt_spring.repository;

import com.example.curso_chatgpt_spring.entity.Category;
import com.example.curso_chatgpt_spring.entity.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    public void deveSalvarProdutoEConsultarPorName() {
        Category category = new Category();
        category.setName("Tecnologia");
        this.categoryRepository.save(category);

        Product response = new Product();
        response.setNome("Notebook");
        response.setPrice(4500.00D);
        response.setStock(150);
        response.setCategory(category);
        response.setTags(List.of());

        Product save = productRepository.save(response);


        Product product = productRepository.findByNome(save.getNome()).orElseThrow();

        assertAll(
                () -> assertNotNull(product.getId()),
                () -> assertEquals("Notebook", product.getNome()),
                () -> assertEquals(4500.00D, product.getPrice()),
                () -> assertEquals(150, product.getStock()),
                () -> assertEquals("Tecnologia", product.getCategory().getName())
        );

    }

}
