package com.citasmedicas.citasmedicas.service.implementacion;

import com.citasmedicas.citasmedicas.entity.Especialidad;
import com.citasmedicas.citasmedicas.repository.EspecialidadRepository;
import com.citasmedicas.citasmedicas.service.EspecialidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class EspecialidadServiceImpl implements EspecialidadService {

    @Autowired
    private EspecialidadRepository repo;

    @Override
    public Especialidad register(Especialidad especialidad) {
        return repo.save(especialidad);
    }

    @Override
    public List<Especialidad> listAll() {
        return repo.findAll();
    }

    @Override
    public List<?> listAllDTO() {
        return repo.findAll()
                .stream()
                .map(Especialidad::toDTO) // APLICA SOLO SI TU ENTIDAD TIENE toDTO()
                .toList();
    }

    @Override
    public Optional<Especialidad> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Especialidad update(Long id, Especialidad especialidad) throws Exception {
        Especialidad existing = repo.findById(id)
                .orElseThrow(() -> new Exception("Especialidad con ID " + id + " no encontrada"));

        existing.setNombre(especialidad.getNombre());
        existing.setDescripcion(especialidad.getDescripcion());

        return repo.save(existing);
    }

    @Override
    public void delete(Long id) throws Exception {
        repo.findById(id)
                .orElseThrow(() -> new Exception("Especialidad con ID " + id + " no encontrada"));

        repo.deleteById(id);
    }
}
