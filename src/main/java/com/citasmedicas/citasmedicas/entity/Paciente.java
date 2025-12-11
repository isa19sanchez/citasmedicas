package com.citasmedicas.citasmedicas.entity;

import com.citasmedicas.citasmedicas.dto.PacienteShowDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPaciente;

    private String nombre;
    private String documento;
    private String telefono;
    private String correo;
    private String direccion;

    public PacienteShowDTO toDTO() {
        PacienteShowDTO dto = new PacienteShowDTO();
        dto.setIdPaciente(idPaciente);
        dto.setNombre(nombre);
        dto.setDocumento(documento);
        dto.setTelefono(telefono);
        dto.setCorreo(correo);
        dto.setDireccion(direccion);
        return dto;
    }
}
