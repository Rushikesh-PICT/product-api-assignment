package com.rushikesh.productapi.controller;

import com.rushikesh.productapi.common.ApiResponse;
import com.rushikesh.productapi.controller.dto.req.LoginRequest;
import com.rushikesh.productapi.controller.dto.res.AuthResponse;
import com.rushikesh.productapi.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(@RequestBody LoginRequest request) {
        return ApiResponse.success(service.login(request));
    }

    @PostMapping("/refresh")
    public ApiResponse<AuthResponse> refresh(@RequestParam String token) {
        return ApiResponse.success(service.refresh(token));
    }
}
