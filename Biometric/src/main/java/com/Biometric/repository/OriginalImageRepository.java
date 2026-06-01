package com.Biometric.repository;

import com.Biometric.entity.OriginalImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OriginalImageRepository extends JpaRepository<OriginalImage, Long> {
    
    List<OriginalImage> findByStaffId(Long staffId);
    
    List<OriginalImage> findByIsProcessedFalse();

    List<OriginalImage> findByIsProcessedTrue();

    List<OriginalImage> findByIdIn(List<Long> ids);
    

}
