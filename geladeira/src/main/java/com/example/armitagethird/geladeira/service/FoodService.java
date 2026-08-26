package com.example.armitagethird.geladeira.service;

import com.example.armitagethird.geladeira.model.Food;
import com.example.armitagethird.geladeira.repository.FoodRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FoodService {

    private final FoodRepository foodRepository;

    public FoodService(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    public List<Food> getAll(){
        return foodRepository.findAll();
    }
    public Food save(Food food) {
        Optional<Food> achado = foodRepository.findByNameIgnoreCase(food.getName());
        if (achado.isEmpty()){
            return foodRepository.save(food);
        }

        Food existente = achado.get();
        existente.setQuantity(existente.getQuantity() + food.getQuantity());

        if (food.getExpirationDate() != null
                && (existente.getExpirationDate() == null
                || food.getExpirationDate().isBefore(existente.getExpirationDate()))) {
            existente.setExpirationDate(food.getExpirationDate());
        }
        return foodRepository.save(existente);
    }

    public void delete(Long id){
        foodRepository.deleteById(id);
    }




}
