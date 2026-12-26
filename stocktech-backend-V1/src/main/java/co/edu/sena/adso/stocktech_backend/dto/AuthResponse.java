package co.edu.sena.adso.stocktech_backend.dto;

import lombok.*;

@Getter
@AllArgsConstructor
public class AuthResponse {

  private String token;
  private String usuario;

}
