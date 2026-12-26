package co.edu.sena.adso.stocktech_backend.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import co.edu.sena.adso.stocktech_backend.dto.AuthResponse;
import co.edu.sena.adso.stocktech_backend.dto.LoginRequest;
import co.edu.sena.adso.stocktech_backend.dto.RegisterRequest;
import co.edu.sena.adso.stocktech_backend.entity.Usuario;
import co.edu.sena.adso.stocktech_backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

  private final UsuarioRepository usuarioRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtService jwtService;

  // Metodo para registrar un usuario
  public Usuario register(RegisterRequest req) {
      if (usuarioRepository.existsByUsuario(req.getUsuario())) {
          throw new RuntimeException("El usuario ya existe");
      }

      if (usuarioRepository.existsByEmail(req.getEmail())) {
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

  // Metodo que autentica y devuelve el token 
  public AuthResponse login(LoginRequest req) {
     Usuario usuario = usuarioRepository.findByUsuario(req.getUsuario())
                       .orElseThrow(()-> new RuntimeException("Credenciales invalidas"));
    if (!passwordEncoder.matches(req.getContrasenia(), usuario.getContrasenia())) {
        throw new RuntimeException("Credenciales invalidas");
    }
    String token = jwtService.generateToken(usuario.getUsuario());
    return new AuthResponse(token, usuario.getUsuario());
  }

}
