package com.winwin.auth_api.controller;


import com.winwin.auth_api.dto.LoginRequest;
import com.winwin.auth_api.dto.LoginResponse;
import com.winwin.auth_api.dto.RegisterRequest;
import com.winwin.auth_api.dto.RegisterResponse;
import com.winwin.auth_api.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterRequest registerRequest) {
        authService.registerUser(registerRequest);
        RegisterResponse response = new RegisterResponse(registerRequest.getUsername(), registerRequest.getEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        LoginResponse response = new LoginResponse(authService.loginUser(loginRequest));
        return ResponseEntity.ok(response);
    }
    @GetMapping("/me")
    public ResponseEntity<String> getCurrentUser() {
        return ResponseEntity.ok("Authenticated successfully!");
    }


}
