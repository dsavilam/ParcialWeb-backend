package puj.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import puj.backend.dto.CreateDoctorRequest;
import puj.backend.dto.DoctorDTO;
import puj.backend.service.DoctorService;

import java.util.List;

@RestController
@RequestMapping("/api/doctores")
@CrossOrigin(origins = { "http://localhost:4200" })
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @GetMapping
    public ResponseEntity<List<DoctorDTO>> listarDoctores() {
        return ResponseEntity.ok(doctorService.listarDoctores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.obtenerPorId(id));
    }

    @GetMapping("/clinica/{clinicaId}")
    public ResponseEntity<List<DoctorDTO>> listarPorClinica(@PathVariable Long clinicaId) {
        return ResponseEntity.ok(doctorService.listarPorClinica(clinicaId));
    }

    @PostMapping
    public ResponseEntity<DoctorDTO> crearDoctor(@Valid @RequestBody CreateDoctorRequest request) {
        DoctorDTO creado = doctorService.crearDoctor(request);
        return ResponseEntity.ok(creado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDoctor(@PathVariable Long id) {
        doctorService.eliminarDoctor(id);
        return ResponseEntity.noContent().build();
    }
}
