package com.AI.controller;

import com.AI.entity.TrainingModel;
import com.AI.service.TrainingModelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ai/training")
@RequiredArgsConstructor
@CrossOrigin("*")
public class TrainingModelController {

    private final TrainingModelService trainingModelService;


    @PostMapping("/start")
    public ResponseEntity<?> startTraining(@RequestBody TrainingModel trainingModel) throws IOException {

        TrainingModel saved = trainingModelService.startTraining(trainingModel);

        return ResponseEntity.ok(
            Map.of(
                "trainingId", saved.getId(),
                "status", saved.getStatus()
            )
        );
    }

    
    @GetMapping("/progress/{id}")
    public ResponseEntity<?> getProgress(@PathVariable Long id) {
        return ResponseEntity.ok(trainingModelService.getTrainingProgress(id));
    }

    
    @PostMapping("/save/{id}")
    public ResponseEntity<?> saveModel(@PathVariable Long id) {
        trainingModelService.saveResult(id);
        return ResponseEntity.ok("Đã lưu kết quả huấn luyện.");
    }

    
    @DeleteMapping("/cancel/{id}")
    public ResponseEntity<?> cancelTraining(@PathVariable Long id) {
        trainingModelService.cancelTraining(id);
        return ResponseEntity.ok("Đã hủy phiên huấn luyện.");
    }


    @PostMapping("/init")
    public ResponseEntity<Map<String, Object>> initTraining(@RequestBody Map<String, Object> body) {

        
        List<Integer> imageIdsRaw = (List<Integer>) body.get("imageIds");
        Long adminId = Long.valueOf(body.get("adminId").toString());

        List<Long> imageIds = imageIdsRaw.stream()
                .map(Long::valueOf)
                .toList();

        
        TrainingModel training = trainingModelService.initTraining(imageIds, adminId);

        
        return ResponseEntity.ok(Map.of(
                "trainingId", training.getId(),
                "status", training.getStatus()
        ));
    }
}