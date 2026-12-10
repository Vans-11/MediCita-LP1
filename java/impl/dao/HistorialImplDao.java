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
import dao.HistorialDAO;
import dto.HistorialDetalle;
import entidad.Historial;
import util.HistorialProcedures;

public class HistorialImplDao implements HistorialDAO{

	private static final Logger log = LogManager.getLogger(HistorialImplDao.class);
	
	@Override
	public int insertar(Historial h) {
		log.info("Iniciando - insertar()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(HistorialProcedures.HISTORIAL_INSERTAR);
		){
			
			cst.setInt(1, h.getIdCita());
	        cst.setString(2, h.getDiagnostico());
	        cst.setString(3, h.getTratamiento());
	        cst.setString(4, h.getObservaciones());
			
			procesar = cst.executeUpdate();
			
			if(procesar > 0) {
				log.info("insertar() - Especialiada registrada {}", h.getIdCita());
			}else {
				log.warn("insertar() - No se pudo registrar {}", h.getIdCita());
			}
			
		}catch(SQLException E) {
			log.error("insertar() - Error {}: {}", h.getIdCita(), E.getMessage());
		}
		return procesar;
	}


	@Override
	public int actualizar(Historial h) {
		log.info("Iniciando - actualizar()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(HistorialProcedures.HISTORIAL_ACTUALIZAR);
		){
			
			cst.setInt(1, h.getIdHistorial());
	        cst.setString(2, h.getDiagnostico());
	        cst.setString(3, h.getTratamiento());
	        cst.setString(4, h.getObservaciones());
			
			procesar = cst.executeUpdate();
			
			if (procesar > 0) {
	            log.info("actualizar({}) - Realizado", h.getIdHistorial());
	        } else {
	            log.warn("actualizar({}) - No realizado", h.getIdHistorial());
	        }

	    } catch (SQLException e) {
	        log.error("actualizar({}) - Error: {}", h.getIdHistorial(), e.getMessage());
	    }
		return procesar;
	}

	@Override
	public List<HistorialDetalle> listar() {
		log.info("Iniciando - listar()");
		List<HistorialDetalle> listar  = new ArrayList<> ();
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(HistorialProcedures.HISTORIAL_LISTAR);
				ResultSet rs = cst.executeQuery();
		){
			while(rs.next()){
				HistorialDetalle h = new HistorialDetalle();
	            h.setIdHistorial(rs.getInt("id_historial"));
	            h.setIdCita(rs.getInt("id_cita"));
	            h.setEstado(rs.getString("estado"));
	            h.setDiagnostico(rs.getString("diagnostico"));
	            h.setTratamiento(rs.getString("tratamiento"));
	            h.setObservaciones(rs.getString("observaciones"));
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
	public HistorialDetalle buscarPorId(Integer idHistorial) {
		log.info("Iniciando - buscarPorId");
		HistorialDetalle h = null;
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(HistorialProcedures.HISTORIAL_BUSCAR_ID);
		){
			cst.setInt(1, idHistorial);
			
			try(ResultSet rs = cst.executeQuery()){
				if(rs.next()) {
					h = new HistorialDetalle();
	                h.setIdHistorial(rs.getInt("id_historial"));
	                h.setIdCita(rs.getInt("id_cita"));
	                h.setEstado(rs.getString("estado"));
	                h.setDiagnostico(rs.getString("diagnostico"));
	                h.setTratamiento(rs.getString("tratamiento"));
	                h.setObservaciones(rs.getString("observaciones"));
				}
			}
			if(h != null) {
				log.info("buscarPorId({}) - Encontrado", idHistorial);
			}else{
				log.warn("buscarPorId({}) - No encontrado", idHistorial);
			}
			
		}catch(SQLException e) {
			log.error("buscarPorId({}) - Error: {}", idHistorial, e.getMessage());
		}
		return h;
	}

}
