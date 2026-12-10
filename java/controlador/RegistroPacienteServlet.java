package controlador;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.time.Period;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import dao.PacienteDAO;
import dao.UsuarioDAO;
import entidad.Usuario;
import entidad.Paciente;
import impl.dao.UsuarioImplDao;
import impl.dao.PacienteImplDao;

@WebServlet("/RegistroPacienteServlet")
public class RegistroPacienteServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
    
	private static final Logger log = LogManager.getLogger(RegistroPacienteServlet.class);

	private UsuarioDAO usuarioDao = new UsuarioImplDao();
	private PacienteDAO pacienteDao = new PacienteImplDao();
	
    public RegistroPacienteServlet() {
        super();
    }

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		log.debug("doGet() - Redirigiendo a RegistroPaciente.jsp");
		response.sendRedirect(request.getContextPath() + "/RegistroPaciente.jsp");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String nombre = request.getParameter("nombre");
	    String apellido = request.getParameter("apellido");
	    String dni = request.getParameter("dni");
	    String email = request.getParameter("email");
	    String telefono = request.getParameter("telefono");
	    String username = request.getParameter("username");
	    String password = request.getParameter("password");

	    String fechaTexto = request.getParameter("fechaNacimiento");
	    String sexo = request.getParameter("sexo");
	    String direccion = request.getParameter("direccion");

	    log.info("doPost() - Intentando registrar paciente. DNI: {}, username: {}", dni, username);

	    try {
		    LocalDate fechaNacimiento = LocalDate.parse(fechaTexto);
		    LocalDate hoy = LocalDate.now();

		    if (fechaNacimiento.isAfter(hoy)) {
		    	log.warn("doPost() - Registro rechazado. Fecha nacimiento futura. DNI: {}, fecha: {}", dni, fechaTexto);
		        response.sendRedirect("RegistroPaciente.jsp?error=fecha");
		        return;
		    }

		    int edad = Period.between(fechaNacimiento, hoy).getYears();

		    if (edad < 18) {
		    	log.warn("doPost() - Registro rechazado. Paciente menor de edad. DNI: {}, edad: {}", dni, edad);
		        response.sendRedirect("RegistroPaciente.jsp?error=menor");
		        return;
		    }

		    Usuario u = new Usuario();
		    u.setNombre(nombre);
		    u.setApellido(apellido);
		    u.setDni(dni);
		    u.setEmail(email);
		    u.setTelefono(telefono);
		    u.setUsername(username);
		    u.setPasswordHash(password);
		    u.setRol("PACIENTE");

		    int idUsuario = usuarioDao.insertarRetornandoId(u);

		    log.info("doPost() - Usuario PACIENTE creado correctamente. idUsuario: {}, DNI: {}", idUsuario, dni);

		    Paciente p = new Paciente();
		    p.setIdUsuario(idUsuario);
		    p.setFechaNacimiento(fechaNacimiento);
		    p.setSexo(sexo);
		    p.setDireccion(direccion);

		    int resultadoPaciente = pacienteDao.insertar(p);

		    if (resultadoPaciente > 0) {
		    	log.info("doPost() - Paciente registrado correctamente. idUsuario: {}", idUsuario);
		    } else {
		    	log.warn("doPost() - Usuario creado, pero no se confirmó registro de paciente. idUsuario: {}", idUsuario);
		    }

		    response.sendRedirect("Login.jsp?registro=ok");

	    } catch (Exception e) {
	    	log.error("doPost() - Error registrando paciente. DNI: {}, username: {}, error: {}", dni, username, e.getMessage(), e);
	    	response.sendRedirect("RegistroPaciente.jsp?error=registro");
	    }
	}
}