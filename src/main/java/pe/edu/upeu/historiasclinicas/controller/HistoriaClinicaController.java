package pe.edu.upeu.historiasclinicas.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.historiasclinicas.entity.HistoriaClinica;
import pe.edu.upeu.historiasclinicas.service.HistoriaClinicaService;

import java.util.List;

@RestController
@RequestMapping("/api/historias") // URL Base: http://localhost:8080/api/historias
public class HistoriaClinicaController {

    @Autowired
    private HistoriaClinicaService historiaService;

    // 1. LISTAR (GET)
    @GetMapping
    public List<HistoriaClinica> listar() {
        return historiaService.listarTodas();
    }

    // 2. BUSCAR POR ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<HistoriaClinica> buscar(@PathVariable Long id) {
        return historiaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. REGISTRAR (POST) - Validaciones activas con @Valid
    @PostMapping
    public HistoriaClinica registrar(@Valid @RequestBody HistoriaClinica historia) {
        return historiaService.guardar(historia);
    }

    // 4. ACTUALIZAR (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<HistoriaClinica> actualizar(@PathVariable Long id, @Valid @RequestBody HistoriaClinica historiaDetails) {
        return historiaService.buscarPorId(id)
                .map(historiaExistente -> {

                    // CORRECCIÓN: Actualizamos el Objeto Paciente completo, no solo el DNI
                    historiaExistente.setPaciente(historiaDetails.getPaciente());

                    // CORRECCIÓN: Actualizamos el Objeto Médico completo, no solo el CMP
                    historiaExistente.setMedico(historiaDetails.getMedico());

                    // Actualizamos el resto de campos simples
                    historiaExistente.setHistDiagnostico(historiaDetails.getHistDiagnostico());
                    historiaExistente.setHistAnalisis(historiaDetails.getHistAnalisis());
                    historiaExistente.setHistTratamiento(historiaDetails.getHistTratamiento());
                    historiaExistente.setHistFechaAtencion(historiaDetails.getHistFechaAtencion());

                    HistoriaClinica actualizada = historiaService.guardar(historiaExistente);
                    return ResponseEntity.ok(actualizada);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. ELIMINAR (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (historiaService.buscarPorId(id).isPresent()) {
            historiaService.eliminar(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}