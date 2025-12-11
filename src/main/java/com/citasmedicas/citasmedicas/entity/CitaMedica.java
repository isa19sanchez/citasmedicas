package com.citasmedicas.citasmedicas.entity;

import com.citasmedicas.citasmedicas.dto.CitaShowDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CitaMedica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCita;

    @ManyToOne
    @JoinColumn(name = "idPaciente")
    private Paciente paciente;

    @ManyToOne
    @JoinColumn(name = "idDoctor")
    private Doctor doctor;

    private LocalDate fecha;
    private LocalTime hora;
    private String motivo;

    public CitaShowDTO toDTO() {
        CitaShowDTO dto = new CitaShowDTO();

        dto.setIdCita(idCita);
        dto.setFecha(fecha.toString());
        dto.setHora(hora.toString());
        dto.setMotivo(motivo);

        if (paciente != null) {
            dto.setIdPaciente(paciente.getIdPaciente());
            dto.setNombrePaciente(paciente.getNombre());
        }

        if (doctor != null) {
            dto.setIdDoctor(doctor.getIdDoctor());
            dto.setNombreDoctor(doctor.getNombre());
        }

        return dto;
    }


}

