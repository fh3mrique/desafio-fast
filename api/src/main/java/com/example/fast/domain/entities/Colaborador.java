package com.example.fast.domain.entities;


public class Colaborador {
    private Long id;
    private String nome;

    public Colaborador(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Colaborador() {

    }

    public Long getId() { return id; }
    public String getNome() { return nome; }

    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
}
