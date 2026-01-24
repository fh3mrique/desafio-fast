package com.example.fast.api.resources;


import com.example.fast.api.dtos.ColaboradorResponse;
import com.example.fast.api.dtos.CreateColaboradorRequest;
import com.example.fast.service.ColaboradorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("api/colaboradores")
public class ColaboradorResources {

    private final ColaboradorService service;

    public ColaboradorResources(ColaboradorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ColaboradorResponse> create(@RequestBody CreateColaboradorRequest request) {
        var criado = service.criar(request.getNome());
        URI location = URI.create("/api/colaboradores/" + criado.getId());
        return ResponseEntity.created(location).body(ColaboradorResponse.from(criado));
    }
}
