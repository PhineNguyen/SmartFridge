package com.tienproject.smartfridge.controller;
import com.tienproject.smartfridge.entity.RecipeIngredients;
import com.tienproject.smartfridge.repository.RecipeIngredientRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipeidc")
@CrossOrigin("*")
public class RecipeIngredientController {
private final RecipeIngredientRepository recipeIngredientRepository;
    public RecipeIngredientController(RecipeIngredientRepository recipeIngredientRepository){
        this.recipeIngredientRepository = recipeIngredientRepository;
    }

    @GetMapping
    public List<RecipeIngredients> getAllRecipeIngredient(){
        return recipeIngredientRepository.findAll();
    }

    @PostMapping
    public RecipeIngredients addRecipeIngredient(@RequestBody RecipeIngredients recipeIngredients){
        return recipeIngredientRepository.save(recipeIngredients);
    }
}
