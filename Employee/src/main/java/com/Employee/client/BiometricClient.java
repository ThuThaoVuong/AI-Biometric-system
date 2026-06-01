package com.Employee.client;

import com.Employee.dto.StaffStatisticDTO;

import java.util.List;
import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
    name = "biometric-service", 
    url = "http://localhost:8080/api/biometric/statistic/staff" 
)
public interface BiometricClient {

    @PostMapping
    Map<Long, StaffStatisticDTO> getBatchStats(@RequestBody List<Long> staffIds);

    @GetMapping("/{staffId}")
    StaffStatisticDTO getStatsByStaffId(@PathVariable("staffId") Long staffId);
}