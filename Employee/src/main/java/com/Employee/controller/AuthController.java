package com.Employee.controller;

import com.Employee.entity.Admin;
import com.Employee.service.AuthService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/employee/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") 
public class AuthController {

    private final AuthService authService;

    
    @PostMapping("/login")
    public ResponseEntity<Admin> login(@RequestBody Map<String, String> loginRequest) {
        String email = loginRequest.get("email");
        String password = loginRequest.get("password");

        // Gọi service xử lý và trả về thẳng đối tượng Admin
        Admin admin = authService.login(email, password);
        return ResponseEntity.ok(admin);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Admin adminRequest) {
        try {
            // Gọi service xử lý lưu Admin mới
            // Bạn nên xử lý mã hóa password trong AuthService trước khi lưu
            Admin newAdmin = authService.register(adminRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body(newAdmin);
        } catch (RuntimeException e) {
            // Trả về thông báo lỗi nếu email đã tồn tại hoặc có lỗi khác
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}