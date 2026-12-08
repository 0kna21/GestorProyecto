package com.Optativa.GestorProyecto.service;

import com.Optativa.GestorProyecto.controller.dto.DeveloperDto;

public interface DeveloperService {
    DeveloperDto createDeveloper(DeveloperDto developerDto);
    void deleteDeveloper(Integer id);
}