package entidad;

import lombok.Data;

@Data
public class Historial {
	
	private Integer idHistorial;
	private Integer idCita;
	private String diagnostico;
	private String tratamiento;
	private String observaciones;
	
	@Override
	public String toString() {
		return "\nTabla Historial" +
				"\nID Historial: " + idHistorial +
				"\nID Cita: " + idCita +
				"\nDiagnostico: " + diagnostico +
				"\nTratamiento: " + tratamiento +
				"\nObservaciones: " + observaciones;
	}
}
