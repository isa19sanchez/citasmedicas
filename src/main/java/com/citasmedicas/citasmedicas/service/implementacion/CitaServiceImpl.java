package com.citasmedicas.citasmedicas.service.implementacion;

import com.citasmedicas.citasmedicas.dto.CitaCreateDTO;
import com.citasmedicas.citasmedicas.entity.CitaMedica;
import com.citasmedicas.citasmedicas.repository.CitaRepository;
import com.citasmedicas.citasmedicas.repository.DoctorRepository;
import com.citasmedicas.citasmedicas.repository.PacienteRepositry;
import com.citasmedicas.citasmedicas.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class CitaServiceImpl implements CitaService {

    @Autowired
    private CitaRepository repo;

    @Autowired
    private PacienteRepositry pacienteRepo;

    @Autowired
    private DoctorRepository doctorRepo;

    @Override
    public CitaMedica register(CitaMedica cita) {
        return repo.save(cita);
    }

    @Override
    public CitaMedica registerWithDTO(CitaCreateDTO dto) throws Exception {

        var paciente = pacienteRepo.findById(dto.getIdPaciente())
                .orElseThrow(() -> new Exception("Paciente no encontrado"));

        var doctor = doctorRepo.findById(dto.getIdDoctor())
                .orElseThrow(() -> new Exception("Doctor no encontrado"));

        CitaMedica c = new CitaMedica();

        c.setFecha(LocalDate.parse(dto.getFecha()));
        c.setHora(LocalTime.parse(dto.getHora()));
        c.setMotivo(dto.getMotivo());

        c.setPaciente(paciente);
        c.setDoctor(doctor);

        return repo.save(c);
    }

    @Override
    public List<CitaMedica> listAll() {
        return repo.findAll();
    }

    @Override
    public List<?> listAllDTO() {
        return repo.findAll().stream().map(CitaMedica::toDTO).toList();
    }

    @Override
    public Optional<CitaMedica> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public CitaMedica update(Long id, CitaMedica cita) throws Exception {

        var existing = repo.findById(id)
                .orElseThrow(() -> new Exception("Cita no encontrada"));

        existing.setFecha(cita.getFecha());
        existing.setHora(cita.getHora());
        existing.setMotivo(cita.getMotivo());
        existing.setPaciente(cita.getPaciente());
        existing.setDoctor(cita.getDoctor());

        return repo.save(existing);
    }

    @Override
    public void delete(Long id) throws Exception {
        var existing = repo.findById(id)
                .orElseThrow(() -> new Exception("Cita no encontrada"));

        repo.delete(existing);
    }
}
