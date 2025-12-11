package com.citasmedicas.citasmedicas.controller;

import com.citasmedicas.citasmedicas.dto.DoctorCreateDTO;
import com.citasmedicas.citasmedicas.dto.DoctorShowDTO;
import com.citasmedicas.citasmedicas.entity.Doctor;
import com.citasmedicas.citasmedicas.entity.Especialidad;
import com.citasmedicas.citasmedicas.service.DoctorService;
import com.citasmedicas.citasmedicas.service.EspecialidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/especialidades")
public class EspecialidadController {

    @Autowired
    private EspecialidadService service;

    @GetMapping("/list")
    public ResponseEntity<?> list() {
        return ResponseEntity.ok(service.listAllDTO());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        var opt = service.findById(id);

        if (opt.isPresent()) {
            return ResponseEntity.ok(opt.get().toDTO());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Especialidad no encontrada");
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Especialidad especialidad) {
        var saved = service.register(especialidad);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved.toDTO());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Especialidad especialidad) {
        try {
            var updated = service.update(id, especialidad);
            return ResponseEntity.ok(updated.toDTO());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Especialidad no encontrada");
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Especialidad no encontrada");
        }
    }
}
