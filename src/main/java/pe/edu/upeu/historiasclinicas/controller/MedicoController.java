package pe.edu.upeu.historiasclinicas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.historiasclinicas.entity.Medico;
import pe.edu.upeu.historiasclinicas.repository.MedicoRepository;
import java.util.List;

@RestController
@RequestMapping("/api/medicos")
public class MedicoController {

    @Autowired
    private MedicoRepository medicoRepository;

    @GetMapping
    public List<Medico> listar() {
        return medicoRepository.findAll();
    }

    @PostMapping
    public Medico registrar(@RequestBody Medico medico) {
        return medicoRepository.save(medico);
    }
}