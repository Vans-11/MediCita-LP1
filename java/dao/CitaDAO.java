package dao;

import java.util.List;

import dto.CitaDetalle;
import entidad.Cita;

public interface CitaDAO {

	int insertar (Cita c);
	int cancelar (Integer idCita);
	int actualizar (Cita c);
	List<CitaDetalle> listar();
	CitaDetalle buscarPorId (Integer idCita);
	
}
