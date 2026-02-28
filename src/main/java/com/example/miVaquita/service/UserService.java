package com.example.miVaquita.service;

import com.example.miVaquita.dto.response.UserResponse;
import com.example.miVaquita.entity.UserEntity;
import com.example.miVaquita.exception.ResourceNotFoundException;
import com.example.miVaquita.mapper.UserMapper;
import com.example.miVaquita.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

  private final UserRepository userRepository;
  private final UserMapper userMapper;

  public UserResponse getUserById(UUID id) {
    UserEntity user = userRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Usuario", "id", id));
    return userMapper.toResponse(user);
  }

  public List<UserResponse> getAllUsers() {
    return userRepository.findAll()
        .stream()
        .map(userMapper::toResponse)
        .collect(Collectors.toList());
  }

  @Transactional
  public void deleteUser(UUID id) {
    UserEntity user = userRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Usuario", "id", id));
    userRepository.delete(user);
  }
}
