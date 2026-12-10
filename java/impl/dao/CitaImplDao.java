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
import dao.CitaDAO;
import dto.CitaDetalle;
import entidad.Cita;
import util.CitaProcedures;

public class CitaImplDao implements CitaDAO{

	private static final Logger log = LogManager.getLogger(CitaImplDao.class);
	
	@Override
	public int insertar(Cita c) {
		log.info("Iniciando - insertar()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(CitaProcedures.CITA_INSERTAR);
		){
			
			cst.setInt(1, c.getIdPaciente());
	        cst.setInt(2, c.getIdHorario());
	        cst.setString(3, c.getMotivo());
			
			procesar = cst.executeUpdate();
			
			if(procesar > 0) {
				log.info("insertar() - Cita registrada horario  {}", c.getIdHorario());
			}else {
				log.warn("insertar() - No se pudo registrar cita horario {}", c.getIdHorario());
			}
			
		}catch(SQLException e) {
			log.error("insertar() - Error {}: {}", c.getIdHorario(), e.getMessage());
		}
		return procesar;
	}

	@Override
	public int cancelar(Integer idCita) {
		log.info("Iniciando - cancelar()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(CitaProcedures.CITA_CANCELAR);
		){
			
			cst.setInt(1, idCita);
			
			procesar = cst.executeUpdate();
			
			if(procesar > 0) {
				log.info("cancelar({}) - Realizado", idCita);
			}else {
				log.warn("cancelar({}) - No realizado", idCita);
			}
			
		}catch(SQLException e) {
			log.error("cancelar({}) - Error: {}", idCita, e.getMessage());
		}
		return procesar;
	}

	@Override
	public int actualizar(Cita c) {
		log.info("Iniciando - actualizar()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(CitaProcedures.CITA_ACTUALIZAR);
		){
			
			cst.setInt(1, c.getIdCita());
	        cst.setString(2, c.getEstado());
	        cst.setString(3, c.getMotivo());
			
			procesar = cst.executeUpdate();
			
			if(procesar > 0) {
				log.info("actualizar({}) - Realizado", c.getIdCita());
			}else {
				log.warn("actualizar({}) - No realizado", c.getIdCita());
			}
			
		}catch(SQLException e) {
			log.error("actualizar({}) - Error: {}", c.getIdCita(), e.getMessage());
		}
		return procesar;
	}

	@Override
	public List<CitaDetalle> listar() {
		log.info("Iniciando - listar()");
		List<CitaDetalle> listar  = new ArrayList<> ();
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(CitaProcedures.CITA_LISTAR);
				ResultSet rs = cst.executeQuery();
		){
			while (rs.next()) {
			    CitaDetalle c = new CitaDetalle();
			    c.setIdCita(rs.getInt("id_cita"));
			    c.setIdPaciente(rs.getInt("id_paciente"));
			    c.setIdHorario(rs.getInt("id_horario"));
			    c.setIdMedico(rs.getInt("id_medico"));
			    c.setEstado(rs.getString("estado"));
			    c.setMotivo(rs.getString("motivo"));
			    c.setFecha(rs.getDate("fecha").toLocalDate());
			    c.setHoraInicio(rs.getTime("hora_inicio").toLocalTime());
			    c.setHoraFin(rs.getTime("hora_fin").toLocalTime());
			    c.setPaciente(rs.getString("paciente"));
			    c.setMedico(rs.getString("medico"));
			    listar.add(c);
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
	public CitaDetalle buscarPorId(Integer idCita) {
		log.info("Iniciando - buscarPorId");
		CitaDetalle c = null;
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(CitaProcedures.CITA_BUSCAR_ID);
		){
			cst.setInt(1, idCita);
			
			try(ResultSet rs = cst.executeQuery()){
				if (rs.next()) {
				    c = new CitaDetalle();
				    c.setIdCita(rs.getInt("id_cita"));
				    c.setIdPaciente(rs.getInt("id_paciente"));
				    c.setIdHorario(rs.getInt("id_horario"));
				    c.setIdMedico(rs.getInt("id_medico"));
				    c.setEstado(rs.getString("estado"));
				    c.setMotivo(rs.getString("motivo"));
				    c.setFecha(rs.getDate("fecha").toLocalDate());
				    c.setHoraInicio(rs.getTime("hora_inicio").toLocalTime());
				    c.setHoraFin(rs.getTime("hora_fin").toLocalTime());
				    c.setPaciente(rs.getString("paciente"));
				    c.setMedico(rs.getString("medico"));
				}
			}
			if(c != null) {
				log.info("buscarPorId({}) - Encontrado", idCita);
			}else{
				log.warn("buscarPorId({}) - No encontrado", idCita);
			}
			
		}catch(SQLException e) {
			log.error("buscarPorId({}) - Error: {}", idCita, e.getMessage());
		}
		return c;
	}

}
