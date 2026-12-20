package com.example.armitagethird.geladeira.controller;

import com.example.armitagethird.geladeira.dto.FoodCreateRequest;
import com.example.armitagethird.geladeira.dto.FoodResponse;
import com.example.armitagethird.geladeira.dto.FoodUpdateRequest;
import com.example.armitagethird.geladeira.service.FoodService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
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

    @GetMapping("/{id}")
    public FoodResponse getById(@PathVariable Long id) {
        return foodService.findById(id);
    }

    @PostMapping
    public FoodResponse create(@Valid @RequestBody FoodCreateRequest request) {
        return foodService.save(request);
    }

    @PutMapping("/{id}")
    public FoodResponse update(@PathVariable Long id, @Valid @RequestBody FoodUpdateRequest request) {
        return foodService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        foodService.delete(id);
    }
}
