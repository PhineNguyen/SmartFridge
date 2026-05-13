package com.tienproject.smartfridge.service;

import com.tienproject.smartfridge.entity.Recipes;
import java.util.List;

public interface RecipeService {
    List<Recipes> getAllRecipes(); //lấy tất cả công thức
    Recipes saveRecipe(Recipes recipe); // lưu công thức
}
