package com.Biometric.service;

import com.Biometric.entity.OriginalImage;
import com.Biometric.repository.OriginalImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OriginalImageService {

    private final OriginalImageRepository originalRepository;
    private final String STORAGE_PATH = "D:/data/";

    public OriginalImage uploadOriginal(MultipartFile file, OriginalImage imageInfo) throws Exception {

        // 1. Tạo folder
        String relPath = ""+imageInfo.getStaffId();
        Path root = Paths.get(STORAGE_PATH + relPath);
        if (!Files.exists(root)) Files.createDirectories(root);

        // 2. Lưu file
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Files.copy(file.getInputStream(), root.resolve(fileName));

        // 3. Set dữ liệu
        imageInfo.setImagePath(relPath + "/" + fileName);
        imageInfo.setProcessed(false);

        return originalRepository.save(imageInfo);
    }

    public OriginalImage findById(Long id) throws Exception {
        return originalRepository.findById(id)
                .orElseThrow(() -> new Exception("Không thấy ảnh gốc"));
    }

    public List<OriginalImage> findByIdIn(List<Long> ids) {
        return originalRepository.findByIdIn(ids);
    }

    public List<OriginalImage> findByStaffId(Long staffId) {
        return originalRepository.findByStaffId(staffId);
    }

    public List<OriginalImage> findByProcessed() {
        return originalRepository.findByIsProcessedTrue();
    }
}