package com.example.curso_chatgpt_spring.repository;
import com.example.curso_chatgpt_spring.entity.Product;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByNome(String nome);

    List<Product> findByCategory_NameIgnoreCase(String category);

    List<Product> findByTags_NameIgnoreCase(String tag);

    List<Product> findByNomeContainsIgnoreCase(String nome);

    List<Product> findByPriceGreaterThan(Double price);

    List<Product> findByPriceBetween(Double min, Double max);

    @Query("SELECT p FROM Product p WHERE p.stock > :stock AND p.price < :price")
    List<Product> findByStockGreaterThanAndPriceLessThan(@Param("stock") Integer stock, @Param("price") Double price);

    @Query("SELECT p FROM Product p JOIN FETCH p.category")
    List<Product> findAllWithCategory();

    @EntityGraph(attributePaths = {"tags"})
    List<Product> findAll();
}