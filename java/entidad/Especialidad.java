package entidad;

import lombok.Data;

@Data
public class Especialidad {
	
	private Integer idEspecialidad;
	private String nombre;
	private String estado;
	
	@Override
	public String toString() {
		return "\nTabla Especialidad" +
				"\nID Especialidad: " + idEspecialidad +
				"\nNombre: " + nombre +
				"\nEstado: " + estado;				
	}
}
