package pe.edu.upeu.historiasclinicas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.historiasclinicas.entity.Paciente;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, String> {
}
