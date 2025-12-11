package com.citasmedicas.citasmedicas.repository;

import com.citasmedicas.citasmedicas.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
}
