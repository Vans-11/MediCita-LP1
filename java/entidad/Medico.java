package entidad;

import lombok.Data;

@Data
public class Medico {
	
	private Integer idMedico;
	private Integer idUsuario;
	private String cmp;
	private Integer idEspecialidad;
	
	@Override
	public String toString() {
		return "\nTabla Medico" +
				"\nID Medico: " + idMedico +
				"\nID Usuario: " + idUsuario +
				"\nNumero de Colegiatura: " + cmp +
				"\nID Especialidad: " + idEspecialidad;				
	}
}
