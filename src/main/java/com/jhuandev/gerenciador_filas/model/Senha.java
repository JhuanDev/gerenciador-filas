package com.jhuandev.gerenciador_filas.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Senha {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer numero;

    @ManyToOne
    @JoinColumn

    private Categoria categoria;

    @Enumerated(EnumType.STRING)
    private StatusSenha status;

    private LocalDateTime dataEmissao;

    public Senha() {
    }

    public Long getId() {
        return id;
    }

    public Integer getNumero() {
        return numero;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public StatusSenha getStatus() {
        return status;
    }

    public LocalDateTime getDataEmissao() {return dataEmissao;}

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public void setDataEmissao(LocalDateTime dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public void setStatus(StatusSenha status) {
        this.status = status;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
