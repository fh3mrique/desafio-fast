package com.example.fast.domain.entities;

import java.util.ArrayList;
import java.util.List;

public class Ata {

    private Long id;
    private Workshop workshop;
    private List<Colaborador> colaboradores = new ArrayList<>();

    public Ata() {}

    public Ata(Long id, Workshop workshop, List<Colaborador> colaboradores) {
        this.id = id;
        this.workshop = workshop;
        if (colaboradores != null) this.colaboradores = colaboradores;
    }

    public Long getId() {
        return id;
    }

    public Workshop getWorkshop() {
        return workshop;
    }

    public List<Colaborador> getColaboradores() {
        return colaboradores;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setWorkshop(Workshop workshop) {
        this.workshop = workshop;
    }

    public void setColaboradores(List<Colaborador> colaboradores) {
        this.colaboradores = colaboradores;
    }
}
