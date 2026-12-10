package dao;

import entidad.Historial;
import java.util.List;
import dto.HistorialDetalle;

public interface HistorialDAO {

	int insertar (Historial h);
	int actualizar (Historial h);
	List<HistorialDetalle> listar();
	HistorialDetalle buscarPorId (Integer idHistorial);
	
}
