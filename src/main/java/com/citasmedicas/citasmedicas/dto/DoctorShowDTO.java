package com.citasmedicas.citasmedicas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorShowDTO {
    private Long idDoctor;
    private String nombre;
    private String tarjetaProfesional;
    private String telefono;
    private String correo;

    private Long idEspecialidad;
    private String nombreEspecialidad;
}

