package com.citasmedicas.citasmedicas.dto;

import lombok.Data;


@Data
public class DoctorCreateDTO {

        private String nombre;
        private String tarjetaProfesional;
        private String telefono;
        private String correo;

        private Long idEspecialidad;


}

