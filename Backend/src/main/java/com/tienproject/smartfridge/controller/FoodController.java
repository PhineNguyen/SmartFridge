package com.tienproject.smartfridge.controller;

import com.tienproject.smartfridge.entity.Foods;
import com.tienproject.smartfridge.service.FoodService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
@CrossOrigin("*")
public class FoodController { // Nên sửa Controler -> Controller cho đúng chính tả

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @GetMapping

    public ResponseEntity<List<Foods>> getAllFood() { // Đổi từ private sang public
        List<Foods> foods = foodService.getAllFoods();
        return ResponseEntity.ok(foods);
    }

    @PostMapping
    public ResponseEntity<Foods> addFood(@RequestBody Foods food) {
        Foods savedFood = foodService.saveFood(food);
        return ResponseEntity.status(201).body(savedFood);
    }
}