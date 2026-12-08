package com.Optativa.GestorProyecto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Optativa.GestorProyecto.model.Status;

public interface StatusRepository extends JpaRepository<Status, Integer> {
}