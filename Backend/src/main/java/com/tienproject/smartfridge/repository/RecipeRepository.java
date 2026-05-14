package com.tienproject.smartfridge.repository;

import com.tienproject.smartfridge.entity.Recipes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface RecipeRepository extends JpaRepository<Recipes, Long> {
    boolean existsByTitle(String title);
}
