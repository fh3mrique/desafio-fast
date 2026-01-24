package com.example.fast.api.dtos;

import java.util.List;

public class AtaResponse {

    private Long id;
    private WorkshopResponse workshop;
    private List<ColaboradorResponse> colaboradores;

    public AtaResponse(Long id, WorkshopResponse workshop, List<ColaboradorResponse> colaboradores) {
        this.id = id;
        this.workshop = workshop;
        this.colaboradores = colaboradores;
    }

    public Long getId() {
        return id;
    }

    public WorkshopResponse getWorkshop() {
        return workshop;
    }

    public List<ColaboradorResponse> getColaboradores() {
        return colaboradores;
    }
}
