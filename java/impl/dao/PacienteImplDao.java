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
import dao.PacienteDAO;
import dto.PacienteDetalle;
import entidad.Paciente;
import util.PacienteProcedures;

public class PacienteImplDao implements PacienteDAO{

	private static final Logger log = LogManager.getLogger(PacienteImplDao.class);
	
	@Override
	public int insertar(Paciente p) {
		log.info("Iniciando - insertar()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(PacienteProcedures.PACIENTE_INSERTAR);
		){
			cst.setInt(1, p.getIdUsuario());
			cst.setDate(2, java.sql.Date.valueOf(p.getFechaNacimiento()));
			cst.setString(3, p.getSexo());
			cst.setString(4, p.getDireccion());

			procesar = cst.executeUpdate();
			
			if(procesar > 0) {
				log.info("insertar() - Paciente registrado {}", p.getIdUsuario());
			}else {
				log.warn("insertar() - No se pudo registrar {}", p.getIdUsuario());
			}
			
		}catch(SQLException e) {
			log.error("insertar() - Error {}: {}", p.getIdUsuario(), e.getMessage());
		}
		return procesar;
	}

	@Override
	public int actualizar(Paciente p) {
		log.info("Iniciando - actualizar()");
		int procesar = 0;
		
		try (Connection con = MySQL.conexion();
				CallableStatement cst = con.prepareCall(PacienteProcedures.PACIENTE_ACTUALIZAR);
		){
			
			cst.setInt(1, p.getIdPaciente());
			cst.setDate(2, java.sql.Date.valueOf(p.getFechaNacimiento()));
			cst.setString(3, p.getSexo());
			cst.setString(4, p.getDireccion());
			
			procesar = cst.executeUpdate();
			
			if(procesar > 0) {
				log.info("actualizar() -  Realizado {}", p.getIdUsuario());
			}else {
				log.warn("actualizar() - No realizado {}", p.getIdUsuario());
			}
			
		}catch(SQLException e) {
			log.error("actualizar() - Error {}: {}", p.getIdUsuario(), e.getMessage());
		}
		return procesar;
	}

	@Override
	public List<PacienteDetalle> listar() {
	    log.info("Iniciando - listar()");

	    List<PacienteDetalle> lista = new ArrayList<>();

	    try (Connection con = MySQL.conexion();
	         CallableStatement cst = con.prepareCall(PacienteProcedures.PACIENTE_LISTAR);
	         ResultSet rs = cst.executeQuery()) {

	        while (rs.next()) {
	            PacienteDetalle p = new PacienteDetalle();
	            p.setIdPaciente(rs.getInt("id_paciente"));
	            p.setIdUsuario(rs.getInt("id_usuario"));
	            p.setNombre(rs.getString("nombre"));
	            p.setApellido(rs.getString("apellido"));
	            p.setDni(rs.getString("dni"));
	            p.setEmail(rs.getString("email"));
	            p.setTelefono(rs.getString("telefono"));
	            lista.add(p);
	        }

	        if (!lista.isEmpty()) {
	            log.info("listar() - {} registros encontrados", lista.size());
	        } else {
	            log.warn("listar() - Sin registros");
	        }

	    } catch (SQLException e) {
	        log.error("listar() - Error: {}", e.getMessage());
	    }

	    return lista;
	}


	@Override
	public PacienteDetalle buscarPorId(Integer idPaciente) {
	    log.info("Iniciando - buscarPorId({})", idPaciente);

	    PacienteDetalle p = null;

	    try (Connection con = MySQL.conexion();
	         CallableStatement cst = con.prepareCall(PacienteProcedures.PACIENTE_BUSCAR_ID)) {

	        cst.setInt(1, idPaciente);

	        try (ResultSet rs = cst.executeQuery()) {
	            if (rs.next()) {
	                p = new PacienteDetalle();
	                p.setIdPaciente(rs.getInt("id_paciente"));
	                p.setIdUsuario(rs.getInt("id_usuario"));
	                p.setNombre(rs.getString("nombre"));
	                p.setApellido(rs.getString("apellido"));
	                p.setDni(rs.getString("dni"));
	                p.setEmail(rs.getString("email"));
	                p.setTelefono(rs.getString("telefono"));
	                p.setFechaNacimiento(rs.getDate("fecha_nacimiento").toLocalDate());
	                p.setSexo(rs.getString("sexo"));
	                p.setDireccion(rs.getString("direccion"));
	            }
	        }

	        if (p != null) {
	            log.info("buscarPorId({}) - Encontrado", idPaciente);
	        } else {
	            log.warn("buscarPorId({}) - No encontrado", idPaciente);
	        }

	    } catch (SQLException e) {
	        log.error("buscarPorId({}) - Error: {}", idPaciente, e.getMessage());
	    }
	    return p;
	}

}
