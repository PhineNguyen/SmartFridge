package com.tienproject.smartfridge.service;

import com.tienproject.smartfridge.entity.Foods;

import java.util.List;

public interface FoodService {
    List<Foods> getAllFoods();

    Foods saveFood(Foods foods);
}
