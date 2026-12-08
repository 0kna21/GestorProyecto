package com.Optativa.GestorProyecto.controller.dto;

import java.time.LocalDate;
import java.util.Set;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ProjectRequest {
    private String projectName;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private String repositoryUrl;
    private String demoUrl;
    private String picture;
    private Integer statusId;
    private Set<Integer> technologyIds;
    private Set<Integer> developerIds;
}