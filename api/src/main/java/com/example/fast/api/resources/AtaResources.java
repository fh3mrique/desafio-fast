package com.example.fast.api.resources;

import com.example.fast.api.dtos.AtaResponse;
import com.example.fast.api.dtos.CreateAtaRequest;
import com.example.fast.service.AtaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("api/atas")
public class AtaResources {

    private final AtaService ataService;

    public AtaResources(AtaService ataService) {
        this.ataService = ataService;
    }

    @PostMapping
    public ResponseEntity<AtaResponse> create(@RequestBody CreateAtaRequest request) {
        AtaResponse created = ataService.create(request);
        URI location = URI.create("/api/atas/" + created.getId());
        return ResponseEntity.created(location).body(created);
    }
}

