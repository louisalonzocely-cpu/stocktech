package co.edu.sena.adso.stocktech_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    @NotBlank(message = "El usuario es obligatorio")
    @Size(min = 3, max = 50, message= "El usuario debe tener entre 3 y 50 caracteres")
    private String usuario;

    @NotBlank(message = "La contrasenia es obligatoria")
    @Size(min = 6, max = 100, message = "La contrasenia debe tener entre 6 y 100 caracteres")
    private String contrasenia;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    private String apellido;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no tiene un formato valido")
    private String email;
  
}
