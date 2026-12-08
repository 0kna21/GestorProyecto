package com.Optativa.GestorProyecto.persistance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Optativa.GestorProyecto.persistance.model.Technology;

public interface TechnologyRepository extends JpaRepository<Technology, Integer> {
}