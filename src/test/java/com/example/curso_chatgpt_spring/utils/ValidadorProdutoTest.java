package com.example.curso_chatgpt_spring.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class ValidadorProdutoTest {
    private ValidadorProduto validadorProduto;

    @BeforeEach
    void config() {
        this.validadorProduto = new ValidadorProduto();
    }
    @Test
    public void testaPrecoPositivo() {
        assertTrue(this.validadorProduto.precoValido(5));
    }

    @Test
    public void testaPrecoZero() {
        assertFalse(this.validadorProduto.precoValido(0));
    }

    @Test
    public void testaPrecoNegativo() {
        assertFalse(this.validadorProduto.precoValido(-5));
    }

    @Test
    public void testaEstoquePositivo() {
        assertTrue(this.validadorProduto.estoqueDisponivel(5));
    }

    @Test
    public void testaEstoqueZero() {
        assertFalse(this.validadorProduto.estoqueDisponivel(0));
    }

    @Test
    public void testaEstoqueNegativo() {
        assertFalse(this.validadorProduto.estoqueDisponivel(-5));
    }

    @ParameterizedTest
    @CsvSource({"100, 10, 90", "100, 50, 50", "100, 100, 0"})
    public void testaCalculo(double preco, double desconto, double result) {
        assertEquals(this.validadorProduto.calcularDesconto(preco, desconto), result);
    }

    @Test
    public void testaCalculoZero() {
        assertEquals(10, this.validadorProduto.calcularDesconto(10, 0));
    }

    @Test
    public void testaCalculoNegativo() {
        assertThrows(IllegalArgumentException.class, () -> this.validadorProduto.calcularDesconto(10, -5));
    }

    @Test
    public void testaCalculoMaiorQueCem() {
        assertThrows(IllegalArgumentException.class, () -> this.validadorProduto.calcularDesconto(10, 120));
    }

}
