package com.Biometric.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StaffStatisticDTO {
    
    // Thông tin từ Identity Service
    private Long staffId;
    private String staffCode;
    private String fullName;
    
    // Thông tin từ Biometric Service (Lấy qua Feign)
    private long totalOriginals;
    private long totalLabels;
    private long leftEyeCount;
    private long rightEyeCount;
    
}
