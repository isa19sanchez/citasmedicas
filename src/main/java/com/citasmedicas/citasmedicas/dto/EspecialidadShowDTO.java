package com.citasmedicas.citasmedicas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EspecialidadShowDTO {
    private Long idEspecialidad;
    private String nombre;
    private String descripcion;
}

