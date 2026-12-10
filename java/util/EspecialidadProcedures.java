package util;

public class EspecialidadProcedures {

	/*ESPECIALIDAD*/
	
	//INSERTAR
	public static final String ESPECIALIDAD_INSERTAR = "{call usp_especialidad_insertar (?)}";
		
	//ELIMINADO LOGICO
	public static final String ESPECIALIDAD_ELIMINADO_LOGICO = "{call usp_especialidad_eliminadoLogico (?)}";
		
	//ACTUALIZAR
	public static final String ESPECIALIDAD_ACTUALIZAR = "{call usp_especialidad_actualizar (?,?)}";
		
	//LISTAR
	public static final String ESPECIALIDAD_LISTAR = "{call usp_especialidad_listado ()}";
	
	//BUSCAR POR ID
	public static final String ESPECIALIDAD_BUSCAR_ID= "{call usp_especialidad_buscarPorId (?)}";
}
