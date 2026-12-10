package entidad;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class Cita {
	
	private Integer idCita;
	private Integer idPaciente;
	private Integer idHorario;
	private String motivo;
	private String estado;
	private LocalDateTime fechaRegistro;
	
	@Override
	public String toString() {
		return "\nTabla Cita" +
				"\nID Cita: " + idCita +
				"\nID Paciente: " + idPaciente +
				"\nID Horario: " + idHorario +
				"\nMotivo: " + motivo +
				"\nEstado: " + estado +
				"\nFecha de Registro: " + fechaRegistro;
	}
}
