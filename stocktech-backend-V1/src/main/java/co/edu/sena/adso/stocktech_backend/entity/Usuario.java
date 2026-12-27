package co.edu.sena.adso.stocktech_backend.entity;

import org.hibernate.annotations.TenantId;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
  name = "usuarios",
  uniqueConstraints = {
    @UniqueConstraint(columnNames =  {"tenant_id", "usuario"}),
    @UniqueConstraint(columnNames =  {"tenant_id", "email"}),
    @UniqueConstraint(columnNames =  {"tenant_id", "identificacion"})
  }
) 
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Usuario {
    
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @org.hibernate.annotations.TenantId
  @Column(name = "tenant_id", nullable = false)
  private Long tenantId;

  @Column(nullable = false, unique = true)
  private String usuario;

  @Column(name = "contrasenia", nullable = false)
  private String contrasenia;

  @Column
  private String identificacion;

  private String nombre;
  private String apellido;
  private String email;
  private String telefono;
  private String cargo;
  private String rol;
  private Boolean activo;

}
