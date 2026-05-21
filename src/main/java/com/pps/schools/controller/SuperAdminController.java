package com.pps.schools.controller;

import com.pps.schools.dto.AuthResponse;
import com.pps.schools.dto.LoginRequest;
import com.pps.schools.dto.RegisterRequest;
import com.pps.schools.entity.School;
import com.pps.schools.repository.SchoolRepository;
import com.pps.schools.repository.UserRepository;
import com.pps.schools.security.JwtUtil;
import com.pps.schools.service.SuperAdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.pps.schools.dto.AuthResponse;
import com.pps.schools.dto.LoginRequest;
import com.pps.schools.entity.User;
import com.pps.schools.repository.UserRepository;
import com.pps.schools.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.pps.schools.dto.AuthResponse;
import com.pps.schools.dto.LoginRequest;
import com.pps.schools.dto.RegisterRequest;
import com.pps.schools.entity.User;
import com.pps.schools.repository.UserRepository;
import com.pps.schools.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/superadmin")
@CrossOrigin(origins = "*")
public class SuperAdminController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public SuperAdminController(UserRepository userRepository,
                                PasswordEncoder passwordEncoder,
                                JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // Register Super Admin
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return ResponseEntity.badRequest()
                    .body(new AuthResponse(null, null, null, "Email already exists"));
        }

        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setPhone(request.getPhone());
        user.setRole("super_admin");
        user.setIsActive(true);

        userRepository.save(user);

        return ResponseEntity.ok(new AuthResponse(null, "super_admin", null, "Super Admin registered successfully!"));
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            return ResponseEntity.badRequest()
                    .body(new AuthResponse(null, null, null, "Invalid credentials"));
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole(), user.getSchoolId(), user.getUserId());

        return ResponseEntity.ok(new AuthResponse(token, user.getRole(), user.getSchoolId(), "Login successful"));
    }
}