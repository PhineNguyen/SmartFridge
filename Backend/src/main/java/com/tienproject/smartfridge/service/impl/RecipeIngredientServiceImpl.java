package com.tienproject.smartfridge.service.impl;

import com.tienproject.smartfridge.repository.FoodRepository;
import com.tienproject.smartfridge.repository.RecipeRepository;

import com.tienproject.smartfridge.entity.RecipeIngredients;
import com.tienproject.smartfridge.repository.RecipeIngredientRepository;
import com.tienproject.smartfridge.service.RecipeIngredientService;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeIngredientServiceImpl implements RecipeIngredientService {
    private final RecipeIngredientRepository recipeIngredientRepository;
    private final RecipeRepository recipeRepository;
    private final FoodRepository foodRepository;

    public RecipeIngredientServiceImpl(RecipeIngredientRepository recipeIngredientRepository,
                                       RecipeRepository recipeRepository,
                                       FoodRepository foodRepository) {
        this.recipeIngredientRepository = recipeIngredientRepository;
        this.recipeRepository = recipeRepository;
        this.foodRepository = foodRepository;
    }

    @Override
    public List<RecipeIngredients> getAllRecipeIngredients() {
        return recipeIngredientRepository.findAll();
    }
    @Override
    public List<RecipeIngredients> getIngredientsByRecipeId(Long recipeId) {
        // Gọi xuống repository để lấy dữ liệu
        return recipeIngredientRepository.findByRecipeRecipeId(recipeId);
    }
    @Override
    public RecipeIngredients saveRecipeIngredient(RecipeIngredients recipeIngredients) {
        // 1. Kiểm tra Null Ids
        if (recipeIngredients.getRecipe() == null || recipeIngredients.getRecipe().getRecipeId() == null) {
            throw new IllegalArgumentException("Id công thức không được để trống");
        }
        if (recipeIngredients.getFood() == null || recipeIngredients.getFood().getFoodId() == null) {
            throw new IllegalArgumentException("Id thực phẩm không được để trống");
        }

        // 2. Kiểm tra sự tồn tại trong Database
        if (!recipeRepository.existsById(recipeIngredients.getRecipe().getRecipeId())) {
            throw new EntityNotFoundException("Không tìm thấy công thức với ID: " + recipeIngredients.getRecipe().getRecipeId());
        }
        if (!foodRepository.existsById(recipeIngredients.getFood().getFoodId())) {
            throw new EntityNotFoundException("Không tìm thấy thực phẩm với ID: " + recipeIngredients.getFood().getFoodId());
        }

        // 3. Kiểm tra logic định lượng
        if (recipeIngredients.getQuantityRequired() == null || recipeIngredients.getQuantityRequired() <= 0) {
            throw new IllegalArgumentException("Số lượng nguyên liệu phải lớn hơn 0");
        }

        // 4. Kiểm tra trùng lặp nguyên liệu trong cùng một món
        boolean exists = recipeIngredientRepository.existsByRecipeRecipeIdAndFoodFoodId(
                recipeIngredients.getRecipe().getRecipeId(),
                recipeIngredients.getFood().getFoodId()
        );
        if (exists) {
            throw new IllegalArgumentException("Nguyên liệu này đã tồn tại trong công thức");
        }

        // ĐÃ SỬA: Lưu vào đúng Repository
        return recipeIngredientRepository.save(recipeIngredients);
    }

    @Override
    public List<RecipeIngredients> getRecipesByFoodId(Long foodId) {
        // Gọi xuống repository để lấy danh sách các công thức có chứa thực phẩm này
        return recipeIngredientRepository.findByFoodFoodId(foodId);
    }

    @Override
    public void deleteRecipeIngredient(Long id) {
        // 1. Kiểm tra xem bản ghi có tồn tại không trước khi xóa
        if (!recipeIngredientRepository.existsById(id)) {
            throw new EntityNotFoundException("Không tìm thấy bản ghi nguyên liệu với ID: " + id);
        }

        // 2. Thực hiện xóa
        recipeIngredientRepository.deleteById(id);
    }
}