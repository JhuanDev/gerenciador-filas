package com.jhuandev.gerenciador_filas.repository;

import com.jhuandev.gerenciador_filas.model.Guiche;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuicheRepository extends JpaRepository<Guiche, Long> {
}
