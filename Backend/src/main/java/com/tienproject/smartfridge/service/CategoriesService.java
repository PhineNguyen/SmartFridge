package com.tienproject.smartfridge.service;

import com.tienproject.smartfridge.entity.Categories;
import java.util.List;
public interface CategoriesService {
    List<Categories> getAllCategories();
    Categories saveCategories(Categories categories);
}
