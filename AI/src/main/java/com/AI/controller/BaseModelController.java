package com.AI.controller;

import com.AI.entity.BaseModel;
import com.AI.service.BaseModelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/ai/base-model")
@RequiredArgsConstructor
@CrossOrigin("*")

public class BaseModelController {

    private final BaseModelService baseModelService;

    @GetMapping("/all")
    public ResponseEntity<List<BaseModel>> getAllModels() {
        return ResponseEntity.ok(baseModelService.getAllModels());
    }

    @GetMapping("/{type}")
    public ResponseEntity<List<BaseModel>> getModelByType(@PathVariable String type) {
        return ResponseEntity.ok(baseModelService.getByType(type));
    }

}