package util;

public class PacienteProcedures {

	/*MEDICO*/
	
	//INSERTAR
	public static final String PACIENTE_INSERTAR = "{call usp_paciente_insertar (?,?,?,?)}";
	
	//ACTUALIZAR
	public static final String PACIENTE_ACTUALIZAR = "{call usp_paciente_actualizar (?,?,?,?)}";
	
	//LISTAR
	public static final String PACIENTE_LISTAR = "{call usp_paciente_listar ()}";
	
	//BUSCAR POR ID
	public static final String PACIENTE_BUSCAR_ID = "{call usp_paciente_buscarPorId (?)}";
	
}
