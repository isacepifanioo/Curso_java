package com.example.curso_chatgpt_spring.utils;

public class ValidadorProduto {
    public boolean precoValido(double preco) {
        return preco > 0;
    }

    public boolean estoqueDisponivel(int estoque) {
        return estoque > 0;
    }

    public double calcularDesconto(double preco, double desconto) {
        if (preco <= 0 || desconto < 0 || desconto > 100) {
            throw new IllegalArgumentException("Dados inválidos");
        }

        return preco - (preco * desconto / 100);
    }
}
