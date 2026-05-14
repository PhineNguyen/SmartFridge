package com.tienproject.smartfridge.service.impl;

import com.tienproject.smartfridge.entity.Categories;
import com.tienproject.smartfridge.repository.CategoriesRepository;
import com.tienproject.smartfridge.service.CategoriesService;

import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class CategoriesServiceImpl implements CategoriesService {
    private final CategoriesRepository categoriesRepository;

    public CategoriesServiceImpl(CategoriesRepository categoriesRepository) {
        this.categoriesRepository = categoriesRepository;
    }

    @Override
    public List<Categories> getAllCategories() {
        return categoriesRepository.findAll();
    }

    @Override
    public Categories saveCategories(Categories categories) {
        if (categories.getCategoryName() == null || categories.getCategoryName().isBlank()) {
            throw new IllegalArgumentException("Loại thực phẩm không được để trống");
        }
        // 2. Chuẩn hóa dữ liệu (Xóa khoảng trắng thừa)
        String cleanedName = categories.getCategoryName().trim();
        categories.setCategoryName(cleanedName);

        // 3. Kiểm tra trùng lặp (Không phân biệt hoa thường)
        if (categoriesRepository.existsByCategoryNameIgnoreCase(cleanedName)) {
            throw new IllegalArgumentException("Danh mục '" + cleanedName + "' đã tồn tại");
        }
        return categoriesRepository.save(categories);
    }
}
