package util;

public class UsuarioProcedures {

	/*USUARIO*/
	
	//INSERTAR
	public static final String USUARIO_INSERTAR = "{call usp_Usuario_insertar (?,?,?,?,?,?,?,?)}";
	
	//ELIMINADO LOGICO
	public static final String USUARIO_ELIMINADO_LOGICO = "{call usp_Usuario_eliminadoLogico (?)}";
	
	//ACTUALIZAR
	public static final String USUARIO_ACTUALIZAR = "{call usp_Usuario_actualizar (?,?,?,?,?)}";
	
	//ACTUALIZAR PASSWORD
	public static final String USUARIO_ACTUALIZAR_PASSWORD = "{call usp_Usuario_actualizarpassword (?,?)}";
	
	//LISTAR
	public static final String USUARIO_LISTAR = "{call usp_Usuario_listar ()}";
	
	//BUSCAR POR ID
	public static final String USUARIO_BUSCAR_ID= "{call usp_Usuario_buscarPorId (?)}";
	
	//BUSCAR TOD0 POR ID
	public static final String USUARIO_BUSCAR_TODO_ID = "{call usp_Usuario_buscarTodoPorId (?)}";
	
}
