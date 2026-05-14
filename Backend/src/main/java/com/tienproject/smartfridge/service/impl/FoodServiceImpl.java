package com.tienproject.smartfridge.service.impl;

import com.tienproject.smartfridge.entity.Foods;
import com.tienproject.smartfridge.repository.FoodRepository;
import com.tienproject.smartfridge.service.FoodService;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
@Service
public class FoodServiceImpl implements FoodService {
    private final FoodRepository foodRepository;

    public FoodServiceImpl(FoodRepository foodRepository){
        this.foodRepository = foodRepository;
    }

    @Override
    public List<Foods> getAllFoods(){
        return foodRepository.findAll();
    }

    @Override
    public Foods saveFood(Foods food){
        if(food.getQuantity() < 0){
            throw new IllegalArgumentException("Số lượng phải lớn hơn 0");
        }
        if(food.getName() == null || food.getName().isBlank()){
            throw new IllegalArgumentException("Tên thực phẩm không được để trống");
        }
        if(food.getExpiryDate() == null){
            food.setExpiryDate(LocalDate.now().plusDays(7));
            System.out.println("Hạn sử dụng sẽ được tự động thêm bằng cách cộng 7 ngày kể từ ngày mua nếu để trống");
        }
        if(food.getExpiryDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Thực phẩm đã hết hạn");
        }
    return foodRepository.save(food);
    }
}
