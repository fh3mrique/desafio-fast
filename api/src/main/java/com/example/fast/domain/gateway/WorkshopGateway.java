package com.example.fast.domain.gateway;


import com.example.fast.domain.entities.Workshop;

import java.util.Optional;

public interface WorkshopGateway {
    Workshop cadastrar(Workshop workshop);

    Optional<Workshop> buscarPorId(Long id);
}

