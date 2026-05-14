package com.tienproject.smartfridge.service;

import com.tienproject.smartfridge.entity.RecipeIngredients;
import java.util.List;

public interface RecipeIngredientService {
    // Các hàm cũ của bạn...
    List<RecipeIngredients> getAllRecipeIngredients();
    RecipeIngredients saveRecipeIngredient(RecipeIngredients recipeIngredients);

    // THÊM DÒNG NÀY:
    List<RecipeIngredients> getIngredientsByRecipeId(Long recipeId);

    // Đừng quên thêm các hàm delete và findByFoodId nếu bạn đã viết ở Impl
    void deleteRecipeIngredient(Long id);
    List<RecipeIngredients> getRecipesByFoodId(Long foodId);
}