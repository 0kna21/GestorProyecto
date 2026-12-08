package com.Optativa.GestorProyecto.controller.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class DeveloperDto {
    private Integer devId;
    private String devName;
    private String devSurname;
    private String email;
    private String linkedinUrl;
    private String githubUrl;
}