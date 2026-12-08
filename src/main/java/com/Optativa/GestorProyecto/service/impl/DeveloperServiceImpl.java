package com.Optativa.GestorProyecto.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Optativa.GestorProyecto.controller.converter.DeveloperConverter;
import com.Optativa.GestorProyecto.controller.dto.DeveloperDto;
import com.Optativa.GestorProyecto.exception.ConflictException;
import com.Optativa.GestorProyecto.exception.NotFoundException;
import com.Optativa.GestorProyecto.persistance.model.Developer;
import com.Optativa.GestorProyecto.persistance.repository.DeveloperRepository;
import com.Optativa.GestorProyecto.service.DeveloperService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DeveloperServiceImpl implements DeveloperService {
    private final DeveloperRepository developerRepository;
    private final DeveloperConverter developerConverter;

    @Override
    @Transactional
    public DeveloperDto createDeveloper(DeveloperDto dto) {
        Developer developer = developerConverter.convertToEntity(dto);
        return developerConverter.convertToDto(developerRepository.save(developer));
    }

    @Override
    @Transactional
    public void deleteDeveloper(Integer id) {
        Developer developer = developerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Programador " + id + " no encontrado"));
        if (developer.getProjects() != null && !developer.getProjects().isEmpty()) {
            throw new ConflictException("No se puede borrar el programador porque está asignado a proyectos.");
        }
        developerRepository.delete(developer);
    }

}
