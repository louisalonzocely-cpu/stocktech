package co.edu.sena.adso.stocktech_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    private String usuario;
    private String contrasenia;
    private String nombre;
    private String apellido;
    private String email;
  
}
