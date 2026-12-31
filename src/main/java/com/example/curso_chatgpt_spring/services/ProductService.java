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
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;

    private static final Logger logger = LoggerFactory.getLogger(ProductService.class);

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository, TagRepository tagRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.tagRepository = tagRepository;
    }

    public List<ProductResponseDto> getProductsWithTags() {
        return this.productRepository.findAll().stream().map((prod -> new ProductResponseDto(prod.getId(), prod.getNome(), prod.getPrice(), prod.getCategory().getName(), prod.getTags().stream().map(Tag::getNome).toList()))).toList();
    }

    public List<ProductResponseDto> getProductsWithCategory() {
        return this.productRepository.findAllWithCategory().stream().map((prod -> new ProductResponseDto(prod.getId(), prod.getNome(), prod.getPrice(), prod.getCategory().getName(), prod.getTags().stream().map(Tag::getNome).toList()))).toList();
    }

    public List<ProductResponseDto> getProductFilterByTags(String tag) {
        List<Product> products =  this.productRepository.findByTags_NameIgnoreCase(tag);
        return products.stream().map((prod) -> new ProductResponseDto(prod.getId(), prod.getNome(), prod.getPrice(), prod.getCategory().getName(), prod.getTags().stream().map(Tag::getNome).toList())).toList();
    }

    public List<ProductResponseDto> getProductFilterByCategory(String category) {
        List<Product> products =  this.productRepository.findByCategory_NameIgnoreCase(category);
        return products.stream().map((prod) -> new ProductResponseDto(prod.getId(), prod.getNome(), prod.getPrice(), prod.getCategory().getName(), prod.getTags().stream().map(Tag::getNome).toList())).toList();
    }

    public Product getProductByName(String name) {
        return this.productRepository.findByNome(name).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public List<Product> getProductByNameIgnoreCase(String name) {
        return this.productRepository.findByNomeContainsIgnoreCase(name);
    }

    public List<Product> getProductsByPriceGreaterThan(Double price) {
        return this.productRepository.findByPriceGreaterThan(price);
    }

    public List<Product> getProductsByPriceBetween(Double min, Double max) {
        return this.productRepository.findByPriceBetween(min, max);
    }

    public List<Product> getProductsByStockGreaterThanAndPriceLessThan(Integer stock, Double price) {
        return this.productRepository.findByStockGreaterThanAndPriceLessThan(stock, price);
    }

    public Page<Product> getProducts(Integer page, Integer size, String direction, String orderBy) {
        Sort sort =  direction.equalsIgnoreCase("Asc") ? Sort.by(orderBy).ascending() : Sort.by(orderBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return this.productRepository.findAll(pageable);
    }

    public Product getProduct(Long id) {
        return this.productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("product not found"));
    }

    @Transactional
    public ProductResponseDto saveProduct(ProductRequestDto product) {

        logger.info("começo da saveProduct");

        List<Tag> tags = new ArrayList<>();
        Product entity = new Product();
        entity.setNome(product.name());
        entity.setPrice(product.price());
        entity.setStock(product.stock());

        for(String tag : product.tags()) {
            logger.warn("Existe uma possibilidade de não existe essa tag: "+tag);
            Tag tagByName = this.tagRepository.findByName(tag).orElseThrow(() -> new RuntimeException("Tag "+ tag+" not exist"));
            tags.add(tagByName);
        }

        entity.setTags(tags);


        Category categoryEntity = new Category();
        Category category = this.categoryRepository.findByNameIgnoreCase(product.category()).orElseGet(() -> {
            categoryEntity.setName(product.category());
            Category categorySave = this.categoryRepository.save(categoryEntity);
            return categorySave;
        });

        entity.setCategory(category);

        logger.debug("Valor da entity antes de chegar no save do repository: "+ entity);

        Product save = this.productRepository.save(entity);

        ProductResponseDto productResponseDto = new ProductResponseDto(save.getId(), save.getNome(), save.getPrice(), save.getCategory().getName(), save.getTags().stream().map(Tag::getNome).toList());

        logger.info("chegou aqui e porque passou");

        return productResponseDto;
    }

    public Product updateProduct(Long id, ProductRequestDto product) {
        Product getProduct = this.getProduct(id);


        if(product.name() != null) {
            getProduct.setNome(product.name());
        }

        if(product.price() != null) {
            getProduct.setPrice(product.price());
        }

        if(product.stock() != null) {
            getProduct.setStock(product.stock());
        }

        List<String> tags = product.tags();

        if(tags.size() > 0) {

            for (String tag : tags) {
                Tag tagByName = this.tagRepository.findByName(tag).orElseThrow(() -> new RuntimeException("Tag "+ tag+" not exist"));
                List<Tag> list = getProduct.getTags().stream().filter((t) -> t.getNome().equalsIgnoreCase(tag)).toList();
                if(list.isEmpty()) {
                    getProduct.getTags().add(tagByName);
                }
            }

        }

        return this.productRepository.save(getProduct);

    }

    public void removeProduct(Long id) {
        this.productRepository.deleteById(id);
    }

}
