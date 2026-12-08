package com.Optativa.GestorProyecto.controller.converter;

import java.util.Comparator;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.Optativa.GestorProyecto.controller.dto.DeveloperDto;
import com.Optativa.GestorProyecto.controller.dto.ProjectDto;
import com.Optativa.GestorProyecto.controller.dto.StatusDto;
import com.Optativa.GestorProyecto.controller.dto.TechnologyDto;
import com.Optativa.GestorProyecto.persistance.model.Project;

@Component
public class ProjectConverter {
    public ProjectDto convertToDto(Project project) {
        ProjectDto dto = new ProjectDto();
        dto.setProjectId(project.getProjectId());
        dto.setProjectName(project.getProjectName());
        dto.setDescription(project.getDescription());
        dto.setStartDate(project.getStartDate());
        dto.setEndDate(project.getEndDate());
        dto.setRepositoryUrl(project.getRepositoryUrl());
        dto.setDemoUrl(project.getDemoUrl());
        dto.setPicture(project.getPicture());

        if (project.getStatus() != null) {
            StatusDto status = new StatusDto();
            status.setStatusId(project.getStatus().getStatusId());
            status.setStatusName(project.getStatus().getStatusName());
            dto.setStatus(status);
        }

        dto.setTechnologies(project.getTechnologies().stream()
                .map(technology -> {
                    TechnologyDto item = new TechnologyDto();
                    item.setTechId(technology.getTechId());
                    item.setTechName(technology.getTechName());
                    return item;
                })
                .sorted(Comparator.comparing(TechnologyDto::getTechId))
                .collect(Collectors.toList()));

        dto.setDevelopers(project.getDevelopers().stream()
                .map(developer -> {
                    DeveloperDto item = new DeveloperDto();
                    item.setDevId(developer.getDevId());
                    item.setDevName(developer.getDevName());
                    item.setDevSurname(developer.getDevSurname());
                    item.setEmail(developer.getEmail());
                    item.setLinkedinUrl(developer.getLinkedinUrl());
                    item.setGithubUrl(developer.getGithubUrl());
                    return item;
                })
                .sorted(Comparator.comparing(DeveloperDto::getDevId))
                .collect(Collectors.toList()));

        return dto;
    }
}