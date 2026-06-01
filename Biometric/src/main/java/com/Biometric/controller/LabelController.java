package com.Biometric.controller;


import com.Biometric.dto.LabelDTO;
import com.Biometric.entity.Label;
import com.Biometric.service.LabelService;
import com.Biometric.repository.LabelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/biometric/label")
@RequiredArgsConstructor
@CrossOrigin("*")
public class LabelController {

    private final LabelService labelService;
    private final LabelRepository labelRepository;


    @PostMapping("/save")
    public ResponseEntity<?> saveAll(@RequestBody List<Label> labels) {
        try {
            return ResponseEntity.ok(labelService.saveAllLabels(labels));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @GetMapping("/original/{originalImageId}")
    public ResponseEntity<List<Label>> getByOriginalImage(@PathVariable Long originalImageId) {
        //return ResponseEntity.ok(labelRepository.findByOriginalImageId(originalImageId));
        return ResponseEntity.ok(labelService.findByOriginalImageId(originalImageId));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteLabel(@PathVariable Long id) {
        try {
            labelRepository.deleteById(id);
            return ResponseEntity.ok("Đã xóa nhãn thành công");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Lỗi xóa: " + e.getMessage());
        }
    }


    @GetMapping("/batch-labels")
    public List<LabelDTO> getLabelsByImageIds(@RequestParam String imageIds) {

        List<Long> ids = Arrays.stream(imageIds.split(","))
                .map(Long::parseLong)
                .toList();

         return labelService.findByImageIds(ids);
    }
}
