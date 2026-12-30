package com.jhuandev.gerenciador_filas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Guiche {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    //Evitando dois guiches com mesmo nome.
    @Column(unique = true)
    @NotBlank
    private String nome;

    public Guiche() {
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
