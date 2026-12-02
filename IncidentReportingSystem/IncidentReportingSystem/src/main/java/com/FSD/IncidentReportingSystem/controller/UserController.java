
package com.FSD.IncidentReportingSystem.controller;

import com.FSD.IncidentReportingSystem.service.UserService;
import com.FSD.IncidentReportingSystem.dto.UserRegisterRequest;
import com.FSD.IncidentReportingSystem.dto.UserLoginRequest;
import com.FSD.IncidentReportingSystem.dto.UserResponse;
import com.FSD.IncidentReportingSystem.common.ApiResponse;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Registration API
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(
            @RequestBody UserRegisterRequest request) {

        UserResponse response = userService.registerUser(request);

        return ResponseEntity.ok(
            new ApiResponse<>(
                true,
                "User registered successfully",
                response
            )
        );
    }

    // Login API
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<UserResponse>> login(
            @RequestBody UserLoginRequest request) {

        UserResponse response = userService.loginUser(request);

        return ResponseEntity.ok(
            new ApiResponse<>(
                true,
                "Login successful",
                response
            )
        );
    }
}
