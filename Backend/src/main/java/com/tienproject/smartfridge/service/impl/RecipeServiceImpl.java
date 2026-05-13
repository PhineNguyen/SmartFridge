package com.tienproject.smartfridge.service.impl;

import com.tienproject.smartfridge.entity.Recipes;
import com.tienproject.smartfridge.repository.RecipeRepository;
import com.tienproject.smartfridge.service.RecipeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class RecipeServiceImpl implements RecipeService {
    private final RecipeRepository recipeRepository;

    public RecipeServiceImpl (RecipeRepository recipeRepository){
        this.recipeRepository = recipeRepository;
    }

    @Override
    public List<Recipes> getAllRecipes(){
        return recipeRepository.findAll();
    }

    @Override
    public Recipes saveRecipe(Recipes recipe){
        //logic check
        if(recipe.getTitle() == null || recipe.getTitle().isEmpty()){
            throw new RuntimeException("Tiêu đề công thức không được để trống!");
        }else{
            return recipeRepository.save(recipe);
        }
    }
}
