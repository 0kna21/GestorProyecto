package com.Optativa.GestorProyecto.service;

import com.Optativa.GestorProyecto.controller.dto.TechnologyDto;

public interface TechnologyService {
    TechnologyDto createTechnology(TechnologyDto technologyDto);
    void deleteTechnology(Integer id);
}