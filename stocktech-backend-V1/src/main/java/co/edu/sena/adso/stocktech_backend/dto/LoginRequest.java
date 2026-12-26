package co.edu.sena.adso.stocktech_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter @Setter
public class LoginRequest {

  @NotBlank(message = "EL usuario es obligatorio")
  private String usuario;

  @NotBlank(message = "La contrasenia es obligatoria")
  private String contrasenia;

}
