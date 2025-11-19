package puj.backend.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class DoctorDTO {

    private Long id;
    private String nombre;
    private String especialidad;
    private String email;
    private String telefono;
    private LocalDate fechaContratacion;
    private Long clinicaId;
}

