package puj.backend.service;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import puj.backend.dto.ClinicaDTO;
import puj.backend.dto.CreateClinicaRequest;
import puj.backend.model.Clinica;
import puj.backend.repository.ClinicaRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClinicaService {

    private final ClinicaRepository clinicaRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public ClinicaDTO crearClinica(CreateClinicaRequest request) {
        Clinica entity = modelMapper.map(request, Clinica.class);

        if (entity.getFechaCreacion() == null) {
            entity.setFechaCreacion(LocalDate.now());
        }

        Clinica guardada = clinicaRepository.save(entity);
        return modelMapper.map(guardada, ClinicaDTO.class);
    }

    @Transactional(readOnly = true)
    public List<ClinicaDTO> listarClinicas() {
        return clinicaRepository.findAll().stream()
                .map(c -> modelMapper.map(c, ClinicaDTO.class))
                .toList();
    }

    @Transactional(readOnly = true)
    public ClinicaDTO obtenerPorId(Long id) {
        Clinica c = clinicaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Clínica no encontrada"));
        return modelMapper.map(c, ClinicaDTO.class);
    }

    @Transactional
    public void eliminarClinica(Long id) {
        clinicaRepository.deleteById(id);
    }
}
