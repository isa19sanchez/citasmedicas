package com.citasmedicas.citasmedicas.entity;


import com.citasmedicas.citasmedicas.dto.DoctorShowDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDoctor;

    private String nombre;
    private String tarjetaProfesional;
    private String telefono;
    private String correo;

    @ManyToOne
    @JoinColumn(name = "id_especialidad")
    private Especialidad especialidad;

    public DoctorShowDTO toDTO() {
        DoctorShowDTO dto = new DoctorShowDTO();
        dto.setIdDoctor(idDoctor);
        dto.setNombre(nombre);
        dto.setTarjetaProfesional(tarjetaProfesional);
        dto.setTelefono(telefono);
        dto.setCorreo(correo);

        if (especialidad != null) {
            dto.setIdEspecialidad(especialidad.getIdEspecialidad());
            dto.setNombreEspecialidad(especialidad.getNombre());
        }

        return dto;
    }
}
