package co.edu.sena.adso.stocktech_backend.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import co.edu.sena.adso.stocktech_backend.dto.RegisterRequest;
import co.edu.sena.adso.stocktech_backend.entity.Usuario;
import co.edu.sena.adso.stocktech_backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

  private final UsuarioRepository usuarioRepository;
  private final PasswordEncoder passwordEncoder;

  // Metodo para registrar un usuario
  public Usuario register(RegisterRequest req) {
      if (usuarioRepository.existsByUsuario(req.getUsuario())) {
          throw new RuntimeException("El usuario ya existe");
      }

      if (usuarioRepository.existsByUsuario(req.getEmail())) {
          throw new RuntimeException("El email ya esta registrado");
      }

      Usuario u = Usuario.builder()
                  .usuario(req.getUsuario())
                  .contrasenia(passwordEncoder.encode(req.getContrasenia()))
                  .nombre(req.getNombre())
                  .apellido(req.getApellido())
                  .email(req.getEmail())
                  .activo(true)
                  .rol("VENDEDOR")
                  .build();

      return usuarioRepository.save(u);
  }

}
