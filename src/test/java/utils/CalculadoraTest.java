package utils;

import com.example.curso_chatgpt_spring.utils.Calculadora;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {
    private Calculadora calculadora;

    @BeforeAll
    static void initTestCalculadora() {
        System.out.println("Iniciado Teste Calculadora");
    }

    @BeforeEach
    void createdCalculadoraClass() {
        this.calculadora = new Calculadora();
    }

    @ParameterizedTest
    @CsvSource({
        "5, 10, 15",
        "50, 40, 90",
        "80, 80, 160",
        "10, 25, 35"
    })
    public void deveSomarDiferenteNumeros(int a, int b, int result) {
        assertEquals(result, this.calculadora.somar(a, b));
    }

    @ParameterizedTest
    @CsvSource({
            "10, 5, 5",
            "25, 10, 15",
            "80, 75, 5",
    })
    public void deveSubtrairDiferenteNumeros(int a, int b, int result) {
        assertEquals(result, calculadora.subtrair(a, b));
    }

    @Test
    public void deveExecutarTodasAsPosibilidadeDoMetodoIsPositivo() {
        assertTrue(calculadora.isPositivo(50));
        assertAll(
            () -> assertFalse(calculadora.isPositivo(-50)),
            () -> assertFalse(calculadora.isPositivo(null)),
            () -> assertTrue(calculadora.isPositivo(50))
        );
    }


    @Nested
    class DivisaoTest {

        @ParameterizedTest
        @CsvSource({
                "40, 2, 20",
                "15, 3, 5",
                "6, 3, 2"
        })
        public void deveDividirTodosOsNumero(int a, int b, double result) {
            assertEquals(result, calculadora.divisao(a,b));
        }
        @Test
        public void deveExecutarUmArithmeticException() {
            assertThrows(ArithmeticException.class, () -> calculadora.divisao(10, 0));
        }
    }
}
