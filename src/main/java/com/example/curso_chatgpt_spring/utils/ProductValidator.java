package com.example.curso_chatgpt_spring.utils;

public class ProductValidator {

    public boolean isValidPrice(double price) {
        return price > 0;
    }

    public boolean isValidStock(int stock) {
        return stock >= 0;
    }

    public boolean isValidProduct(String name, double price, int stock) {

        if (name == null || name.isBlank()) {
            return false;
        }

        if (price <= 0) {
            return false;
        }

        return stock >= 0;
    }
}