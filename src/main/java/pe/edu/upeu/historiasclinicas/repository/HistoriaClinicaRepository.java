package pe.edu.upeu.historiasclinicas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.historiasclinicas.entity.HistoriaClinica;

// Repositorio para Historia Clinica
@Repository
public interface HistoriaClinicaRepository extends JpaRepository<HistoriaClinica, Long> {
}