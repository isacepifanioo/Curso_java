package com.example.curso_chatgpt_spring.utils;

public class Calculadora {

    public int somar(int a, int b) {
        return a + b;
    }

    public int subtrair(int a, int b) {
        return a - b;
    }

    public int multiplicar(int a, int b) {
        return a * b;
    }

    public double divisao(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("O numero não pode ser dividio por 0");
        }
        return (double) a / b;
    }

    public boolean isPositivo(Integer num) {
        if(num == null || num < 0) {
            return false;
        }

        return true;
    }

}
