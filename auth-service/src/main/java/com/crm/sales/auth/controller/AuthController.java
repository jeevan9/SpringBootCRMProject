package com.crm.sales.auth.controller;

import com.crm.sales.auth.dto.AuthRequest;
import com.crm.sales.auth.dto.AuthResponse;
import com.crm.sales.auth.service.AuthService;
import com.crm.sales.common.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(@RequestBody AuthRequest request) {
        AuthResponse response = authService.authenticate(request);
        return ApiResponse.success(response);
    }
}
