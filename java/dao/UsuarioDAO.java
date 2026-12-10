package dao;

import java.util.List;

import entidad.Usuario;

public interface UsuarioDAO {
	
	int insertar (Usuario u);
	int insertarRetornandoId(Usuario u);
	int actualizar (Usuario u);
	int actualizarpassword (Integer idUsuario, String passwordHash);
	int eliminadoLogico (Integer idUsuario);
	List<Usuario> listar();
	Usuario buscarPorId (Integer idUsuario);
	Usuario buscarTodoPorId (Integer idUsuario);
	
}
