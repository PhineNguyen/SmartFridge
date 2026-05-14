package com.tienproject.smartfridge.controller;

import com.tienproject.smartfridge.entity.Recipes;
import com.tienproject.smartfridge.service.RecipeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/recipes")
@CrossOrigin(origins = "*")//cho phép frontend gọi API mà không bị chặn

public class RecipeController {
    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService){
        this.recipeService = recipeService;
    }
    @GetMapping
    public ResponseEntity<List<Recipes>> getAllRecipes(){
        List<Recipes> recipes = recipeService.getAllRecipes();
        return ResponseEntity.ok(recipes); //trả về kèm HTTP status 200 ok
    }

    @PostMapping
    public ResponseEntity<Recipes> addRecipe(@RequestBody Recipes recipe){
        Recipes savedRecipe = recipeService.saveRecipe(recipe);
        return ResponseEntity.status(201).body(savedRecipe);
    }
}
