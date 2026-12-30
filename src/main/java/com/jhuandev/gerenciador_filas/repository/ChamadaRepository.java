package com.jhuandev.gerenciador_filas.repository;

import com.jhuandev.gerenciador_filas.model.Chamada;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChamadaRepository extends JpaRepository<Chamada, Long> {
}
