package com.tienproject.smartfridge.repository;

import com.tienproject.smartfridge.entity.RecipeIngredients;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RecipeIngredientRepository extends JpaRepository<RecipeIngredients, Long> {
    boolean existsByRecipeRecipeIdAndFoodFoodId(Long recipeId, Long foodId);
    List<RecipeIngredients> findByFoodFoodId(Long foodId);
    List<RecipeIngredients> findByRecipeRecipeId(Long recipeId);
}