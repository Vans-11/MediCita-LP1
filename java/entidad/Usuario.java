package entidad;

import lombok.Data;

@Data
public class Usuario {
	
	private Integer idUsuario;
	private String nombre;
	private String apellido;
	private String dni;
	private String email;
	private String telefono;
	private String username;
	private String passwordHash; 
	private String rol;
	private String estado;
	
	@Override
	public String toString() {
		return "\nTabla Usuario" +
				"\nID Usuario: " + idUsuario +
				"\nNombre: " + nombre +
				"\nApellido: " + apellido +
				"\nDNI: " + dni +
				"\nEmail: " + email +
				"\nTelefono: " + telefono +
				"\nUsername: " + username;				
	}
}
