package entidad;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Data;

@Data
public class Horario {

	private Integer idHorario;
	private Integer idMedico;
	private LocalDate fecha;
	private LocalTime horaInicio;
	private LocalTime horaFin;
	
	@Override
	public String toString() {
		return "\nTabla Horario" +
				"\nID Horario: " + idHorario +
				"\nID Medico: " + idMedico +
				"\nFecha: " + fecha +
				"\nHora de Inicio: " + horaInicio +
				"\nHora de finalización: " + horaFin;
	}
}
