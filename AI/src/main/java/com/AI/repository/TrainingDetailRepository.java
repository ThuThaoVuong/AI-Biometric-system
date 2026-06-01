package com.AI.repository;

import com.AI.entity.TrainingDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TrainingDetailRepository extends JpaRepository<TrainingDetail, Long> {
    
    // Lấy tất cả danh sách nhãn (labelId) của một phiên huấn luyện cụ thể
    List<TrainingDetail> findByTrainingModelId(Long trainingModelId);
    
    
    void deleteByTrainingModelId(Long trainingModelId);
    
    
}
