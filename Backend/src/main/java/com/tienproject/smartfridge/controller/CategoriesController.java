package com.tienproject.smartfridge.controller;

import com.tienproject.smartfridge.entity.Categories;
import com.tienproject.smartfridge.service.CategoriesService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/categories")
@CrossOrigin(origins = "*")

public class CategoriesController {
    private final CategoriesService categoriesService;

    public CategoriesController (CategoriesService categoriesService){
        this.categoriesService = categoriesService;
    }

    @GetMapping
    public ResponseEntity<List<Categories>> getAllCategories(){
        List<Categories> categories = categoriesService.getAllCategories();
        return ResponseEntity.ok(categories);
    }

    @PostMapping
    public ResponseEntity<Categories> addCategory(@RequestBody Categories category){
        Categories savedCategory = categoriesService.saveCategories(category);
        return ResponseEntity.status(201).body(savedCategory);
    }
}
