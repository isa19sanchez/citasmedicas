package com.citasmedicas.citasmedicas.service.implementacion;

import com.citasmedicas.citasmedicas.dto.DoctorCreateDTO;
import com.citasmedicas.citasmedicas.entity.Doctor;
import com.citasmedicas.citasmedicas.repository.DoctorRepository;
import com.citasmedicas.citasmedicas.repository.EspecialidadRepository;
import com.citasmedicas.citasmedicas.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository doctorRepo;


    @Autowired
    private EspecialidadRepository especialidadRepo;

    @Override
    public Doctor register(Doctor doctor) {
        return doctorRepo.save(doctor);
    }

    @Override
    public Doctor registerWithDTO(DoctorCreateDTO dto) throws Exception {

        var esp = especialidadRepo.findById(dto.getIdEspecialidad())
                .orElseThrow(() -> new Exception("Especialidad no encontrada"));

        Doctor d = new Doctor();
        d.setNombre(dto.getNombre());
        d.setTarjetaProfesional(dto.getTarjetaProfesional());
        d.setTelefono(dto.getTelefono());
        d.setCorreo(dto.getCorreo());

        d.setEspecialidad(esp);

        return doctorRepo.save(d);
    }

    @Override
    public List<Doctor> listAll() {
        return doctorRepo.findAll();
    }

    @Override
    public List<?> listAllDTO() {
        return doctorRepo.findAll().stream().map(Doctor::toDTO).toList();
    }

    @Override
    public Optional<Doctor> findById(Long id) {
        return doctorRepo.findById(id);
    }

    @Override
    public Doctor update(Long id, Doctor doctor) throws Exception {
        Doctor doc = doctorRepo.findById(id)
                .orElseThrow(() -> new Exception("Doctor no encontrado"));

        doc.setNombre(doctor.getNombre());
        doc.setCorreo(doctor.getCorreo());
        doc.setTelefono(doctor.getTelefono());
        doc.setTarjetaProfesional(doctor.getTarjetaProfesional());
        doc.setEspecialidad(doctor.getEspecialidad());

        return doctorRepo.save(doc);
    }

    @Override
    public void delete(Long id) throws Exception {
        Doctor doc = doctorRepo.findById(id)
                .orElseThrow(() -> new Exception("Doctor no encontrado"));
        doctorRepo.delete(doc);
    }
}
