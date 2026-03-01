package com.foodapp.foodapp.service;

import com.foodapp.foodapp.dto.FoodRequest;
import com.foodapp.foodapp.model.FoodItem;
import com.foodapp.foodapp.repository.FoodRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {

    private final FoodRepository foodRepository;

    public FoodService(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    public FoodItem addFoodItem(FoodItem foodItem) {
        return foodRepository.save(foodItem);
    }

    public List<FoodItem> getAllFoodItems() {
        return foodRepository.findByActiveTrue();
    }

    public FoodItem updateFood(Long id, FoodRequest request) {

        FoodItem food = foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food Not Found"));

        food.setName(request.getName());
        food.setDescription(request.getDescription());
        food.setPrice(request.getPrice());
        food.setCategory(request.getCategory());
        //food.setImageurl(request.getImageurl());

        return foodRepository.save(food);
    }

    public void deleteFood(Long id) {

        FoodItem food = foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found"));

        food.setActive(false);
        foodRepository.save(food);
    }
}