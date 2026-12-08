package com.Optativa.GestorProyecto.service.impl;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Optativa.GestorProyecto.controller.converter.ProjectConverter;
import com.Optativa.GestorProyecto.controller.dto.ProjectDto;
import com.Optativa.GestorProyecto.controller.dto.ProjectRequest;
import com.Optativa.GestorProyecto.exception.NotFoundException;
import com.Optativa.GestorProyecto.persistance.model.Developer;
import com.Optativa.GestorProyecto.persistance.model.Project;
import com.Optativa.GestorProyecto.persistance.model.Status;
import com.Optativa.GestorProyecto.persistance.model.Technology;
import com.Optativa.GestorProyecto.persistance.repository.DeveloperRepository;
import com.Optativa.GestorProyecto.persistance.repository.ProjectRepository;
import com.Optativa.GestorProyecto.persistance.repository.StatusRepository;
import com.Optativa.GestorProyecto.persistance.repository.TechnologyRepository;
import com.Optativa.GestorProyecto.service.ProjectService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;
    private final StatusRepository statusRepository;
    private final TechnologyRepository technologyRepository;
    private final DeveloperRepository developerRepository;
    private final ProjectConverter projectConverter;

    @Override
    @Transactional(readOnly = true)
    public List<ProjectDto> getAllProjects() {
        return projectRepository.findAll().stream().map(projectConverter::convertToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectDto> getProjectsByWord(String word) {
        return projectRepository.findByProjectNameContainingIgnoreCase(word).stream()
                .map(projectConverter::convertToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ProjectDto createProject(ProjectRequest request) {
        Project project = new Project();
        copyRequest(request, project);
        return projectConverter.convertToDto(projectRepository.save(project));
    }

    @Override
    @Transactional
    public ProjectDto updateProject(Integer id, ProjectRequest request) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Proyecto " + id + " no encontrado"));
        copyRequest(request, project);
        return projectConverter.convertToDto(projectRepository.save(project));
    }

    @Override
    @Transactional
    public void deleteProject(Integer id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Proyecto " + id + " no encontrado"));
        projectRepository.delete(project);
    }

    private void copyRequest(ProjectRequest request, Project project) {
        project.setProjectName(request.getProjectName());
        project.setDescription(request.getDescription());
        project.setStartDate(request.getStartDate());
        project.setEndDate(request.getEndDate());
        project.setRepositoryUrl(request.getRepositoryUrl());
        project.setDemoUrl(request.getDemoUrl());
        project.setPicture(request.getPicture());

        Status status = request.getStatusId() == null ? null : statusRepository.findById(request.getStatusId())
                .orElseThrow(() -> new NotFoundException("Estado " + request.getStatusId() + " no encontrado"));
        project.setStatus(status);

        Set<Technology> technologies = request.getTechnologyIds() == null ? Set.of()
                : request.getTechnologyIds().stream()
                        .map(id -> technologyRepository.findById(id)
                                .orElseThrow(() -> new NotFoundException("Tecnología " + id + " no encontrada")))
                        .collect(Collectors.toSet());
        project.setTechnologies(technologies);

        Set<Developer> developers = request.getDeveloperIds() == null ? Set.of()
                : request.getDeveloperIds().stream()
                        .map(id -> developerRepository.findById(id)
                                .orElseThrow(() -> new NotFoundException("Programador " + id + " no encontrado")))
                        .collect(Collectors.toSet());
        project.setDevelopers(developers);
    }
}