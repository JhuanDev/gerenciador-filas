package com.jhuandev.gerenciador_filas.repository;

import com.jhuandev.gerenciador_filas.model.Categoria;
import com.jhuandev.gerenciador_filas.model.Senha;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SenhaRepository extends JpaRepository<Senha, Long> {
    Optional<Senha> findTopByCategoriaOrderByNumeroDesc(Categoria categoria);
}
