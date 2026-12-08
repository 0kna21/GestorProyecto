package com.Optativa.GestorProyecto.service;

import java.util.List;

import com.Optativa.GestorProyecto.controller.dto.ProjectDto;
import com.Optativa.GestorProyecto.controller.dto.ProjectRequest;

public interface ProjectService {
    List<ProjectDto> getAllProjects();
    List<ProjectDto> getProjectsByWord(String word);
    ProjectDto createProject(ProjectRequest request);
    ProjectDto updateProject(Integer id, ProjectRequest request);
    void deleteProject(Integer id);
}