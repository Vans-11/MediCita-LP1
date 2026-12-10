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
import dao.MedicoDAO;
import dto.MedicoDetalle;
import entidad.Medico;
import util.MedicoProcedures;

public class MedicoImplDao implements MedicoDAO{

	private static final Logger log = LogManager.getLogger(MedicoImplDao.class);
	
	@Override
	public int insertar(Medico m) {
		log.info("Iniciando - insertar()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(MedicoProcedures.MEDICO_INSERTAR);
		){
			
			cst.setInt(1, m.getIdUsuario());
	        cst.setString(2, m.getCmp());
	        cst.setInt(3, m.getIdEspecialidad());
			procesar = cst.executeUpdate();
			
			if(procesar > 0) {
				log.info("insertar() - Medico registrado usuario {}", m.getIdUsuario());
			}else {
				log.warn("insertar() - No se pudo registrar {}", m.getIdUsuario());
			}
			
		}catch(SQLException e) {
			log.error("insertar() - Error {}: {}", m.getIdUsuario(), e.getMessage());
		}
		return procesar;
	}

	@Override
	public int actualizar(Medico m) {
		log.info("Iniciando - actualizar()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(MedicoProcedures.MEDICO_ACTUALIZAR);
		){
			
			cst.setInt(1, m.getIdMedico());
	        cst.setString(2, m.getCmp());
	        cst.setInt(3, m.getIdEspecialidad());

	        procesar = cst.executeUpdate();
			
	        if (procesar > 0) {
	            log.info("actualizar({}) - Realizado", m.getIdMedico());
	        } else {
	            log.warn("actualizar({}) - No realizado", m.getIdMedico());
	        }

	    } catch (SQLException e) {
	        log.error("actualizar({}) - Error: {}", m.getIdMedico(), e.getMessage());
	    }
		return procesar;
	}

	@Override
	public List<MedicoDetalle> listar() {
		log.info("Iniciando - listar()");

		List<MedicoDetalle> listar = new ArrayList<>();

		try (Connection con = MySQL.conexion();
			 CallableStatement cst = con.prepareCall(MedicoProcedures.MEDICO_LISTAR);
			 ResultSet rs = cst.executeQuery()) {

			while (rs.next()) {
				MedicoDetalle m = new MedicoDetalle();
				m.setIdMedico(rs.getInt("id_medico"));
				m.setIdUsuario(rs.getInt("id_usuario"));
				m.setNombre(rs.getString("nombre"));
				m.setApellido(rs.getString("apellido"));
				m.setDni(rs.getString("dni"));
				m.setEmail(rs.getString("email"));
				m.setTelefono(rs.getString("telefono"));
				m.setCmp(rs.getString("cmp"));
				m.setIdEspecialidad(rs.getInt("id_especialidad"));
				m.setEspecialidad(rs.getString("especialidad"));
				m.setEstado(rs.getString("estado"));

				listar.add(m);
			}

			if (!listar.isEmpty()) {
				log.info("listar() - {} registros encontrados", listar.size());
			} else {
				log.warn("listar() - Sin registros");
			}

		} catch (SQLException e) {
			log.error("listar() - Error: {}", e.getMessage());
		}

		return listar;
	}

	@Override
	public List<MedicoDetalle> listarActivos() {
		log.info("Iniciando - listarActivos()");

		List<MedicoDetalle> listar = new ArrayList<>();

		try (Connection con = MySQL.conexion();
			 CallableStatement cst = con.prepareCall(MedicoProcedures.MEDICO_LISTAR_ACTIVO);
			 ResultSet rs = cst.executeQuery()) {

			while (rs.next()) {
				MedicoDetalle m = new MedicoDetalle();
				m.setIdMedico(rs.getInt("id_medico"));
				m.setIdUsuario(rs.getInt("id_usuario"));
				m.setNombre(rs.getString("nombre"));
				m.setApellido(rs.getString("apellido"));
				m.setDni(rs.getString("dni"));
				m.setEmail(rs.getString("email"));
				m.setTelefono(rs.getString("telefono"));
				m.setCmp(rs.getString("cmp"));
				m.setIdEspecialidad(rs.getInt("id_especialidad"));
				m.setEspecialidad(rs.getString("especialidad"));
				listar.add(m);
			}

			if (!listar.isEmpty()) {
				log.info("listarActivos() - {} registros encontrados", listar.size());
			} else {
				log.warn("listarActivos() - Sin registros activos");
			}

		} catch (SQLException e) {
			log.error("listarActivos() - Error: {}", e.getMessage());
		}

		return listar;
	}
	
	@Override
	public MedicoDetalle buscarPorId(Integer idMedico) {
	    log.info("Iniciando - buscarPorId({})", idMedico);

	    MedicoDetalle m = null;

	    try (Connection con = MySQL.conexion();
	         CallableStatement cst = con.prepareCall(MedicoProcedures.MEDICO_BUSCAR_ID)) {

	        cst.setInt(1, idMedico);

	        try (ResultSet rs = cst.executeQuery()) {
	            if (rs.next()) {
	            	m = new MedicoDetalle();
	                m.setIdMedico(rs.getInt("id_medico"));
	                m.setIdUsuario(rs.getInt("id_usuario"));
	                m.setNombre(rs.getString("nombre"));
	                m.setApellido(rs.getString("apellido"));
	                m.setDni(rs.getString("dni"));
	                m.setEmail(rs.getString("email"));
	                m.setTelefono(rs.getString("telefono"));
	                m.setCmp(rs.getString("cmp"));
	                m.setEspecialidad(rs.getString("especialidad"));
	            }
	        }

	        if (m != null) {
	            log.info("buscarPorId({}) - Encontrado", idMedico);
	        } else {
	            log.warn("buscarPorId({}) - No encontrado", idMedico);
	        }

	    } catch (SQLException e) {
	        log.error("buscarPorId({}) - Error: {}", idMedico, e.getMessage());
	    }
	    return m;
	}

}
