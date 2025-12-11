package com.citasmedicas.citasmedicas.entity;

import com.citasmedicas.citasmedicas.dto.EspecialidadShowDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Especialidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEspecialidad;

    private String nombre;
    private String descripcion;

    public EspecialidadShowDTO toDTO() {
        EspecialidadShowDTO dto = new EspecialidadShowDTO();

        dto.setIdEspecialidad(this.idEspecialidad);
        dto.setNombre(this.nombre);

        return dto;
    }
}


