package com.Optativa.GestorProyecto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Optativa.GestorProyecto.controller.dto.DeveloperDto;
import com.Optativa.GestorProyecto.service.DeveloperService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/developers")
@RequiredArgsConstructor
@Tag(name = "Programadores")
public class DeveloperController {
    private final DeveloperService developerService;

    @PostMapping
    @Operation(summary = "Crear un programador")
    public ResponseEntity<DeveloperDto> createDeveloper(@RequestBody DeveloperDto developerDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(developerService.createDeveloper(developerDto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un programador que no esté asignado")
    public ResponseEntity<Void> deleteDeveloper(@PathVariable Integer id) {
        developerService.deleteDeveloper(id);
        return ResponseEntity.noContent().build();
    }
}