package com.example.armitagethird.geladeira.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

/** Zero é permitido aqui: atualizar para 0 é registrar que o alimento acabou. */
public record FoodUpdateRequest(
        @NotBlank @Size(max = 120) String name,
        LocalDateTime expirationDate,
        @NotNull @PositiveOrZero Integer quantity
) {
}
