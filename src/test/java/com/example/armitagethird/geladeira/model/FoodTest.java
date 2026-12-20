package com.example.armitagethird.geladeira.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FoodTest {

    private static final LocalDateTime DIA_10 = LocalDateTime.of(2026, 9, 10, 0, 0);
    private static final LocalDateTime DIA_02 = LocalDateTime.of(2026, 9, 2, 0, 0);

    @Test
    void restockSomaAQuantidade() {
        Food leite = new Food("Leite", DIA_10, 2);

        leite.restock(3, null);

        assertEquals(5, leite.getQuantity());
    }

    @Test
    void restockAdotaAValidadeQueVenceAntes() {
        Food leite = new Food("Leite", DIA_10, 1);

        leite.restock(1, DIA_02);

        assertEquals(DIA_02, leite.getExpirationDate());
    }

    @Test
    void restockMantemAValidadeAtualQuandoANovaVenceDepois() {
        Food leite = new Food("Leite", DIA_02, 1);

        leite.restock(1, DIA_10);

        assertEquals(DIA_02, leite.getExpirationDate());
    }

    @Test
    void restockMantemAValidadeAtualQuandoANovaENula() {
        Food leite = new Food("Leite", DIA_10, 1);

        leite.restock(1, null);

        assertEquals(DIA_10, leite.getExpirationDate());
    }

    @Test
    void restockAdotaANovaValidadeQuandoNaoHaviaValidade() {
        Food leite = new Food("Leite", null, 1);

        leite.restock(1, DIA_10);

        assertEquals(DIA_10, leite.getExpirationDate());
    }
}
