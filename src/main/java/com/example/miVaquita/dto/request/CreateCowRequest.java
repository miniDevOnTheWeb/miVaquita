package com.example.miVaquita.dto.request;

import com.example.miVaquita.entity.CowStatus;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateCowRequest {

  @NotBlank(message = "El nombre de la vaca es obligatorio")
  @Size(min = 1, max = 100, message = "El nombre debe tener entre 1 y 100 caracteres")
  private String name;

  @Size(max = 80, message = "La raza no debe exceder 80 caracteres")
  private String breed;

  @Past(message = "La fecha de nacimiento debe ser en el pasado")
  private LocalDate birthDate;

  @Positive(message = "El peso debe ser un valor positivo")
  private Double weight;

  @Size(max = 50, message = "El color no debe exceder 50 caracteres")
  private String color;

  @NotBlank(message = "La ubicación es obligatoria")
  @Size(min = 2, max = 150, message = "La ubicación debe tener entre 2 y 150 caracteres")
  private String location;

  @NotNull(message = "El estado de la vaca es obligatorio")
  private CowStatus status;

  @Size(max = 500, message = "Las notas no deben exceder 500 caracteres")
  private String notes;
}
