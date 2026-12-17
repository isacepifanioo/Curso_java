package com.example.curso_chatgpt_spring.utils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class CalculadoraTest {

    private Calculadora calculadora;

    @BeforeEach
    void createNewCalculadora() {
        this.calculadora = new Calculadora();
    }

    @Test
    public void somar() {
        int result = calculadora.somar(10, 15);
        assertEquals(25, result);
    }

    @Test
    public void subtrair() {
        int result = calculadora.subtrair(10, 15);
        assertEquals(-5, result);
    }

    @Test
    public void multiplicar() {
        int result = calculadora.multiplicar(10, 15);
        assertEquals(150, result);
    }

    @Nested
    class Divisao {
        @ParameterizedTest()
        @CsvSource({
                "15, 15, 1",
                "8, 2, 4",
                "100, 10, 10"
        })
        public void divisao(int a, int b, double resultadoParameter) {
            double result = calculadora.divisao(a, b);
            assertEquals(resultadoParameter, result);
        }

        @Test
        public void testaError() {
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> calculadora.divisao(10, 0));
            assertEquals("O numero não pode ser dividio por 0", exception.getMessage());
        }
    }

}
