package com.example.armitagethird.geladeira.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "food_table")
public class Food {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 120)
    private String name;
    private LocalDateTime expirationDate;
    @Column(nullable = false)
    private Integer quantity;

    protected Food() {
    }

    public Food(String name, LocalDateTime expirationDate, Integer quantity) {
        this.name = name;
        this.expirationDate = expirationDate;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getExpirationDate() {
        return expirationDate;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void update(String name, LocalDateTime expirationDate, int quantity) {
        this.name = name;
        this.expirationDate = expirationDate;
        this.quantity = quantity;
    }

    /**
     * Repor um alimento que já existe: soma a quantidade e fica com a validade que vence
     * primeiro, porque a geladeira existe para avisar antes de estragar.
     */
    public void restock(int quantity, LocalDateTime expirationDate) {
        this.quantity += quantity;
        if (expirationDate != null
                && (this.expirationDate == null || expirationDate.isBefore(this.expirationDate))) {
            this.expirationDate = expirationDate;
        }
    }
}
