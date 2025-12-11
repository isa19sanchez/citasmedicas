package com.citasmedicas.citasmedicas.repository;

import com.citasmedicas.citasmedicas.entity.CitaMedica;
import com.citasmedicas.citasmedicas.entity.Doctor;
import com.citasmedicas.citasmedicas.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CitaRepository extends JpaRepository<CitaMedica, Long> {

    List<CitaMedica> findByPaciente(Paciente p);
    List<CitaMedica> findByDoctor(Doctor d);
}