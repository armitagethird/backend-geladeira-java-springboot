package com.example.armitagethird.geladeira.dto;

import com.example.armitagethird.geladeira.model.Food;

import java.time.LocalDateTime;

public record FoodResponse(Long id, String name, LocalDateTime expirationDate, Integer quantity) {

    public static FoodResponse from(Food food) {
        return new FoodResponse(food.getId(), food.getName(), food.getExpirationDate(), food.getQuantity());
    }
}
