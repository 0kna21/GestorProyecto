package com.Optativa.GestorProyecto.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Optativa.GestorProyecto.controller.dto.DeveloperDto;
import com.Optativa.GestorProyecto.exception.ConflictException;
import com.Optativa.GestorProyecto.exception.NotFoundException;
import com.Optativa.GestorProyecto.model.Developer;
import com.Optativa.GestorProyecto.repository.DeveloperRepository;
import com.Optativa.GestorProyecto.service.DeveloperService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DeveloperServiceImpl implements DeveloperService {
    private final DeveloperRepository developerRepository;

    @Override
    @Transactional
    public DeveloperDto createDeveloper(DeveloperDto dto) {
        Developer developer = new Developer();
        developer.setDevName(dto.getDevName());
        developer.setDevSurname(dto.getDevSurname());
        developer.setEmail(dto.getEmail());
        developer.setLinkedinUrl(dto.getLinkedinUrl());
        developer.setGithubUrl(dto.getGithubUrl());
        return toDto(developerRepository.save(developer));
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

    private DeveloperDto toDto(Developer developer) {
        DeveloperDto dto = new DeveloperDto();
        dto.setDevId(developer.getDevId());
        dto.setDevName(developer.getDevName());
        dto.setDevSurname(developer.getDevSurname());
        dto.setEmail(developer.getEmail());
        dto.setLinkedinUrl(developer.getLinkedinUrl());
        dto.setGithubUrl(developer.getGithubUrl());
        return dto;
    }
}