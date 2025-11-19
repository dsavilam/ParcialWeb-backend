package puj.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateClinicaRequest {

    @NotBlank
    private String nombre;

    @NotBlank
    private String direccion;

    @NotNull
    private Integer cantidadCamas;

    @NotNull
    private String telefono;

    @NotNull
    private String ciudad;

    private LocalDate fechaCreacion; //Esto lo pongo desde el service profe, como siempre es null pone la fecha actual
}
