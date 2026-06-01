package com.AI.repository;

import com.AI.entity.BaseModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BaseModelRepository extends JpaRepository<BaseModel, Long> {
    // Tìm các mô hình theo loại (DETECTION hoặc RECOGNITION)
    List<BaseModel> findByType(String type);
    
    // Tìm theo tên kiến trúc
    List<BaseModel> findByModelNameContainingIgnoreCase(String modelName);
}
