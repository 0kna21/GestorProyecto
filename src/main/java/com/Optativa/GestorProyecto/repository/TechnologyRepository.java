package com.Optativa.GestorProyecto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Optativa.GestorProyecto.model.Technology;

public interface TechnologyRepository extends JpaRepository<Technology, Integer> {
}