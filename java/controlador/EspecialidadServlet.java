package controlador;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.Gson;

import dao.EspecialidadDAO;
import entidad.Especialidad;
import impl.dao.EspecialidadImplDao;

@WebServlet("/EspecialidadServlet")
public class EspecialidadServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log = LogManager.getLogger(EspecialidadServlet.class);

    private EspecialidadDAO especialidadDAO = new EspecialidadImplDao();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");

        if (accion == null) {
            accion = "listar";
        }

        try {
            switch (accion) {
                case "listar":
                    listar(request, response);
                    break;

                case "buscarPorId":
                    buscarPorId(request, response);
                    break;

                default:
                    log.warn("doGet() - Acción no reconocida: {}", accion);
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida");
                    break;
            }
        } catch (Exception e) {
            log.error("doGet() - Error en acción {}: {}", accion, e.getMessage());
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error interno");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");

        if (accion == null) {
            accion = "insertar";
        }

        try {
            switch (accion) {
                case "insertar":
                    insertar(request, response);
                    break;

                case "actualizar":
                    actualizar(request, response);
                    break;

                case "eliminar":
                    eliminar(request, response);
                    break;

                default:
                    log.warn("doPost() - Acción no reconocida: {}", accion);
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida");
                    break;
            }
        } catch (Exception e) {
            log.error("doPost() - Error en acción {}: {}", accion, e.getMessage());
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error interno");
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        log.info("listar() - Iniciando listado de especialidades");

        List<Especialidad> lista = especialidadDAO.listar();

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(gson.toJson(lista));

        log.info("listar() - {} especialidades enviadas", lista.size());
    }

    private void buscarPorId(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Integer id = Integer.parseInt(request.getParameter("id"));

        log.info("buscarPorId({}) - Buscando especialidad", id);

        Especialidad e = especialidadDAO.buscarPorId(id);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(gson.toJson(e));

        if (e != null) {
            log.info("buscarPorId({}) - Encontrada", id);
        } else {
            log.warn("buscarPorId({}) - No encontrada", id);
        }
    }

    private void insertar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String nombre = request.getParameter("nombre");

        log.info("insertar() - Intentando registrar especialidad: {}", nombre);

        Especialidad e = new Especialidad();
        e.setNombre(nombre);

        int resultado = especialidadDAO.insertar(e);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        if (resultado > 0) {
            log.info("insertar() - Especialidad registrada: {}", nombre);
            response.getWriter().write("{\"ok\":true}");
        } else {
            log.warn("insertar() - No se pudo registrar: {}", nombre);
            response.getWriter().write("{\"ok\":false}");
        }
    }

    private void actualizar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Integer id = Integer.parseInt(request.getParameter("id"));
        String nombre = request.getParameter("nombre");

        log.info("actualizar({}) - Intentando actualizar especialidad", id);

        Especialidad e = new Especialidad();
        e.setIdEspecialidad(id);
        e.setNombre(nombre);

        int resultado = especialidadDAO.actualizar(e);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        if (resultado > 0) {
            log.info("actualizar({}) - Actualizada correctamente", id);
            response.getWriter().write("{\"ok\":true}");
        } else {
            log.warn("actualizar({}) - No se pudo actualizar", id);
            response.getWriter().write("{\"ok\":false}");
        }
    }

    private void eliminar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Integer id = Integer.parseInt(request.getParameter("id"));

        log.info("eliminar({}) - Intentando eliminación lógica", id);

        int resultado = especialidadDAO.eliminadoLogico(id);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        if (resultado > 0) {
            log.info("eliminar({}) - Eliminación lógica correcta", id);
            response.getWriter().write("{\"ok\":true}");
        } else {
            log.warn("eliminar({}) - No se pudo eliminar", id);
            response.getWriter().write("{\"ok\":false}");
        }
    }
}