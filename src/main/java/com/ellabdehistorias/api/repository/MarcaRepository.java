package com.ellabdehistorias.api.repository;

import com.ellabdehistorias.api.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MarcaRepository extends JpaRepository<Marca, Long> {
    // Solo con extender JpaRepository, Spring Boot ya nos regala el CRUD completo
}