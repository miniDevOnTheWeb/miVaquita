package com.example.miVaquita.dto.response;

import com.example.miVaquita.entity.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {

  private String token;
  private String username;
  private Role role;
}
