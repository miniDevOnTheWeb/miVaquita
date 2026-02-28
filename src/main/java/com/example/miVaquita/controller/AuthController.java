package com.example.miVaquita.controller;

import com.example.miVaquita.dto.request.LoginRequest;
import com.example.miVaquita.dto.request.RegisterRequest;
import com.example.miVaquita.dto.response.ApiResponse;
import com.example.miVaquita.dto.response.AuthResponse;
import com.example.miVaquita.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

  private final AuthService authService;

  @PostMapping("/register")
  public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest request) {
    AuthResponse authResponse = authService.register(request);
    return new ResponseEntity<>(
        ApiResponse.success("Usuario registrado exitosamente", authResponse),
        HttpStatus.CREATED);
  }

  @PostMapping("/login")
  public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
    AuthResponse authResponse = authService.login(request);
    return ResponseEntity.ok(
        ApiResponse.success("Inicio de sesión exitoso", authResponse));
  }
}
