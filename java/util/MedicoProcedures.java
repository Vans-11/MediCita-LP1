package util;

public class MedicoProcedures {

	/*MEDICO*/
	
	//INSERTAR
	public static final String MEDICO_INSERTAR = "{call usp_medico_insertar (?,?,?)}";
	
	//ACTUALIZAR
	public static final String MEDICO_ACTUALIZAR = "{call usp_medico_actualizar (?,?,?)}";
	
	//LISTAR
	public static final String MEDICO_LISTAR = "{call usp_medico_listar ()}";
	
	//LISTAR ACTIVO
	public static final String MEDICO_LISTAR_ACTIVO = "{call usp_medico_listar_activos ()}";
	
	//BUSCAR POR ID
	public static final String MEDICO_BUSCAR_ID = "{call usp_medico_buscarPorId (?)}";
	
}
