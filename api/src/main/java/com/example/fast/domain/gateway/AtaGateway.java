package com.example.fast.domain.gateway;

import com.example.fast.domain.entities.Ata;

import java.util.List;

public interface AtaGateway {


    Ata cadastrar(Ata ata);

    Ata addColaborador(Long workshopId, Long ataId, Long colaboradorId);

    Ata removeColaborador(Long ataId, Long colaboradorId);

    List<Ata> findAll();
}