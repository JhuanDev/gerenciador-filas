package com.jhuandev.gerenciador_filas.controller;


import com.jhuandev.gerenciador_filas.model.Senha;
import com.jhuandev.gerenciador_filas.service.SenhaService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/senhas")
public class SenhaController {

    private final SenhaService senhaService;

    public SenhaController(SenhaService senhaService) {
        this.senhaService = senhaService;
    }

    @PostMapping("/emitir/{categoriaId}")
    public Senha emitir(@PathVariable Long categoriaId) {
        return senhaService.emitir(categoriaId);
    }
}