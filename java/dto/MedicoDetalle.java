package dto;

import lombok.Data;

@Data
public class MedicoDetalle {

	private Integer idMedico;
	private Integer idUsuario;
	private String nombre;
	private String apellido;
	private String dni;
	private String email;
	private String telefono;
	private String cmp;
	private Integer idEspecialidad;
	private String especialidad;
	private String estado;
    
}