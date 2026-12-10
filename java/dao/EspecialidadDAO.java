package dao;

import entidad.Especialidad;
import java.util.List;

public interface EspecialidadDAO {

	int insertar (Especialidad e);
	int eliminadoLogico (Integer idEspecialidad);
	int actualizar (Especialidad e);
	List<Especialidad> listar();
	Especialidad buscarPorId (Integer idEspecialidad);
	
}
