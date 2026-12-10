package dao;

import java.util.List;

import dto.PacienteDetalle;
import entidad.Paciente;


public interface PacienteDAO {
	
	int insertar (Paciente p);
	int actualizar (Paciente p);
	List<PacienteDetalle> listar();
	PacienteDetalle buscarPorId (Integer idPaciente);
	
}
