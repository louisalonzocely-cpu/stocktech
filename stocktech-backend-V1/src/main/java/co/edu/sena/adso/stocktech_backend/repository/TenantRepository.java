package co.edu.sena.adso.stocktech_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import co.edu.sena.adso.stocktech_backend.entity.Tenant;

public interface TenantRepository extends JpaRepository<Tenant, Long> {

  Optional<Tenant> findBySlug(String slug);

  boolean existsBySlug(String slug);

}
