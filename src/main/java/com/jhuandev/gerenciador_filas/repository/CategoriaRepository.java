package com.jhuandev.gerenciador_filas.repository;

import com.jhuandev.gerenciador_filas.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {


}
