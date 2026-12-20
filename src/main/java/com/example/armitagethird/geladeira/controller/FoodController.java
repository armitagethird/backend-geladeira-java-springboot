package com.example.armitagethird.geladeira.controller;

import com.example.armitagethird.geladeira.model.Food;
import com.example.armitagethird.geladeira.service.FoodService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodController {


    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @GetMapping
    public List<Food> getAll(){
        return foodService.getAll();
    }
    @PostMapping
    public Food create(@RequestBody Food food){
        return foodService.save(food);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        foodService.delete(id);
    }
}
