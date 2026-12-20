package com.example.armitagethird.geladeira.service;

public class FoodNameConflictException extends RuntimeException {

    public FoodNameConflictException(String name) {
        super("Já existe um alimento com o nome '" + name + "'");
    }
}
