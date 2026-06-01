package com.Employee.service;

import com.Employee.entity.Staff;
import com.Employee.repository.StaffRepository;
import lombok.RequiredArgsConstructor;
import com.Employee.client.BiometricClient;
import com.Employee.dto.StaffStatisticDTO;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import jakarta.persistence.EntityNotFoundException;

@Service
@RequiredArgsConstructor
public class StaffService {

    private final StaffRepository staffRepository;
    private final BiometricClient biometricClient;

    public StaffStatisticDTO getStaffStatistic(Long id) {
        // 1. Lấy thông tin cơ bản của Staff từ DB nội bộ
        Staff staff = staffRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Staff not found"));

        // 2. Gọi sang Biometric Service để lấy các con số thống kê
        StaffStatisticDTO stats = biometricClient.getStatsByStaffId(id);

        // 3. Hợp nhất dữ liệu
        stats.setStaffId(staff.getId());
        stats.setStaffCode(staff.getStaffCode());
        stats.setFullName(staff.getFullName());

        return stats;
    }

    
    public List<StaffStatisticDTO> getAllStaffStatistics() {
        // 1. Lấy tất cả staff từ DB
        List<Staff> allStaff = staffRepository.findAll();
        List<Long> ids = allStaff.stream().map(Staff::getId).toList();

        // 2. Gọi Feign lấy thống kê gộp (1 lần gọi duy nhất)
        Map<Long, StaffStatisticDTO> statsMap = biometricClient.getBatchStats(ids);

        // 3. Khớp dữ liệu
        return allStaff.stream().map(staff -> {
            StaffStatisticDTO dto = statsMap.getOrDefault(staff.getId(), new StaffStatisticDTO());
            dto.setStaffId(staff.getId());
            dto.setStaffCode(staff.getStaffCode());
            dto.setFullName(staff.getFullName());
            return dto;
        }).toList();
    }

    public List<Staff> getAllStaffs() {
        return staffRepository.findAll();
    }

    public Staff getStaffById(Long id) {
        return staffRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy nhân viên ID: " + id));
    }

    public Staff createStaff(Staff staff) {
        if (staffRepository.existsByStaffCode(staff.getStaffCode())) {
            throw new RuntimeException("Mã nhân viên đã tồn tại!");
        }
        return staffRepository.save(staff);
    }

    public Staff updateStaff(Staff staffDetails) {
        Staff staff = getStaffById(staffDetails.getId());
        staff.setFullName(staffDetails.getFullName());
        staff.setEmail(staffDetails.getEmail());
        staff.setDob(staffDetails.getDob());
        staff.setStatus(staffDetails.getStatus());
        return staffRepository.save(staff);
    }

    public void deleteStaff(Long id) {
        Staff staff = getStaffById(id);
        staffRepository.delete(staff);
    }

    public Staff getStaffByCode(String staffCode) {
        return staffRepository.findByStaffCode(staffCode)
                .orElseThrow(() -> new RuntimeException("Mã nhân viên không tồn tại: " + staffCode));
    }
}