package com.Employee.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import lombok.RequiredArgsConstructor;

import java.util.List;

import com.Employee.dto.StaffStatisticDTO;
import com.Employee.service.StaffService;


@RestController
@RequestMapping("/api/employee/statistics/staff")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") 
public class StaffStatisticController {

    private final StaffService staffService;

    
    @GetMapping("/{id}")
    public ResponseEntity<StaffStatisticDTO> getStaffStats(@PathVariable Long id) {
        // Gọi service xử lý logic tổng hợp dữ liệu
        StaffStatisticDTO statistic = staffService.getStaffStatistic(id);
        return ResponseEntity.ok(statistic);
    }
    
    
    @GetMapping
    public ResponseEntity<List<StaffStatisticDTO>> getAllStaffStats() {
        return ResponseEntity.ok(staffService.getAllStaffStatistics());
    }
}