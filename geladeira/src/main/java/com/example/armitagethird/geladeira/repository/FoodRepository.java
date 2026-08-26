package com.example.armitagethird.geladeira.repository;

import com.example.armitagethird.geladeira.model.Food;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FoodRepository extends JpaRepository<Food, Long> {

    Optional<Food> findByNameIgnoreCase(String name);



}
