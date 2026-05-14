package com.tienproject.smartfridge.controller;

import com.tienproject.smartfridge.entity.RecipeIngredients;
import com.tienproject.smartfridge.service.RecipeIngredientService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipe-ingredients")
public class RecipeIngredientController {

    private final RecipeIngredientService recipeIngredientService;

    public RecipeIngredientController(RecipeIngredientService recipeIngredientService) {
        this.recipeIngredientService = recipeIngredientService;
    }

    // 1. Lấy tất cả nguyên liệu của tất cả các món
    @GetMapping
    public ResponseEntity<List<RecipeIngredients>> getAll() {
        return ResponseEntity.ok(recipeIngredientService.getAllRecipeIngredients());
    }

    // 2. Lấy danh sách nguyên liệu theo ID của một món ăn cụ thể
    @GetMapping("/recipe/{recipeId}")
    public ResponseEntity<List<RecipeIngredients>> getByRecipeId(@PathVariable Long recipeId) {
        return ResponseEntity.ok(recipeIngredientService.getIngredientsByRecipeId(recipeId));
    }

    // 3. Thêm mới nguyên liệu vào công thức
    @PostMapping
    public ResponseEntity<?> save(@Valid @RequestBody RecipeIngredients ingredient) {
        try {
            RecipeIngredients saved = recipeIngredientService.saveRecipeIngredient(ingredient);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // 4. Xóa một nguyên liệu khỏi công thức
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            recipeIngredientService.deleteRecipeIngredient(id);
            return ResponseEntity.noContent().build();
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // 5. Lấy danh sách công thức dựa trên thực phẩm (Dùng cho AI/Gợi ý món ăn)
    @GetMapping("/food/{foodId}")
    public ResponseEntity<List<RecipeIngredients>> getByFoodId(@PathVariable Long foodId) {
        return ResponseEntity.ok(recipeIngredientService.getRecipesByFoodId(foodId));
    }
}