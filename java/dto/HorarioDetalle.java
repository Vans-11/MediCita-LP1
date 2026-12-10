package dto;

import java.time.LocalDate;
import java.time.LocalTime;
import lombok.Data;

@Data
public class HorarioDetalle {

    private Integer idHorario;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private Integer idMedico;
    private String nombre;
    private String apellido;
    
}
