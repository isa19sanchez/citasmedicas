package com.citasmedicas.citasmedicas.controller;

import com.citasmedicas.citasmedicas.dto.CitaCreateDTO;
import com.citasmedicas.citasmedicas.entity.CitaMedica;
import com.citasmedicas.citasmedicas.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/citas")
public class CitaController {

    @Autowired
    private CitaService service;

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
                .body("Cita no encontrada");
    }

    @PostMapping("/registerDTO")
    public ResponseEntity<?> registerDTO(@RequestBody CitaCreateDTO dto) {
        try {
            var saved = service.registerWithDTO(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved.toDTO());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody CitaMedica cita) {
        try {
            var updated = service.update(id, cita);
            return ResponseEntity.ok(updated.toDTO());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Cita no encontrada");
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Cita no encontrada");
        }
    }
}
