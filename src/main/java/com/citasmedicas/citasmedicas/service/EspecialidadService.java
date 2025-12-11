package com.citasmedicas.citasmedicas.service;

import com.citasmedicas.citasmedicas.entity.Especialidad;

import java.util.List;
import java.util.Optional;

public interface EspecialidadService {

    Especialidad register(Especialidad especialidad);

    List<Especialidad> listAll();

    List<?> listAllDTO();

    Optional<Especialidad> findById(Long id);

    Especialidad update(Long id, Especialidad especialidad) throws Exception;

    void delete(Long id) throws Exception;
}
