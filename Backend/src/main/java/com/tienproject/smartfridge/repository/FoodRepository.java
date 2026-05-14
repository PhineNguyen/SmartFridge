package com.tienproject.smartfridge.repository;

import com.tienproject.smartfridge.entity.Foods;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface FoodRepository extends JpaRepository<Foods, Long> {
    // JpaRepository đã có sẵn các hàm: save(), findAll(), findById(), deleteById()
    // Bạn có thể thêm các hàm tìm kiếm tùy chỉnh tại đây nếu cần

}
