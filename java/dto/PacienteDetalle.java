package dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class PacienteDetalle {

    private Integer idPaciente;
    private Integer idUsuario;

    private String nombre;
    private String apellido;
    private String dni;
    private String email;
    private String telefono;

    private LocalDate fechaNacimiento;
    private String sexo;
    private String direccion;
    
}