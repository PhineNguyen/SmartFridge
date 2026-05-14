package com.tienproject.smartfridge.service.impl;

import com.tienproject.smartfridge.entity.Recipes;
import com.tienproject.smartfridge.repository.RecipeRepository;
import com.tienproject.smartfridge.service.RecipeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class RecipeServiceImpl implements RecipeService {
    private final RecipeRepository recipeRepository;

    public RecipeServiceImpl(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    @Override
    public List<Recipes> getAllRecipes() {
        return recipeRepository.findAll();
    }

    @Override
    public Recipes saveRecipe(Recipes recipe) {
        //logic check
        if (recipe.getTitle() == null || recipe.getTitle().isEmpty()) {
            throw new IllegalArgumentException("Tên món ăn không được để trống");

        }
        if (recipeRepository.existsByTitle(recipe.getTitle())) {
            throw new IllegalArgumentException("Công thức đã tồn tại");
        }
        if(recipe.getDescription() == null || recipe.getDescription().isBlank()){
            throw new IllegalArgumentException("Mô tả không được để trống");
        }
        if(recipe.getCookingTime()<=0){
            throw new IllegalArgumentException("Thời gian nấu phải lớn hơn 0");
        }
        if(recipe.getDifficulty() == null){
            throw new IllegalArgumentException("Độ khó không được để trống");
        }
        return recipeRepository.save(recipe);
    }
}
