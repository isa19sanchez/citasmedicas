package com.citasmedicas.citasmedicas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PacienteShowDTO {
    private Long idPaciente;
    private String nombre;
    private String documento;
    private String telefono;
    private String correo;
    private String direccion;
}

