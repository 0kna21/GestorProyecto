package com.Optativa.GestorProyecto.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Optativa.GestorProyecto.controller.dto.TechnologyDto;
import com.Optativa.GestorProyecto.exception.ConflictException;
import com.Optativa.GestorProyecto.exception.NotFoundException;
import com.Optativa.GestorProyecto.model.Technology;
import com.Optativa.GestorProyecto.repository.TechnologyRepository;
import com.Optativa.GestorProyecto.service.TechnologyService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TechnologyServiceImpl implements TechnologyService {
    private final TechnologyRepository technologyRepository;

    @Override
    @Transactional
    public TechnologyDto createTechnology(TechnologyDto dto) {
        Technology technology = new Technology();
        technology.setTechName(dto.getTechName());
        return toDto(technologyRepository.save(technology));
    }

    @Override
    @Transactional
    public void deleteTechnology(Integer id) {
        Technology technology = technologyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tecnología " + id + " no encontrada"));
        if (technology.getProjects() != null && !technology.getProjects().isEmpty()) {
            throw new ConflictException("No se puede borrar la tecnología porque está asignada a proyectos.");
        }
        technologyRepository.delete(technology);
    }

    private TechnologyDto toDto(Technology technology) {
        TechnologyDto dto = new TechnologyDto();
        dto.setTechId(technology.getTechId());
        dto.setTechName(technology.getTechName());
        return dto;
    }
}