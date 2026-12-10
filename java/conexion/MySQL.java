package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class MySQL {
	
	public static void main(String[] args) {
		conexion();
	}
	
	private static final Logger log = LogManager.getLogger(MySQL.class);
	
	public static Connection conexion() {
		log.info("Iniciando conexion()");
		
		String usuarioBD = "sa";
		String passwordBD = "123456";
		String urlConexion = "jdbc:sqlserver://localhost:1433;databaseName=MediCita;encrypt=false;trustServerCertificate=true";
		
		Connection con = null;
		
		try {
			
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			
			con = DriverManager.getConnection(urlConexion, usuarioBD, passwordBD);
			
			if(con != null) {
				log.info("conexion() - Relaizada");
			}else {
				log.warn("conexion() - No relaizada");
			}
			
		} catch (Exception e) {
			log.error("conexion() - Error: " + e.getMessage());
		}
		return con;
	}
}
