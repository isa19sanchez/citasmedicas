package com.citasmedicas.citasmedicas.dto;

import com.citasmedicas.citasmedicas.entity.Paciente;
import lombok.Data;

@Data
public class PacienteCreateDTO {
    private String nombre;
    private String documento;
    private String telefono;
    private String correo;
    private String direccion;

    public Paciente toEntity() {
        Paciente p = new Paciente();
        p.setNombre(nombre);
        p.setDocumento(documento);
        p.setTelefono(telefono);
        p.setCorreo(correo);
        p.setDireccion(direccion);
        return p;
    }
}

