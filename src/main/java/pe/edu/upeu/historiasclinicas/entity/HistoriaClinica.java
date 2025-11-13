package pe.edu.upeu.historiasclinicas.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*; // IMPORTANTE: Importar validaciones
import lombok.Data;
import java.util.Date;

@Data
@Entity
@Table(name = "Historia_Clinica")
public class HistoriaClinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "HIST_Id")
    private Long histId;

    @NotNull(message = "El paciente es obligatorio") // Validación
    @ManyToOne
    @JoinColumn(name = "PAC_DNI", nullable = false, referencedColumnName = "PAC_DNI")
    private Paciente paciente;

    @NotNull(message = "El médico es obligatorio") // Validación
    @ManyToOne
    @JoinColumn(name = "MED_Cmp", nullable = false, referencedColumnName = "MED_Cmp")
    private Medico medico;

    @NotNull(message = "La fecha es obligatoria")
    //@PastOrPresent(message = "La fecha no puede ser futura") // Validación lógica
    @Column(name = "HIST_Fecha_Atencion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date histFechaAtencion;

    @NotBlank(message = "El diagnóstico no puede estar vacío") // No permite espacios en blanco ni nulos
    @Size(min = 5, max = 255, message = "El diagnóstico debe tener entre 5 y 255 caracteres")
    @Column(name = "HIST_Diagnostico")
    private String histDiagnostico;

    @Column(name = "HIST_Analisis")
    private String histAnalisis; // Este puede ser opcional

    @Column(name = "HIST_Tratamiento")
    private String histTratamiento; // Este puede ser opcional
}