package com.Optativa.GestorProyecto.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Optativa.GestorProyecto.controller.dto.ProjectDto;
import com.Optativa.GestorProyecto.controller.dto.ProjectRequest;
import com.Optativa.GestorProyecto.service.ProjectService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/projects")
@RequiredArgsConstructor
@Tag(name = "Proyectos")
public class ProjectController {
    private final ProjectService projectService;

    @GetMapping
    @Operation(summary = "Obtener todos los proyectos con su estado, tecnologías y programadores")
    public ResponseEntity<List<ProjectDto>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    @GetMapping("/{word}")
    @Operation(summary = "Buscar proyectos cuyo nombre contiene la palabra indicada")
    public ResponseEntity<List<ProjectDto>> getProjectsByWord(@PathVariable String word) {
        return ResponseEntity.ok(projectService.getProjectsByWord(word));
    }

    @PostMapping
    @Operation(summary = "Crear un proyecto")
    public ResponseEntity<ProjectDto> createProject(@RequestBody ProjectRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Editar un proyecto y sus relaciones")
    public ResponseEntity<ProjectDto> updateProject(@PathVariable Integer id, @RequestBody ProjectRequest request) {
        return ResponseEntity.ok(projectService.updateProject(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un proyecto y sus vínculos")
    public ResponseEntity<Void> deleteProject(@PathVariable Integer id) {
        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }
}