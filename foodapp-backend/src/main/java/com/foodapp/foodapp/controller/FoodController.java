package com.foodapp.foodapp.controller;

import com.foodapp.foodapp.dto.FoodRequest;
import com.foodapp.foodapp.model.FoodItem;
import com.foodapp.foodapp.service.FoodService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @PostMapping
    public FoodItem addFood(@RequestBody FoodRequest request) {

        FoodItem food = new FoodItem();
        food.setName(request.getName());
        food.setDescription(request.getDescription());
        food.setPrice(request.getPrice());
        food.setCategory(request.getCategory());
        //food.setImageurl(request.getImageurl());
        food.setActive(true);

        return foodService.addFoodItem(food);
    }

    @GetMapping
    public List<FoodItem> getAllFood() {
        return foodService.getAllFoodItems();
    }

    @PutMapping("/{id}")
    public FoodItem updateFood(@PathVariable Long id, @RequestBody FoodRequest request) {

        return foodService.updateFood(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteFood(@PathVariable Long id) {
        foodService.deleteFood(id);
        return "Food deleted successfully";
    }
}