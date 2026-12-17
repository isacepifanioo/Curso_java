package com.example.curso_chatgpt_spring.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class NoTestValidator implements ConstraintValidator<NoTest, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if(value == null) {
            return true;
        }
        return !value.toLowerCase().contains("test");
    }
}
