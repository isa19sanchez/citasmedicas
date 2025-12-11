package com.citasmedicas.citasmedicas.service;

import com.citasmedicas.citasmedicas.dto.PacienteCreateDTO;
import com.citasmedicas.citasmedicas.entity.Paciente;

import java.util.List;
import java.util.Optional;

public interface PacienteService {

    Paciente register(Paciente paciente);

    Paciente registerWithDTO(PacienteCreateDTO dto);

    List<Paciente> listAll();

    List<?> listAllDTO();

    Optional<Paciente> findById(Long id);

    Paciente update(Long id, Paciente paciente) throws Exception;

    void delete(Long id) throws Exception;
}