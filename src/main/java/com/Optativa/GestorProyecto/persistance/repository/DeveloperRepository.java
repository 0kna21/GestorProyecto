package com.Optativa.GestorProyecto.persistance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Optativa.GestorProyecto.persistance.model.Developer;

public interface DeveloperRepository extends JpaRepository<Developer, Integer> {
}