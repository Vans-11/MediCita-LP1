package controlador;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import conexion.MySQL;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
	
	private static final Logger log = LogManager.getLogger(LoginServlet.class);
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
		
		log.debug("doGet() - Redirigiendo a Login.jsp");
        response.sendRedirect(request.getContextPath() + "/Login.jsp");
    }

	@Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	String username = request.getParameter("usuario") == null ? "" : request.getParameter("usuario").trim();
    	String password = request.getParameter("password") == null ? "" : request.getParameter("password").trim();

    	log.info("doPost() - Intento de login para usuario: {}", username);

        String sql = """
            SELECT id_usuario, nombre, apellido, rol
            FROM dbo.Usuario
            WHERE username = ?
              AND password = CONVERT(varchar(64), HASHBYTES('SHA2_256', ?), 2)
              AND estado = 'A'
        """;

        try (Connection con = MySQL.conexion();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, username);
            pst.setString(2, password);
            
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    HttpSession session = request.getSession(true);

                    int idUsuario = rs.getInt("id_usuario");
                    String nombre = rs.getString("nombre");
                    String apellido = rs.getString("apellido");
                    String rol = rs.getString("rol");

                    session.setAttribute("idUsuario", idUsuario);
                    session.setAttribute("nombre", nombre);
                    session.setAttribute("apellido", apellido);
                    session.setAttribute("rol", rol);

                    log.info("doPost() - Login correcto. Usuario: {}, idUsuario: {}, rol: {}", username, idUsuario, rol);

                    String redirect;

                    switch (rol) {
                        case "ADMIN":
                            redirect = request.getContextPath() + "/Sub-Pages-Admin/principalAdmin.jsp";
                            break;

                        case "MEDICO":
                            redirect = request.getContextPath() + "/Sub-Pages-Medico/principalMedico.jsp";
                            break;

                        case "PACIENTE":
                            redirect = request.getContextPath() + "/Sub-Pages-Paciente/principalPaciente.jsp";
                            break;

                        default:
                            log.warn("doPost() - Rol no reconocido para usuario {}: {}", username, rol);
                            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                            response.setContentType("application/json");
                            response.setCharacterEncoding("UTF-8");
                            response.getWriter().write("{\"ingreso\":0}");
                            return;
                    }

                    log.debug("doPost() - Redirigiendo usuario {} a {}", username, redirect);

                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.getWriter().write("{\"ingreso\":1,\"redirect\":\"" + redirect + "\"}");
                    return;
                }
            }

            log.warn("doPost() - Login fallido. Usuario o contraseña incorrectos para: {}", username);

        } catch (Exception e) {
        	log.error("doPost() - Error durante login para usuario {}: {}", username, e.getMessage(), e);
        }

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write("{\"ingreso\":0}");
    }
}