package com.pps.schools.controller;

import com.pps.schools.dto.AuthResponse;
import com.pps.schools.dto.RegisterRequest;
import com.pps.schools.entity.User;
import com.pps.schools.repository.UserRepository;
import com.pps.schools.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/school")
@CrossOrigin(origins = "*")
public class UserManagementController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserManagementController(UserRepository userRepository,
                                    PasswordEncoder passwordEncoder,
                                    JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register-user")
    public ResponseEntity<AuthResponse> registerUser(
            @RequestBody RegisterRequest request,
            @RequestHeader("X-School-ID") Long schoolId,
            @RequestHeader("Authorization") String token) {

        Long adminId = jwtUtil.extractUserId(token);

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return ResponseEntity.badRequest()
                    .body(new AuthResponse(null, null, null, "Email already in use"));
        }

        User newUser = new User();
        newUser.setFirstName(request.getFirstName());
        newUser.setLastName(request.getLastName());
        newUser.setEmail(request.getEmail());
        newUser.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        newUser.setPhone(request.getPhone());
        newUser.setRole(request.getRole() != null ? request.getRole().toLowerCase() : "teacher");
        newUser.setSchoolId(schoolId);
        newUser.setIsActive(true);

        userRepository.save(newUser);

        return ResponseEntity.ok(new AuthResponse(
                null,
                newUser.getRole(),
                schoolId,
                newUser.getRole().substring(0, 1).toUpperCase() + newUser.getRole().substring(1) + " registered successfully!"
        ));
    }
}



