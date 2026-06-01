package com.Employee.service;

import com.Employee.entity.Admin;
import com.Employee.repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AdminRepository adminRepository;

    public Admin login(String email, String password) {

        Admin admin = adminRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email không tồn tại!"));

        if (!admin.getPassword().equals(password)) {
            throw new RuntimeException("Mật khẩu không chính xác!");
        }

        return admin;
    }

    public Admin register(Admin admin) {
        if (adminRepository.findByEmail(admin.getEmail()).isPresent()) {
            throw new RuntimeException("Email này đã được sử dụng!");
        }
        // Mã hóa mật khẩu nếu bạn có dùng Spring Security
        // admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        return adminRepository.save(admin);
    }
}