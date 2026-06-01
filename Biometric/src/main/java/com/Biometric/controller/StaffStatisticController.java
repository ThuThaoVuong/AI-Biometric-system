package com.Biometric.controller;

import com.Biometric.service.StaffStatisticService;
import lombok.RequiredArgsConstructor;
import com.Biometric.dto.StaffStatisticDTO;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/biometric/statistic/staff")
@RequiredArgsConstructor
public class StaffStatisticController {

    private final StaffStatisticService service;

    
    @PostMapping
    public ResponseEntity<Map<Long, StaffStatisticDTO>> getBatchStats(@RequestBody List<Long> staffIds) {
        if (staffIds == null || staffIds.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyMap());
        }
        Map<Long, StaffStatisticDTO> stats = service.getBatchStatistics(staffIds);
        return ResponseEntity.ok(stats);
    }

}