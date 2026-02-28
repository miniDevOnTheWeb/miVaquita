package com.example.miVaquita.service;

import com.example.miVaquita.dto.request.LoginRequest;
import com.example.miVaquita.dto.request.RegisterRequest;
import com.example.miVaquita.dto.response.AuthResponse;
import com.example.miVaquita.entity.Role;
import com.example.miVaquita.entity.UserEntity;
import com.example.miVaquita.exception.BadRequestException;
import com.example.miVaquita.mapper.UserMapper;
import com.example.miVaquita.repository.UserRepository;
import com.example.miVaquita.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

  private final UserRepository userRepository;
  private final UserMapper userMapper;
  private final PasswordEncoder passwordEncoder;
  private final JwtService jwtService;
  private final AuthenticationManager authenticationManager;

  @Transactional
  public AuthResponse register(RegisterRequest request) {
    if (userRepository.existsByUsername(request.getUsername())) {
      throw new BadRequestException(
          String.format("El nombre de usuario '%s' ya está en uso", request.getUsername()));
    }

    if (userRepository.existsByEmail(request.getEmail())) {
      throw new BadRequestException(
          String.format("El email '%s' ya está registrado", request.getEmail()));
    }

    UserEntity user = userMapper.toEntity(request);
    user.setPassword(passwordEncoder.encode(request.getPassword()));
    user.setRole(Role.USER);

    userRepository.save(user);

    User userDetails = new User(
        user.getUsername(),
        user.getPassword(),
        java.util.Collections.singletonList(
            new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_" + user.getRole().name())));

    String token = jwtService.generateToken(userDetails);

    return AuthResponse.builder()
        .token(token)
        .username(user.getUsername())
        .role(user.getRole())
        .build();
  }

  public AuthResponse login(LoginRequest request) {
    Authentication authentication = authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(
            request.getUsername(),
            request.getPassword()));

    User userDetails = (User) authentication.getPrincipal();

    UserEntity user = userRepository.findByUsername(request.getUsername())
        .orElseThrow(() -> new BadCredentialsException("Credenciales inválidas"));

    String token = jwtService.generateToken(userDetails);

    return AuthResponse.builder()
        .token(token)
        .username(user.getUsername())
        .role(user.getRole())
        .build();
  }
}
