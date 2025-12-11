package com.citasmedicas.citasmedicas.controller;

import com.citasmedicas.citasmedicas.dto.DoctorCreateDTO;
import com.citasmedicas.citasmedicas.dto.DoctorShowDTO;
import com.citasmedicas.citasmedicas.entity.Doctor;
import com.citasmedicas.citasmedicas.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/doctores")
public class DoctorController {

    @Autowired
    private DoctorService service;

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
                .body("Doctor no encontrado");
    }

    @PostMapping("/registerDTO")
    public ResponseEntity<?> registerDTO(@RequestBody DoctorCreateDTO dto) {
        try {
            var saved = service.registerWithDTO(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved.toDTO());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Doctor doctor) {
        try {
            var updated = service.update(id, doctor);
            return ResponseEntity.ok(updated.toDTO());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Doctor no encontrado");
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Doctor no encontrado");
        }
    }
}
