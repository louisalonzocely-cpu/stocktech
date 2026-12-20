package co.edu.sena.adso.stocktech_backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "usuarios") 
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {
    
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true)
  private String usuario;

  @Column(name = "contrasenia", nullable = false)
  private String contrasenia;

  @Column(unique = true)
  private String identificacion;

  private String nombre;
  private String apellido;
  private String email;
  private String telefono;
  private String cargo;
  private String rol;
  private Boolean activo;

}
