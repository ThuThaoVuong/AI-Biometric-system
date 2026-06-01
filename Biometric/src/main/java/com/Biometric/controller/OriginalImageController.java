package com.Biometric.controller;

import com.Biometric.entity.OriginalImage;
import com.Biometric.service.OriginalImageService;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("/api/biometric/original")
@RequiredArgsConstructor
@CrossOrigin("*")
public class OriginalImageController {

    private final OriginalImageService originalService;

    // Upload sử dụng RequestPart để đóng gói thông tin vào Object OriginalImage
    @PostMapping(value = "/upload", consumes = {"multipart/form-data"})
    public ResponseEntity<?> upload(
            @RequestPart("imageInfo") OriginalImage imageInfo, 
            @RequestPart("file") MultipartFile file) { 
        try {
            // imageInfo lúc này đã chứa staffId từ Frontend gửi về
            return ResponseEntity.ok(originalService.uploadOriginal(file, imageInfo));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Lỗi upload: " + e.getMessage());
        }
    }


    @GetMapping("/staff/{staffId}")
    public ResponseEntity<List<OriginalImage>> getByStaff(@PathVariable Long staffId) throws Exception {
        return ResponseEntity.ok(originalService.findByStaffId(staffId));
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(originalService.findById(id));

    }

    @GetMapping("/processed")
    public ResponseEntity<List<OriginalImage>> getByProcess () throws Exception {
        return ResponseEntity.ok(originalService.findByProcessed());
    }

    

    @GetMapping("/batch")
    public List<OriginalImage> getByIds(@RequestParam String ids) {

        List<Long> idList = Arrays.stream(ids.split(","))
                .map(Long::parseLong)
                .toList();

        //return originalImageRepository.findByIdIn(idList);
        return originalService.findByIdIn(idList);
    }
    
}
