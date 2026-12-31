package com.example.curso_chatgpt_spring.controllers;

import com.example.curso_chatgpt_spring.dtos.ProductRequestDto;
import com.example.curso_chatgpt_spring.dtos.ProductResponseDto;
import com.example.curso_chatgpt_spring.entity.Product;
import com.example.curso_chatgpt_spring.services.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Controller de Produtos", description = "deve gerencia as rotas http de produtos")
@RestController
@RequestMapping("/api/product")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("category")
    public ResponseEntity<List<ProductResponseDto>> getProductsWithCategory() {
        List<ProductResponseDto> productsWithCategory = this.productService.getProductsWithCategory();
        return ResponseEntity.ok(productsWithCategory);
    }

    @GetMapping("tags")
    public ResponseEntity<List<ProductResponseDto>> getProductsWithTags() {
        List<ProductResponseDto> productsWithTags = this.productService.getProductsWithTags();
        return ResponseEntity.ok(productsWithTags);
    }

    @GetMapping
    public ResponseEntity<Page<Product>> getProducts(@RequestParam(defaultValue = "0") Integer page,
                                                     @RequestParam(defaultValue = "10") Integer size,
                                                     @RequestParam(defaultValue = "desc") String direction,
                                                     @RequestParam(defaultValue = "price") String orderBy) {
        Page<Product> products = this.productService.getProducts(page, size, direction, orderBy);
        return ResponseEntity.ok(products);
    }

    @GetMapping(params = "category")
    public ResponseEntity<List<ProductResponseDto>> getProductFilterByCategory(
            @RequestParam("category") String category) {
        List<ProductResponseDto> productFilterByCategory = this.productService.getProductFilterByCategory(category);
        return ResponseEntity.ok(productFilterByCategory);
    }


    @GetMapping(params = "tag")
    public ResponseEntity<List<ProductResponseDto>> getProductFilterByTag(@RequestParam("tag") String tag) {
        List<ProductResponseDto> productFilterTag = this.productService.getProductFilterByTags(tag);
        return ResponseEntity.ok(productFilterTag);
    }

    @GetMapping(params = "name")
    public ResponseEntity<Product> getProductByName(@RequestParam String name) {
        Product product = this.productService.getProductByName(name);
        return ResponseEntity.ok(product);
    }


    @GetMapping(params = "nameIgnoreCase")
    public ResponseEntity<List<Product>> getProductByNameIgnoreCase(@RequestParam("nameIgnoreCase") String name) {
        List<Product> product = this.productService.getProductByNameIgnoreCase(name);
        return ResponseEntity.ok(product);
    }

    @GetMapping(params = "price")
    public ResponseEntity<List<Product>> getProductsByPriceGreaterThan(@RequestParam("price") Double price) {
        List<Product> products = this.productService.getProductsByPriceGreaterThan(price);
        return ResponseEntity.ok(products);
    }

    @GetMapping(params = {"min", "max"})
    public ResponseEntity<List<Product>> getProductsByPriceBetween(@RequestParam("min") Double min,
                                                                   @RequestParam("max") Double max) {
        List<Product> products = this.productService.getProductsByPriceBetween(min, max);
        return ResponseEntity.ok(products);
    }

    @GetMapping(params = {"stock", "price"})
    public ResponseEntity<List<Product>> getProductsByStockGreaterThanAndPriceLessThan(
            @RequestParam("stock") Integer stock, @RequestParam("price") Double price) {
        List<Product> products = this.productService.getProductsByStockGreaterThanAndPriceLessThan(stock, price);
        return ResponseEntity.ok(products);
    }


    @Operation(summary = "Buscar produto", description = "deve buscar produto por id")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Pegar produto por id"), @ApiResponse(responseCode = "404", description = "produto não encontrado")})
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        Product product = this.productService.getProduct(id);
        return ResponseEntity.ok(product);
    }

    @Operation(summary = "salvar um produto", description = "deve salvar um produto")
    @ApiResponses(value = {@ApiResponse(responseCode = "201", description = "produto salvo"), @ApiResponse(responseCode = "400", description = "tag não existe")})
    @PostMapping
    public ResponseEntity<ProductResponseDto> saveProduct(@Valid @RequestBody ProductRequestDto productRequestDto) {
        ProductResponseDto product = this.productService.saveProduct(productRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    @Operation(summary = "atualiza produto", description = "atualiza um produto pelo seu identificado")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "atualizar o prooduto"), @ApiResponse(responseCode = "404", description = "produto não encontrado") })
    @PatchMapping("{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id,
                                                 @Valid @RequestBody ProductRequestDto productRequestDto) {
        Product product = this.productService.updateProduct(id, productRequestDto);
        return ResponseEntity.ok(product);
    }

    @Operation(summary = "deleta produto", description = "atualizar o produto pelo identificador")
    @ApiResponses(value = { @ApiResponse(responseCode = "204", description = "produto deletado"), @ApiResponse(responseCode = "404", description = "produto não encontrado") })
    @DeleteMapping("{id}")
    public ResponseEntity<Void> removeProduct(@PathVariable Long id) {
        this.productService.removeProduct(id);
        return ResponseEntity.noContent().build();
    }
}
