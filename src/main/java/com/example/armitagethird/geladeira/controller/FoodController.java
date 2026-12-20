package com.example.armitagethird.geladeira.controller;

import com.example.armitagethird.geladeira.dto.FoodCreateRequest;
import com.example.armitagethird.geladeira.dto.FoodResponse;
import com.example.armitagethird.geladeira.service.FoodService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @GetMapping
    public List<FoodResponse> getAll() {
        return foodService.getAll();
    }

    @PostMapping
    public FoodResponse create(@Valid @RequestBody FoodCreateRequest request) {
        return foodService.save(request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        foodService.delete(id);
    }
}
