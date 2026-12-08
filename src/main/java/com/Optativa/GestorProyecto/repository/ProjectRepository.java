package com.Optativa.GestorProyecto.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.Optativa.GestorProyecto.model.Project;

public interface ProjectRepository extends JpaRepository<Project, Integer> {
    @Override
    @EntityGraph(attributePaths = {"status", "technologies", "developers"})
    List<Project> findAll();

    @EntityGraph(attributePaths = {"status", "technologies", "developers"})
    List<Project> findByProjectNameContainingIgnoreCase(String word);
}