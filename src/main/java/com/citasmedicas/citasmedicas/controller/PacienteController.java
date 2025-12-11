package com.citasmedicas.citasmedicas.controller;

import com.citasmedicas.citasmedicas.dto.PacienteCreateDTO;
import com.citasmedicas.citasmedicas.entity.Paciente;
import com.citasmedicas.citasmedicas.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService service;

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
                .body("Paciente no encontrado");
    }

    @PostMapping("/registerDTO")
    public ResponseEntity<?> registerDTO(@RequestBody PacienteCreateDTO dto) {
        var saved = service.registerWithDTO(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved.toDTO());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Paciente paciente) {
        try {
            var updated = service.update(id, paciente);
            return ResponseEntity.ok(updated.toDTO());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Paciente no encontrado");
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Paciente no encontrado");
        }
    }
}
