package com.citasmedicas.citasmedicas.repository;

import com.citasmedicas.citasmedicas.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepositry extends JpaRepository<Paciente, Long> { }
