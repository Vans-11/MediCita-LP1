package dto;

import java.time.LocalDate;
import java.time.LocalTime;
import lombok.Data;

@Data
public class CitaDetalle {

    private Integer idCita;
    private Integer idPaciente;
    private Integer idHorario;
    private Integer idMedico;
    private String estado;
    private String motivo;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private String paciente;
    private String medico;

}
