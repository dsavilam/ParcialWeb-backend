package puj.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import puj.backend.model.Doctor;

import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    List<Doctor> findByClinica_Identificador(Long clinicaId); //Pa mostrar todos los docs de una clinica en un caso
    // hipotetico donde si usamos esto y para que no quede exactamente igual que la de clinica xd
}
