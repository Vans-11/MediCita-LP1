package impl.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import conexion.MySQL;
import dao.UsuarioDAO;
import entidad.Usuario;
import util.UsuarioProcedures;

public class UsuarioImplDao implements UsuarioDAO{

	private static final Logger log = LogManager.getLogger(UsuarioImplDao.class);
	
	@Override
	public int insertar(Usuario u) {
		log.info("Iniciando - insertar()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(UsuarioProcedures.USUARIO_INSERTAR);
		){
			cst.setString(1, u.getNombre());
			cst.setString(2, u.getApellido());
			cst.setString(3, u.getDni());
			cst.setString(4, u.getEmail());
			cst.setString(5, u.getTelefono());
			cst.setString(6, u.getUsername());
			cst.setString(7, u.getPasswordHash());
			cst.setString(8, u.getRol());
			
			procesar = cst.executeUpdate();
			
			if(procesar > 0) {
				log.info("insertar() - Usuario registrado {}", u.getUsername());
			}else {
				log.warn("insertar() - No se pudo registrar {}", u.getUsername());
			}
			
		}catch(SQLException e) {
			log.error("insertar() - Error {}: {}", u.getUsername(), e.getMessage());
		}
		
		return procesar;
	}

	@Override
	public int insertarRetornandoId(Usuario u) {
		log.info("Iniciando - insertarRetornandoId()");
		int idGenerado = 0;

	    try (Connection con = MySQL.conexion();
	         CallableStatement cst = con.prepareCall(UsuarioProcedures.USUARIO_INSERTAR)) {

	        cst.setString(1, u.getNombre());
	        cst.setString(2, u.getApellido());
	        cst.setString(3, u.getDni());
	        cst.setString(4, u.getEmail());
	        cst.setString(5, u.getTelefono());
	        cst.setString(6, u.getUsername());
	        cst.setString(7, u.getPasswordHash());
	        cst.setString(8, u.getRol());

	        try (ResultSet rs = cst.executeQuery()) {
	            if (rs.next()) {
	                idGenerado = rs.getInt("id_usuario");
	            }
	        }

	    } catch (SQLException e) {
	        log.error("insertarRetornandoId() - Error: {}", e.getMessage());
	    }

	    return idGenerado;
	}
	
	@Override
	public int actualizar(Usuario u) {
		log.info("Iniciando - actualizar()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(UsuarioProcedures.USUARIO_ACTUALIZAR);
		){
			
			cst.setInt(1, u.getIdUsuario());
			cst.setString(2, u.getNombre());
			cst.setString(3, u.getApellido());
			cst.setString(4, u.getEmail());
			cst.setString(5, u.getTelefono());	
			
			procesar = cst.executeUpdate();
			
			if(procesar > 0) {
				log.info("actualizar({}) - Realizado", u.getIdUsuario());
			}else {
				log.warn("actualizar({}) - No realizado ", u.getIdUsuario());
			}
			
		}catch(SQLException e) {
			log.error("actualizar() - Error {}: {}", u.getIdUsuario(), e.getMessage());
		}
		
		return procesar;
	}

	@Override
	public int actualizarpassword(Integer idUsuario, String passwordHash) {
		log.info("Iniciando - actualizarpassword()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(UsuarioProcedures.USUARIO_ACTUALIZAR_PASSWORD);
		){
			
			cst.setInt(1, idUsuario);
			cst.setString(2, passwordHash);
			
			procesar = cst.executeUpdate();
			
			if(procesar > 0) {
				log.info("actualizarpassword({}) - Realizado", idUsuario);
			}else {
				log.warn("actualizarpassword({}) - No realizado", idUsuario);
			}
			
			
		}catch(SQLException e) {
			log.error("actualizarpassword() - Error {}: {}", idUsuario, e.getMessage());
		}
		
		return procesar;
	}

	@Override
	public int eliminadoLogico(Integer idUsuario) {
		log.info("Iniciando - eliminadoLogico()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(UsuarioProcedures.USUARIO_ELIMINADO_LOGICO);
		){
			
			cst.setInt(1, idUsuario);
			
			procesar = cst.executeUpdate();
			
			if(procesar > 0) {
				log.info("eliminadoLogico({}) - Realizado", idUsuario);
			}else {
				log.warn("eliminadoLogico({}) - No realizado", idUsuario);
			}
			
		}catch(SQLException e) {
			log.error("eliminadoLogico() - Error {}:  {}", idUsuario, e.getMessage());
		}
		
		return procesar;
	}

	@Override
	public List<Usuario> listar() {
		log.info("Iniciando - listar()");
		List<Usuario> listar  = new ArrayList<> ();
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(UsuarioProcedures.USUARIO_LISTAR);
				ResultSet rs = cst.executeQuery();
		){
			
			while(rs.next()){
				Usuario u;
				u = new Usuario();
				u.setIdUsuario(rs.getInt("id_usuario"));
				u.setNombre(rs.getString("nombre"));
				u.setApellido(rs.getString("apellido"));
				u.setEmail(rs.getString("email"));
				u.setDni(rs.getString("dni"));
				u.setTelefono(rs.getString("telefono"));
				u.setUsername(rs.getString("username"));
				listar.add(u);		
			}
			
			if(!listar.isEmpty()) {
				log.info("listar() - {} Registros encontrados", listar.size());
			}else {
				log.warn("listar() - Sin registros");
			}
			
		}catch(SQLException e) {
			log.error("listar() - Error: {}", e.getMessage());
		}
		return listar;
	}

	@Override
	public Usuario buscarPorId(Integer idUsuario) {
		log.info("Iniciando - buscarPorId");
		Usuario u = null;
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(UsuarioProcedures.USUARIO_BUSCAR_ID);
		){
			cst.setInt(1, idUsuario);
			try(ResultSet rs = cst.executeQuery()){
				if(rs.next()) {
					u = new Usuario();
					u.setIdUsuario(rs.getInt("id_usuario"));
					u.setNombre(rs.getString("nombre"));
					u.setApellido(rs.getString("apellido"));
					u.setEmail(rs.getString("email"));
					u.setDni(rs.getString("dni"));
					u.setTelefono(rs.getString("telefono"));
					u.setUsername(rs.getString("username"));
				}
			}
			if(u != null) {
				log.info("buscarPorId({}) - Encontrado", idUsuario);
			}else{
				log.warn("buscarPorId({}) - No encontrado", idUsuario);
			}
			
		}catch(SQLException e) {
			log.error("buscarPorId({}) - Error: {}", idUsuario, e.getMessage());
		}
		return u;
	}

	@Override
	public Usuario buscarTodoPorId(Integer idUsuario) {
		log.info("Iniciando - buscarTodoPorId");
		Usuario u = null;
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(UsuarioProcedures.USUARIO_BUSCAR_TODO_ID);
		){
			cst.setInt(1, idUsuario);
			try(ResultSet rs = cst.executeQuery()){
				if(rs.next()) {
					u = new Usuario();
					u.setIdUsuario(rs.getInt("id_usuario"));
					u.setNombre(rs.getString("nombre"));
					u.setApellido(rs.getString("apellido"));
					u.setEmail(rs.getString("email"));
					u.setDni(rs.getString("dni"));
					u.setTelefono(rs.getString("telefono"));
					u.setUsername(rs.getString("username"));
					u.setRol(rs.getString("rol"));
	                u.setEstado(rs.getString("estado"));
				}
			}
			if(u != null) {
				log.info("buscarTodoPorId({}) - Encontrado", idUsuario);
			}else {
				log.warn("buscarTodoPorId({}) - No encontrado", idUsuario);
			}
			
		}catch(SQLException e) {
			log.error("buscarTodoPorId({}) - Error: {}", idUsuario, e.getMessage());
		}
		return u;
	}

}
