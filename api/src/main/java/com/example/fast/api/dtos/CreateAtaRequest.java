package com.example.fast.api.dtos;

import java.util.List;

public class CreateAtaRequest {

    private Long idWorkshop;
    private List<Long> idsColaboradores; // opcional

    public Long getIdWorkshop() {
        return idWorkshop;
    }

    public void setIdWorkshop(Long idWorkshop) {
        this.idWorkshop = idWorkshop;
    }

    public List<Long> getIdsColaboradores() {
        return idsColaboradores;
    }

    public void setIdsColaboradores(List<Long> idsColaboradores) {
        this.idsColaboradores = idsColaboradores;
    }
}
