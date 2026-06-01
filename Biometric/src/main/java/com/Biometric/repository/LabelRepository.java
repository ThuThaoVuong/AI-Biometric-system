package com.Biometric.repository;

import com.Biometric.entity.Label;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Repository
public interface LabelRepository extends JpaRepository<Label, Long> {

    // Lấy tất cả nhãn của một ảnh gốc (phục vụ hiển thị trên trình gán nhãn)
    List<Label> findByOriginalImageId(Long originalImageId);


    // Xóa nhãn khi ảnh gốc bị xóa (quan hệ 1-N thủ công)
    void deleteByOriginalImageId(Long originalImageId);

    // Thêm dòng này để tìm tất cả nhãn của nhiều ảnh cùng lúc
    List<Label> findByOriginalImageIdIn(List<Long> originalImageIds);

}