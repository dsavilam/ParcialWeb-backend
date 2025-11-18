package puj.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import puj.backend.model.Clinica;

public interface ClinicaRepository extends JpaRepository<Clinica, Long> {
}
