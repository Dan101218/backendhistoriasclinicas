package pe.edu.upeu.historiasclinicas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.historiasclinicas.entity.Medico;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, String> {
}