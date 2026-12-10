package dao;

import java.util.List;

import dto.MedicoDetalle;
import entidad.Medico;

public interface MedicoDAO {
	
	int insertar(Medico m);
	int actualizar(Medico m);
	List<MedicoDetalle> listar();
	MedicoDetalle buscarPorId(Integer idMedico);
	List<MedicoDetalle> listarActivos();
	
}
