package com.example.miVaquita.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {

  @NotBlank(message = "El nombre de usuario es obligatorio")
  @Size(min = 3, max = 50, message = "El nombre de usuario debe tener entre 3 y 50 caracteres")
  private String username;

  @NotBlank(message = "La contraseña es obligatoria")
  @Size(min = 6, max = 100, message = "La contraseña debe tener entre 6 y 100 caracteres")
  private String password;

  @NotBlank(message = "El nombre completo es obligatorio")
  @Size(min = 2, max = 100, message = "El nombre completo debe tener entre 2 y 100 caracteres")
  private String fullName;

  @NotBlank(message = "El email es obligatorio")
  @Email(message = "El formato del email no es válido")
  @Size(max = 100, message = "El email no debe exceder 100 caracteres")
  private String email;
}
