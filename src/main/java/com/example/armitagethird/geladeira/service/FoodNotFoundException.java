package com.example.armitagethird.geladeira.service;

public class FoodNotFoundException extends RuntimeException {

    public FoodNotFoundException(Long id) {
        super("Alimento " + id + " não encontrado");
    }
}
