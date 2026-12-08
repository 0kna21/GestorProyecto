package com.Optativa.GestorProyecto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Optativa.GestorProyecto.controller.dto.TechnologyDto;
import com.Optativa.GestorProyecto.service.TechnologyService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/technologies")
@RequiredArgsConstructor
@Tag(name = "Tecnologías")
public class TechnologyController {
    private final TechnologyService technologyService;

    @PostMapping
    @Operation(summary = "Crear una tecnología")
    public ResponseEntity<TechnologyDto> createTechnology(@RequestBody TechnologyDto technologyDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(technologyService.createTechnology(technologyDto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una tecnología que no esté asignada")
    public ResponseEntity<Void> deleteTechnology(@PathVariable Integer id) {
        technologyService.deleteTechnology(id);
        return ResponseEntity.noContent().build();
    }
}