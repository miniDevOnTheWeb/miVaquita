package com.example.miVaquita.mapper;

import com.example.miVaquita.dto.request.RegisterRequest;
import com.example.miVaquita.dto.response.UserResponse;
import com.example.miVaquita.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

  public UserEntity toEntity(RegisterRequest request) {
    return UserEntity.builder()
        .username(request.getUsername())
        .fullName(request.getFullName())
        .email(request.getEmail())
        .build();
  }

  public UserResponse toResponse(UserEntity entity) {
    return UserResponse.builder()
        .id(entity.getId())
        .username(entity.getUsername())
        .fullName(entity.getFullName())
        .email(entity.getEmail())
        .role(entity.getRole())
        .createdAt(entity.getCreatedAt())
        .build();
  }
}
