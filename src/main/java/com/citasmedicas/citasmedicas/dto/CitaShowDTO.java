package com.citasmedicas.citasmedicas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CitaShowDTO {

    private Long idCita;
    private String fecha;
    private String hora;
    private String motivo;

    private Long idPaciente;
    private String nombrePaciente;

    private Long idDoctor;
    private String nombreDoctor;
}