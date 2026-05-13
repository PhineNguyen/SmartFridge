package com.tienproject.smartfridge.controller;

import com.tienproject.smartfridge.entity.Foods;
import com.tienproject.smartfridge.repository.FoodRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
@CrossOrigin("*")
public class FoodController { // Nên sửa Controler -> Controller cho đúng chính tả

    private final FoodRepository foodRepository;

    public FoodController(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    @GetMapping
    public List<Foods> getAllFood() { // Đổi từ private sang public
        return foodRepository.findAll();
    }

    @PostMapping
    public Foods addFood(@RequestBody Foods food) { // Đổi từ private sang public
        return foodRepository.save(food);
    }
}