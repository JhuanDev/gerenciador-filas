package com.jhuandev.gerenciador_filas.service;

import com.jhuandev.gerenciador_filas.model.Categoria;
import com.jhuandev.gerenciador_filas.model.Senha;
import com.jhuandev.gerenciador_filas.model.StatusSenha;
import com.jhuandev.gerenciador_filas.repository.CategoriaRepository;
import com.jhuandev.gerenciador_filas.repository.SenhaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;


@Service
public class SenhaService {

    private final SenhaRepository senhaRepository;
    private final CategoriaRepository categoriaRepository;

    public SenhaService(SenhaRepository senhaRepository, CategoriaRepository categoriaRepository) {
        this.senhaRepository = senhaRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public Senha emitir(Long categoriaId){
        Categoria categoria = categoriaRepository.findById(categoriaId).orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        Optional<Senha> ultima = senhaRepository.findTopByCategoriaOrderByNumeroDesc(categoria);
        int proximo;
        if (ultima.isPresent()) {
            proximo = ultima.get().getNumero() + 1;
        } else {
            proximo = 1;
        }

        Senha senha = new Senha();
        senha.setNumero(proximo);
        senha.setCategoria(categoria);
        senha.setStatus(StatusSenha.AGUARDANDO);
        senha.setDataEmissao(LocalDateTime.now());

        return senhaRepository.save(senha);
    }
}