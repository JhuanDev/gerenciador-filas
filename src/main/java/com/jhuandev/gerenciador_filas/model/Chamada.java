package com.jhuandev.gerenciador_filas.model;

import jakarta.persistence.*;

import javax.annotation.processing.Generated;
import java.time.LocalDateTime;

@Entity
public class Chamada {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne // muitas chamadas para uma senha
    @JoinColumn(name = "senha_id")
    private Senha senha;

    @ManyToOne
    @JoinColumn(name = "guiche_id")
    private Guiche guiche;

    private LocalDateTime dataChamada;

    public Chamada() {
    }

    public Senha getSenha() {
        return senha;
    }

    public Guiche getGuiche() {
        return guiche;
    }

    public LocalDateTime getDataChamada() {
        return dataChamada;
    }

    public Long getId() {
        return id;
    }

    public void setSenha(Senha senha) {
        this.senha = senha;
    }

    public void setGuiche(Guiche guiche) {
        this.guiche = guiche;
    }

    public void setDataChamada(LocalDateTime dataChamada) {
        this.dataChamada = dataChamada;
    }
}
