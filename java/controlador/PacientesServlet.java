package controlador;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import dao.PacienteDAO;
import dto.PacienteDetalle;
import impl.dao.PacienteImplDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import util.LocalDateAdapter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@WebServlet({ "/PacientesServlet", "/PacienteServlet" })
public class PacientesServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LogManager.getLogger(PacientesServlet.class);

    private final PacienteDAO pacienteDao = new PacienteImplDao();
    private final Gson gson = new GsonBuilder()
            .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
            .create();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        log.info("PacientesServlet - acción recibida: {}", accion);

        if (accion == null || accion.trim().isEmpty()) {
            log.info("PacientesServlet - redirigiendo a verPacientes.jsp");
            request.getRequestDispatcher("/Sub-Pages-Admin/verPacientes.jsp").forward(request, response);
            return;
        }

        switch (accion) {
            case "listar":
                listar(response);
                break;

            case "buscarPorId":
                buscarPorId(request, response);
                break;

            default:
                log.warn("PacientesServlet - acción no válida: {}", accion);
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    private void listar(HttpServletResponse response) throws IOException {
        List<PacienteDetalle> lista = pacienteDao.listar();
        log.info("PacientesServlet - listar() devolvió {} pacientes", lista != null ? lista.size() : 0);
        escribirJson(response, lista);
    }

    private void buscarPorId(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idParam = request.getParameter("id");

        if (idParam == null || idParam.trim().isEmpty()) {
            log.warn("PacientesServlet - buscarPorId sin id");
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Debe enviar el id del paciente");
            return;
        }

        Integer id = Integer.parseInt(idParam);
        PacienteDetalle paciente = pacienteDao.buscarPorId(id);

        if (paciente == null) {
            log.warn("PacientesServlet - paciente no encontrado con id {}", id);
        } else {
            log.info("PacientesServlet - paciente encontrado con id {}", id);
        }

        escribirJson(response, paciente);
    }

    private void escribirJson(HttpServletResponse response, Object data) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(gson.toJson(data));
    }
}
