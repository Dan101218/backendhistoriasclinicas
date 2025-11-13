package pe.edu.upeu.historiasclinicas.entity;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "Paciente")
public class Paciente {

    @Id
    @Column(name = "PAC_DNI", length = 8)
    private String pacDni; // El DNI suele ser string de 8 dígitos

    @Column(name = "PAC_Nombre", nullable = false)
    private String pacNombre;

    @Column(name = "PAC_Apellido_Paterno", nullable = false)
    private String pacApellidoPaterno;

    @Column(name = "PAC_Apellido_Materno", nullable = false)
    private String pacApellidoMaterno;

    @Column(name = "PAC_Direccion")
    private String pacDireccion;

    @Column(name = "PAC_Telefono")
    private String pacTelefono;
}