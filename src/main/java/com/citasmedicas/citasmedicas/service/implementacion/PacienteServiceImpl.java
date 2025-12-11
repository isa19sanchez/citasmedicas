package com.citasmedicas.citasmedicas.service.implementacion;


import com.citasmedicas.citasmedicas.dto.PacienteCreateDTO;
import com.citasmedicas.citasmedicas.entity.Paciente;
import com.citasmedicas.citasmedicas.repository.PacienteRepositry;
import com.citasmedicas.citasmedicas.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteServiceImpl implements PacienteService {

    @Autowired
    private PacienteRepositry repo;

    @Override
    public Paciente register(Paciente paciente) {
        return repo.save(paciente);
    }

    @Override
    public Paciente registerWithDTO(PacienteCreateDTO dto) {
        return repo.save(dto.toEntity());
    }

    @Override
    public List<Paciente> listAll() {
        return repo.findAll();
    }

    @Override
    public List<?> listAllDTO() {
        return repo.findAll().stream().map(Paciente::toDTO).toList();
    }

    @Override
    public Optional<Paciente> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Paciente update(Long id, Paciente paciente) throws Exception {
        Paciente p = repo.findById(id)
                .orElseThrow(() -> new Exception("Paciente no encontrado"));

        p.setNombre(paciente.getNombre());
        p.setDocumento(paciente.getDocumento());
        p.setTelefono(paciente.getTelefono());
        p.setCorreo(paciente.getCorreo());
        p.setDireccion(paciente.getDireccion());

        return repo.save(p);
    }

    @Override
    public void delete(Long id) throws Exception {
        Paciente p = repo.findById(id)
                .orElseThrow(() -> new Exception("Paciente no encontrado"));
        repo.delete(p);
    }
}
