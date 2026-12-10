package util;

public class HistorialProcedures {

	/*HISTORIAL*/
	
	//INSERTAR
	public static final String HISTORIAL_INSERTAR = "{call usp_historial_insertar (?,?,?,?)}";
	
	//ACTUALIZAR
	public static final String HISTORIAL_ACTUALIZAR = "{call usp_historial_actualizar (?,?,?,?)}";
	
	//LISTAR
	public static final String HISTORIAL_LISTAR = "{call usp_historial_listar ()}";
	
	//BUSCAR POR ID
	public static final String HISTORIAL_BUSCAR_ID= "{call usp_historial_buscarPorId (?)}";
	
}
