package com.example.miVaquita.controller;

import com.example.miVaquita.dto.response.ApiResponse;
import com.example.miVaquita.dto.response.UserResponse;
import com.example.miVaquita.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

  private final UserService userService;

  @GetMapping
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers() {
    List<UserResponse> users = userService.getAllUsers();
    return ResponseEntity.ok(
        ApiResponse.success("Lista de usuarios obtenida exitosamente", users));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable UUID id) {
    UserResponse user = userService.getUserById(id);
    return ResponseEntity.ok(
        ApiResponse.success("Usuario encontrado exitosamente", user));
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable UUID id) {
    userService.deleteUser(id);
    return ResponseEntity.ok(
        ApiResponse.success("Usuario eliminado exitosamente", null));
  }
}
