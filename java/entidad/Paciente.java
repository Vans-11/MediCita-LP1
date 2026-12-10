package entidad;

import java.time.LocalDate;
import lombok.Data;

@Data
public class Paciente {

	private Integer idPaciente;
	private Integer idUsuario;
	private LocalDate fechaNacimiento;
	private String sexo;
	private String direccion;
	
	@Override
	public String toString() {
		return "\nTabla Paciente" +
				"\nID Paciente: " + idPaciente +
				"\nID Usuario: " + idUsuario +
				"\nFecha de Nacimiento: " + fechaNacimiento +
				"\nSexo: " + sexo +
				"\nDireccion: " + direccion;
	}
}
