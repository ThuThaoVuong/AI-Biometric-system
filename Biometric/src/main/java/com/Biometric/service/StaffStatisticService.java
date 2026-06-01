package com.Biometric.service;

import com.Biometric.dto.StaffStatisticDTO;
import com.Biometric.repository.*;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StaffStatisticService {

    private final StaffStatisticRepository imageRepository;

    public Map<Long, StaffStatisticDTO> getBatchStatistics(List<Long> staffIds) {

        Map<Long, StaffStatisticDTO> resultMap = new HashMap<>();

        List<Object[]> rows = imageRepository.getStatisticsByStaffIds(staffIds);

        for (Object[] row : rows) {

            Long staffId = ((Number) row[0]).longValue();

            // StaffStatisticDTO dto = resultMap.computeIfAbsent(
            // staffId,
            // k -> new StaffStatisticDTO(k, null, null, 0, 0, 0, 0));

            StaffStatisticDTO dto;

            if (resultMap.containsKey(staffId)) {
                dto = resultMap.get(staffId);
            } else {
                dto = new StaffStatisticDTO(staffId, null, null, 0, 0, 0, 0);
                resultMap.put(staffId, dto);
            }

            dto.setTotalOriginals(row[1] != null ? ((Number) row[1]).longValue() : 0);
            dto.setTotalLabels(row[2] != null ? ((Number) row[2]).longValue() : 0);
            dto.setLeftEyeCount(row[3] != null ? ((Number) row[3]).longValue() : 0);
            dto.setRightEyeCount(row[4] != null ? ((Number) row[4]).longValue() : 0);
        }

        return resultMap;
    }

}