package com.example.curso_chatgpt_spring.utils;

import com.example.curso_chatgpt_spring.dtos.ProductRequestDto;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductValidatorTest {

    @ParameterizedTest
    @MethodSource("productProvider")
    public void devePassarPorTodosOsTeste(ProductRequestDto productRequestDto, boolean expect) {
        assertEquals(expect, new ProductValidator().isValidProduct(productRequestDto.name(), productRequestDto.price(), productRequestDto.stock()));
    }

    static Stream<Arguments> productProvider() {
        return Stream.of(
                Arguments.of(new ProductRequestDto(
                        null,
                        3500.00,
                        10,
                        "Informática",
                        List.of("Tecnologia", "Computadores", "Eletrônicos")), false),
                Arguments.of(new ProductRequestDto(
                        "Mouse Logitech G203",
                        -120.00,
                        25,
                        "Periféricos",
                        List.of("Mouse", "Gamer", "Acessórios")), false),
                Arguments.of(new ProductRequestDto(
                        "Teclado Mecânico Redragon",
                        250.00,
                        15,
                        "Periféricos",
                        List.of("Teclado", "Gamer", "Mecânico")), true)
        );
    }

}
