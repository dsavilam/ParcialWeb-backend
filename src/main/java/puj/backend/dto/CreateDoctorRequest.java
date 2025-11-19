package puj.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateDoctorRequest {

    @NotBlank
    private String nombre;

    @NotBlank
    private String especialidad;

    @Email
    private String email;

    private String telefono;

    private LocalDate fechaContratacion; //Esto lo pongo desde el service profe, como siempre es null pone la fecha actual

    @NotNull
    private Long clinicaId;
}
