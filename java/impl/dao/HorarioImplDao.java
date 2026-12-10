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
import dao.HorarioDAO;
import dto.HorarioDetalle;
import entidad.Horario;
import util.HorarioProcedures;


public class HorarioImplDao implements HorarioDAO{

	private static final Logger log = LogManager.getLogger(HorarioImplDao.class);
	
	@Override
	public int insertar(Horario h) {
		log.info("Iniciando - insertar()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(HorarioProcedures.HORARIO_INSERTAR);
		){
			
			 cst.setInt(1, h.getIdMedico());
			 cst.setDate(2, java.sql.Date.valueOf(h.getFecha()));
		     cst.setTime(3, java.sql.Time.valueOf(h.getHoraInicio()));
		     cst.setTime(4, java.sql.Time.valueOf(h.getHoraFin()));
			
			procesar = cst.executeUpdate();
			
			if(procesar > 0) {
				log.info("insertar() - Horario registrado médico {}", h.getIdMedico());
			}else {
				log.warn("insertar() - No se pudo registrar horario médico {}", h.getIdMedico());
			}
			
		}catch(SQLException e) {
			log.error("insertar() - Error {}: {}", h.getIdMedico(), e.getMessage());
		}
		return procesar;
	}

	@Override
	public int eliminar(Integer idHorario) {
		log.info("Iniciando - eliminar()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(HorarioProcedures.HORARIO_ELIMINAR);
		){
			
			cst.setInt(1, idHorario);
			
			procesar = cst.executeUpdate();
			
			if(procesar > 0) {
				log.info("eliminar({}) - Realizado", idHorario);
			}else {
				log.warn("eliminar({}) - No realizado", idHorario);
			}
			
		}catch(SQLException e) {
			log.error("eliminar({}) - Error: {}", idHorario, e.getMessage());
		}
		return procesar;
	}

	@Override
	public int actualizar(Horario h) {
		log.info("Iniciando - actualizar()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(HorarioProcedures.HORARIO_ACTUALIZAR);
		){
			
			cst.setInt(1, h.getIdHorario());
	        cst.setDate(2, java.sql.Date.valueOf(h.getFecha()));
	        cst.setTime(3, java.sql.Time.valueOf(h.getHoraInicio()));
	        cst.setTime(4, java.sql.Time.valueOf(h.getHoraFin()));
			
			procesar = cst.executeUpdate();
			
			if (procesar > 0) {
	            log.info("actualizar({}) - Realizado", h.getIdHorario());
	        } else {
	            log.warn("actualizar({}) - No realizado", h.getIdHorario());
	        }

	    } catch (SQLException e) {
	        log.error("actualizar({}) - Error: {}", h.getIdHorario(), e.getMessage());
	    }
		return procesar;
	}

	@Override
	public List<HorarioDetalle> listar() {
		log.info("Iniciando - listar()");
		List<HorarioDetalle> listar  = new ArrayList<> ();
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(HorarioProcedures.HORARIO_LISTAR_DISPONIBLE);
				ResultSet rs = cst.executeQuery();
		){
			while(rs.next()){
				HorarioDetalle h = new HorarioDetalle();
	            h.setIdHorario(rs.getInt("id_horario"));
	            h.setFecha(rs.getDate("fecha").toLocalDate());
	            h.setHoraInicio(rs.getTime("hora_inicio").toLocalTime());
	            h.setHoraFin(rs.getTime("hora_fin").toLocalTime());
	            h.setIdMedico(rs.getInt("id_medico"));
	            h.setNombre(rs.getString("nombre"));
	            h.setApellido(rs.getString("apellido"));
	            listar.add(h);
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
	public HorarioDetalle buscarPorId(Integer idHorario) {
		log.info("Iniciando - buscarPorId");
		HorarioDetalle h = null;
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(HorarioProcedures.HORARIO_BUSCAR_ID);
		){
			cst.setInt(1, idHorario);
			
			try(ResultSet rs = cst.executeQuery()){
				if(rs.next()) {
					h = new HorarioDetalle();
	                h.setIdHorario(rs.getInt("id_horario"));
	                h.setFecha(rs.getDate("fecha").toLocalDate());
	                h.setHoraInicio(rs.getTime("hora_inicio").toLocalTime());
	                h.setHoraFin(rs.getTime("hora_fin").toLocalTime());
	                h.setIdMedico(rs.getInt("id_medico"));
	                h.setNombre(rs.getString("nombre"));
	                h.setApellido(rs.getString("apellido"));
				}
			}
			if(h != null) {
				log.info("buscarPorId({}) - Encontrado", idHorario);
			}else{
				log.warn("buscarPorId({}) - No encontrado", idHorario);
			}
			
		}catch(SQLException e) {
			log.error("buscarPorId({}) - Error: {}", idHorario, e.getMessage());
		}
		return h;
	}

}
