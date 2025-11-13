package pe.edu.upeu.historiasclinicas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.historiasclinicas.entity.Paciente;
import pe.edu.upeu.historiasclinicas.repository.PacienteRepository;
import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    @Autowired
    private PacienteRepository pacienteRepository;

    @GetMapping
    public List<Paciente> listar() {
        return pacienteRepository.findAll();
    }

    @PostMapping
    public Paciente registrar(@RequestBody Paciente paciente) {
        return pacienteRepository.save(paciente);
    }
}