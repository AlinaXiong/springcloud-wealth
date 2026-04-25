package com.wealth.auth.controller;

import java.security.Principal;
import java.util.Map;

import com.wealth.auth.config.SecurityConfig.AuthFacade;
import com.wealth.common.api.ApiResponse;
import com.wealth.common.api.LoginRequest;
import com.wealth.common.api.TokenResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthFacade authFacade;

    public AuthController(AuthFacade authFacade) {
        this.authFacade = authFacade;
    }

    @PostMapping("/login")
    public ApiResponse<TokenResponse> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.success("登录成功", authFacade.login(request));
    }

    @GetMapping("/me")
    public ApiResponse<Map<String, Object>> me(Principal principal) {
        return ApiResponse.success(Map.of("username", principal.getName()));
    }
}
