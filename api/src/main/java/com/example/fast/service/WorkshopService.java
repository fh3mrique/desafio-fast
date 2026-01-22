package com.example.fast.service;

import com.example.fast.api.dtos.CreateWorkshopRequest;
import com.example.fast.api.dtos.WorkshopResponse;
import com.example.fast.api.mapper.WorkshopMapper;
import com.example.fast.domain.entities.Workshop;
import com.example.fast.domain.repositories.WorkshopRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class WorkshopService {

    private final WorkshopRepository workshopRepository;

    public WorkshopService(WorkshopRepository workshopRepository) {
        this.workshopRepository = workshopRepository;
    }

    @Transactional()
    public WorkshopResponse create(CreateWorkshopRequest request) {

        Workshop entity = WorkshopMapper.toEntity(request);
        Workshop saved = workshopRepository.save(entity);
        return WorkshopMapper.toResponse(saved);
    }
}
