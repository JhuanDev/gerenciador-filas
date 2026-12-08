package com.jhuandev.gerenciador_filas.controller;


import com.jhuandev.gerenciador_filas.model.Categoria;
import com.jhuandev.gerenciador_filas.repository.CategoriaRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {
    private final CategoriaRepository repository;

    public CategoriaController(CategoriaRepository repository){
        this.repository = repository;
    }

    @GetMapping
    public List<Categoria> listar() {
        return repository.findAll();
    }
    @PostMapping
    public Categoria criar( @Valid @RequestBody Categoria categoria){
        return repository.save(categoria);
    }
}
