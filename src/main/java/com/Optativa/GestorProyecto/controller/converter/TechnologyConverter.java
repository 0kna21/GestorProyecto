package com.Optativa.GestorProyecto.controller.converter;

import org.springframework.stereotype.Component;

import com.Optativa.GestorProyecto.controller.dto.TechnologyDto;
import com.Optativa.GestorProyecto.persistance.model.Technology;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class TechnologyConverter {
    public TechnologyDto convertToDto(Technology technology) {
        TechnologyDto dto = new TechnologyDto();
        dto.setTechId(technology.getTechId());
        dto.setTechName(technology.getTechName());
        return dto;
    }

    public Technology convertToEntity(TechnologyDto dto) {
        Technology technology = new Technology();
        technology.setTechId(dto.getTechId());
        technology.setTechName(dto.getTechName());
        return technology;
    }
}
