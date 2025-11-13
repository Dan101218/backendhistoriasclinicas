package pe.edu.upeu.historiasclinicas.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "Medico")
public class Medico {

    @Id
    @Column(name = "MED_Cmp", length = 10)
    private String medCmp; // Código del Colegio Médico

    @Column(name = "MED_Nombre", nullable = false)
    private String medNombre;

    @Column(name = "MED_Apellidos", nullable = false)
    private String medApellidos;

    @Column(name = "ESPE_Nombre")
    private String espeNombre; // Especialidad
}