package puj.backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "clinicas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Clinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long identificador;       // PK

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(nullable = false, length = 200)
    private String direccion;

    @Column(name = "cantidad_camas", nullable = false)
    private Integer cantidadCamas;

    @Column(length = 30)
    private String telefono;

    @Column(length = 80)
    private String ciudad;

    @Column(name = "fecha_creacion")
    private LocalDate fechaCreacion;
}
