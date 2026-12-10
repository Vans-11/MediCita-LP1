package util;

public class HorarioProcedures {

	/*HORARIO*/
	
	//INSERTAR
	public static final String HORARIO_INSERTAR = "{call usp_horario_insertar (?,?,?,?)}";
	
	//ELIMINAR
	public static final String HORARIO_ELIMINAR = "{call usp_horario_eliminar (?)}";
	
	//ACTUALIZAR
	public static final String HORARIO_ACTUALIZAR = "{call usp_horario_actualizar (?,?,?,?)}";
		
	//LISTAR DISPONIBLES
	public static final String HORARIO_LISTAR_DISPONIBLE = "{call usp_horario_listarDisponibles ()}";
	
	//BUSCAR POR ID
	public static final String HORARIO_BUSCAR_ID= "{call usp_horario_buscarPorId (?)}";
	
}
