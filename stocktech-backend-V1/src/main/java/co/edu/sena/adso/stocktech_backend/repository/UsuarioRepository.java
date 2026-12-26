package co.edu.sena.adso.stocktech_backend.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import co.edu.sena.adso.stocktech_backend.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
  Optional<Usuario>findByUsuario(String usuario);

  boolean existsByUsuario(String usuario);

  boolean existsByEmail(String emial);

}
