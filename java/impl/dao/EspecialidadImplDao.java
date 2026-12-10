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
import dao.EspecialidadDAO;
import entidad.Especialidad;
import util.EspecialidadProcedures;

public class EspecialidadImplDao implements EspecialidadDAO{

	private static final Logger log = LogManager.getLogger(EspecialidadImplDao.class);
	
	@Override
	public int insertar(Especialidad e) {
		log.info("Iniciando - insertar()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(EspecialidadProcedures.ESPECIALIDAD_INSERTAR);
		){
			
			cst.setString(1, e.getNombre());
			
			procesar = cst.executeUpdate();
			
			if(procesar > 0) {
				log.info("insertar() - Especialida registrada {}", e.getNombre());
			}else {
				log.warn("insertar() - No se pudo registrar {}", e.getNombre());
			}
			
		}catch(SQLException E) {
			log.error("insertar() - Error {}: {}", e.getNombre(), E.getMessage());
		}
		return procesar;
	}

	@Override
	public int eliminadoLogico(Integer idEspecialidad) {
		log.info("Iniciando - eliminadoLogico()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(EspecialidadProcedures.ESPECIALIDAD_ELIMINADO_LOGICO);
		){
			
			cst.setInt(1, idEspecialidad);
			
			procesar = cst.executeUpdate();
			
			if(procesar > 0) {
				log.info("eliminadoLogico({}) - Realizado", idEspecialidad);
			}else {
				log.warn("eliminadoLogico({}) - No realizado", idEspecialidad);
			}
			
		}catch(SQLException e) {
			log.error("eliminadoLogico() - Error {}:  {}", idEspecialidad, e.getMessage());
		}
		
		return procesar;
	}

	@Override
	public int actualizar(Especialidad e) {
		log.info("Iniciando - actualizar()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(EspecialidadProcedures.ESPECIALIDAD_ACTUALIZAR);
		){
			
			cst.setInt(1, e.getIdEspecialidad());
	        cst.setString(2, e.getNombre());
			
	        procesar = cst.executeUpdate();
			
	        if (procesar > 0) {
	            log.info("actualizar({}) - Realizado", e.getIdEspecialidad());
	        } else {
	            log.warn("actualizar({}) - No realizado", e.getIdEspecialidad());
	        }

	    } catch (SQLException E) {
	        log.error("actualizar({}) - Error: {}", e.getIdEspecialidad(), E.getMessage());
	    }
		return procesar;
	}

	@Override
	public List<Especialidad> listar() {
		log.info("Iniciando - listar()");
		List<Especialidad> listar  = new ArrayList<> ();
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(EspecialidadProcedures.ESPECIALIDAD_LISTAR);
				ResultSet rs = cst.executeQuery();
		){
			
			while(rs.next()){
				Especialidad e = new Especialidad();
	            e.setIdEspecialidad(rs.getInt("id_especialidad"));
	            e.setNombre(rs.getString("nombre"));
	            e.setEstado(rs.getString("estado"));
	            listar.add(e);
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
	public Especialidad buscarPorId(Integer idEspecialidad) {
		log.info("Iniciando - buscarPorId");
		Especialidad e = null;
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(EspecialidadProcedures.ESPECIALIDAD_BUSCAR_ID);
		){
			cst.setInt(1, idEspecialidad);
			try(ResultSet rs = cst.executeQuery()){
				if(rs.next()) {
					e = new Especialidad();
	                e.setIdEspecialidad(rs.getInt("id_especialidad"));
	                e.setNombre(rs.getString("nombre"));
	                e.setEstado(rs.getString("estado"));
				}
			}
			if(e != null) {
				log.info("buscarPorId({}) - Encontrado", idEspecialidad);
			}else{
				log.warn("buscarPorId({}) - No encontrado", idEspecialidad);
			}
			
		}catch(SQLException E) {
			log.error("buscarPorId({}) - Error: {}", idEspecialidad, E.getMessage());
		}
		return e;
	}

}
