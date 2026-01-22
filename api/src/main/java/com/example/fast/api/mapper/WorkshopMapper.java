package com.example.fast.api.mapper;

import com.example.fast.api.dtos.CreateWorkshopRequest;
import com.example.fast.api.dtos.WorkshopResponse;
import com.example.fast.domain.entities.Workshop;

public class WorkshopMapper {


    public static Workshop toEntity(CreateWorkshopRequest req) {
        Workshop w = new Workshop();
        w.setName(req.getName());
        w.setScheduledAt(req.getDataRealizacao());
        w.setDescription(req.getDescription());
        return w;
    }

    public static WorkshopResponse toResponse(Workshop w) {
        return new WorkshopResponse(
                w.getId(),
                w.getName(),
                w.getScheduledAt(),
                w.getDescription()
        );
    }
}
