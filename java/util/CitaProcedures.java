package util;

public class CitaProcedures {

	/*CITAS*/
	
	//INSERTAR
	public static final String CITA_INSERTAR = "{call usp_cita_insertar (?,?,?)}";
	
	//CANCELAR
	public static final String CITA_CANCELAR = "{call usp_cita_cancelar (?)}";
	
	//ACTUALIZAR
	public static final String CITA_ACTUALIZAR = "{call usp_cita_actualizar (?,?,?)}";
	
	//LISTAR
	public static final String CITA_LISTAR = "{call usp_cita_listar ()}";
	
	//BUSCAR POR ID
	public static final String CITA_BUSCAR_ID= "{call usp_cita_buscarPorId (?)}";
}
