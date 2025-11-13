package pe.edu.upeu.historiasclinicas.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upeu.historiasclinicas.entity.HistoriaClinica;
import pe.edu.upeu.historiasclinicas.entity.Medico;
import pe.edu.upeu.historiasclinicas.entity.Paciente;
import pe.edu.upeu.historiasclinicas.repository.HistoriaClinicaRepository;
import pe.edu.upeu.historiasclinicas.repository.MedicoRepository;
import pe.edu.upeu.historiasclinicas.repository.PacienteRepository;

import java.util.List;
import java.util.Optional;

@Service
public class HistoriaClinicaService {

    @Autowired
    private HistoriaClinicaRepository historiaRepository;

    @Autowired
    private PacienteRepository pacienteRepository; // Necesario para validar

    @Autowired
    private MedicoRepository medicoRepository; // Necesario para validar

    // Listar todas
    public List<HistoriaClinica> listarTodas() {
        return historiaRepository.findAll();
    }

    // Buscar por ID
    public Optional<HistoriaClinica> buscarPorId(Long id) {
        return historiaRepository.findById(id);
    }

    // Guardar o Actualizar (CORREGIDO PARA EVITAR ERROR TRANSIENT)
    public HistoriaClinica guardar(HistoriaClinica historia) {
        // 1. Buscamos al Paciente real en la BD usando el DNI que viene del JSON
        Paciente pacienteReal = pacienteRepository.findById(historia.getPaciente().getPacDni())
                .orElseThrow(() -> new RuntimeException("Error: El Paciente con DNI " + historia.getPaciente().getPacDni() + " no existe."));

        // 2. Asignamos el objeto Paciente REAL (persistente) a la historia
        historia.setPaciente(pacienteReal);

        // 3. Buscamos al Médico real en la BD usando el CMP que viene del JSON
        Medico medicoReal = medicoRepository.findById(historia.getMedico().getMedCmp())
                .orElseThrow(() -> new RuntimeException("Error: El Médico con CMP " + historia.getMedico().getMedCmp() + " no existe."));

        // 4. Asignamos el objeto Médico REAL (persistente) a la historia
        historia.setMedico(medicoReal);

        // 5. Ahora sí guardamos (Hibernate ya sabe que paciente y medico existen)
        return historiaRepository.save(historia);
    }

    // Eliminar
    public void eliminar(Long id) {
        historiaRepository.deleteById(id);
    }
}