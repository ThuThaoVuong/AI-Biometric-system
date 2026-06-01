package com.AI.repository;

import com.AI.entity.TrainingModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TrainingModelRepository extends JpaRepository<TrainingModel, Long> {
    
    // Tìm danh sách huấn luyện của một Admin cụ thể
    List<TrainingModel> findByAdminId(Long adminId);
    
    // Tìm các phiên huấn luyện theo trạng thái (PENDING, TRAINING, COMPLETED...)
    List<TrainingModel> findByStatus(String status);
    
    
}