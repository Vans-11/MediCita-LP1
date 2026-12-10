package dao;

import java.util.List;

import dto.HorarioDetalle;
import entidad.Horario;

public interface HorarioDAO {

	int insertar (Horario h);
	int eliminar (Integer idHorario);
	int actualizar (Horario h);
	List<HorarioDetalle> listar();
	HorarioDetalle buscarPorId (Integer idHorario);
	
}
