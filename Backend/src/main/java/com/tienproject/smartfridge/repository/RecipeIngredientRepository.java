package com.tienproject.smartfridge.repository;

import com.tienproject.smartfridge.entity.RecipeIngredients;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface RecipeIngredientRepository extends JpaRepository<RecipeIngredients, Long>{
}
