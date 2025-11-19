package puj.backend.service;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import puj.backend.dto.CreateDoctorRequest;
import puj.backend.dto.DoctorDTO;
import puj.backend.model.Clinica;
import puj.backend.model.Doctor;
import puj.backend.repository.ClinicaRepository;
import puj.backend.repository.DoctorRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final ClinicaRepository clinicaRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public DoctorDTO crearDoctor(CreateDoctorRequest request) {
        Clinica clinica = clinicaRepository.findById(request.getClinicaId())
                .orElseThrow(() -> new RuntimeException("Clínica no encontrada"));

        Doctor doctor = Doctor.builder()
                .nombre(request.getNombre())
                .especialidad(request.getEspecialidad())
                .email(request.getEmail())
                .telefono(request.getTelefono())
                .fechaContratacion(
                        request.getFechaContratacion() != null
                                ? request.getFechaContratacion()
                                : LocalDate.now()
                )
                .clinica(clinica)
                .build();

        Doctor guardado = doctorRepository.save(doctor);

        DoctorDTO dto = modelMapper.map(guardado, DoctorDTO.class);
        dto.setClinicaId(clinica.getIdentificador());
        return dto;
    }

    @Transactional(readOnly = true)
    public List<DoctorDTO> listarDoctores() {
        return doctorRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<DoctorDTO> listarPorClinica(Long clinicaId) {
        return doctorRepository.findByClinica_Identificador(clinicaId).stream()
                .map(this::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public DoctorDTO obtenerPorId(Long id) {
        Doctor d = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor no encontrado"));
        return toDTO(d);
    }

    @Transactional
    public void eliminarDoctor(Long id) {
        doctorRepository.deleteById(id);
    }

    private DoctorDTO toDTO(Doctor d) {
        DoctorDTO dto = modelMapper.map(d, DoctorDTO.class);
        dto.setClinicaId(d.getClinica().getIdentificador());
        return dto;
    }
}
