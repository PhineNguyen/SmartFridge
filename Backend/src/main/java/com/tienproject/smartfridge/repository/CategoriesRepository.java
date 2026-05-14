package com.tienproject.smartfridge.repository;

import com.tienproject.smartfridge.entity.Categories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface CategoriesRepository extends JpaRepository<Categories, Long> {
    boolean existsByCategoryNameIgnoreCase(String categoryName);
}
