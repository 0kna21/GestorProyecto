package com.Optativa.GestorProyecto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Optativa.GestorProyecto.model.Developer;

public interface DeveloperRepository extends JpaRepository<Developer, Integer> {
}