package com.citasmedicas.citasmedicas.service;

import com.citasmedicas.citasmedicas.dto.CitaCreateDTO;
import com.citasmedicas.citasmedicas.entity.CitaMedica;

import java.util.List;
import java.util.Optional;

public interface CitaService {

    CitaMedica register(CitaMedica cita);

    CitaMedica registerWithDTO(CitaCreateDTO dto) throws Exception;

    List<CitaMedica> listAll();

    List<?> listAllDTO();

    Optional<CitaMedica> findById(Long id);

    CitaMedica update(Long id, CitaMedica cita) throws Exception;

    void delete(Long id) throws Exception;
}

