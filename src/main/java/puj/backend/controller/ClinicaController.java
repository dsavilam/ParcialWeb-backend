package puj.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import puj.backend.dto.ClinicaDTO;
import puj.backend.dto.CreateClinicaRequest;
import puj.backend.service.ClinicaService;

import java.util.List;

@RestController
@RequestMapping("/api/clinicas")
@CrossOrigin(origins = { "http://localhost:4200" })
@RequiredArgsConstructor
public class ClinicaController {

    private final ClinicaService clinicaService;

    @GetMapping
    public ResponseEntity<List<ClinicaDTO>> listarClinicas() {
        return ResponseEntity.ok(clinicaService.listarClinicas());
    }

    @PostMapping
    public ResponseEntity<ClinicaDTO> crearClinica(@Valid @RequestBody CreateClinicaRequest request) {
        ClinicaDTO creada = clinicaService.crearClinica(request);
        return ResponseEntity.ok(creada);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClinicaDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(clinicaService.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarClinica(@PathVariable Long id) {
        clinicaService.eliminarClinica(id);
        return ResponseEntity.noContent().build();
    }
}
