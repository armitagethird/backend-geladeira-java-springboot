package com.example.armitagethird.geladeira.service;

import com.example.armitagethird.geladeira.dto.FoodCreateRequest;
import com.example.armitagethird.geladeira.dto.FoodResponse;
import com.example.armitagethird.geladeira.dto.FoodUpdateRequest;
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

    public List<FoodResponse> getAll() {
        return foodRepository.findAll().stream().map(FoodResponse::from).toList();
    }

    public FoodResponse save(FoodCreateRequest request) {
        Optional<Food> achado = foodRepository.findByNameIgnoreCase(request.name());
        if (achado.isEmpty()) {
            Food novo = new Food(request.name(), request.expirationDate(), request.quantity());
            return FoodResponse.from(foodRepository.save(novo));
        }

        Food existente = achado.get();
        existente.restock(request.quantity(), request.expirationDate());
        return FoodResponse.from(foodRepository.save(existente));
    }

    public FoodResponse findById(Long id) {
        return foodRepository.findById(id)
                .map(FoodResponse::from)
                .orElseThrow(() -> new FoodNotFoundException(id));
    }

    public FoodResponse update(Long id, FoodUpdateRequest request) {
        Food food = foodRepository.findById(id).orElseThrow(() -> new FoodNotFoundException(id));

        foodRepository.findByNameIgnoreCase(request.name())
                .filter(outro -> !outro.getId().equals(id))
                .ifPresent(outro -> {
                    throw new FoodNameConflictException(request.name());
                });

        food.update(request.name(), request.expirationDate(), request.quantity());
        return FoodResponse.from(foodRepository.save(food));
    }

    public void delete(Long id) {
        if (!foodRepository.existsById(id)) {
            throw new FoodNotFoundException(id);
        }
        foodRepository.deleteById(id);
    }
}
