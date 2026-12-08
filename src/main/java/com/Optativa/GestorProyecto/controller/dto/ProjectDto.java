package com.Optativa.GestorProyecto.controller.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ProjectDto {
    private Integer projectId;
    private String projectName;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private String repositoryUrl;
    private String demoUrl;
    private String picture;
    private StatusDto status;
    private List<TechnologyDto> technologies;
    private List<DeveloperDto> developers;
}