package com.citasmedicas.citasmedicas.service;

import com.citasmedicas.citasmedicas.dto.DoctorCreateDTO;
import com.citasmedicas.citasmedicas.entity.Doctor;

import java.util.List;
import java.util.Optional;

public interface DoctorService {

    Doctor register(Doctor doctor);

    Doctor registerWithDTO(DoctorCreateDTO dto) throws Exception;

    List<Doctor> listAll();

    List<?> listAllDTO();

    Optional<Doctor> findById(Long id);

    Doctor update(Long id, Doctor doctor) throws Exception;

    void delete(Long id) throws Exception;
}
