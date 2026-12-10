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
import dao.MedicoDAO;
import dao.UsuarioDAO;
import dto.MedicoDetalle;
import entidad.Medico;
import entidad.Usuario;
import impl.dao.MedicoImplDao;
import impl.dao.UsuarioImplDao;

@WebServlet("/MedicoServlet")
public class MedicoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log = LogManager.getLogger(MedicoServlet.class);

    private MedicoDAO medicoDao = new MedicoImplDao();
    private UsuarioDAO usuarioDao = new UsuarioImplDao();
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

                case "listarActivos":
                    listarActivos(request, response);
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
            log.error("doGet() - Error en acción {}: {}", accion, e.getMessage(), e);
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

                case "listarActivos":
                    listarActivos(request, response);
                    break;

                default:
                    log.warn("doPost() - Acción no reconocida: {}", accion);
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida");
                    break;
            }
        } catch (Exception e) {
            log.error("doPost() - Error en acción {}: {}", accion, e.getMessage(), e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error interno");
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        log.info("listar() - Iniciando listado de médicos");

        /*
         * Este listado queda para pantallas administrativas generales,
         * por ejemplo Ver Médicos, donde sí puede convenir mostrar activos e inactivos
         * según cómo esté implementado medicoDao.listar().
         */
        List<MedicoDetalle> lista = medicoDao.listar();

        escribirJson(response, lista);

        log.info("listar() - {} médicos enviados", lista.size());
    }

    private void listarActivos(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        log.info("listarActivos() - Iniciando listado de médicos activos");

        /*
         * Este listado debe usarse en:
         * - Desactivar médico
         * - Horarios
         * - Citas
         * Porque ahí solo deben aparecer médicos activos.
         */
        List<MedicoDetalle> lista = medicoDao.listarActivos();

        escribirJson(response, lista);

        log.info("listarActivos() - {} médicos activos enviados", lista.size());
    }

    private void buscarPorId(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Integer id = Integer.parseInt(request.getParameter("id"));

        log.info("buscarPorId({}) - Buscando médico", id);

        MedicoDetalle medico = medicoDao.buscarPorId(id);

        escribirJson(response, medico);

        if (medico != null) {
            log.info("buscarPorId({}) - Médico encontrado", id);
        } else {
            log.warn("buscarPorId({}) - Médico no encontrado", id);
        }
    }

    private void insertar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String dni = request.getParameter("dni");
        String email = request.getParameter("email");
        String telefono = request.getParameter("telefono");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        String cmp = request.getParameter("cmp");
        Integer idEspecialidad = Integer.parseInt(request.getParameter("idEspecialidad"));

        log.info("insertar() - Intentando registrar médico. DNI: {}, username: {}, CMP: {}", dni, username, cmp);

        Usuario u = new Usuario();
        u.setNombre(nombre);
        u.setApellido(apellido);
        u.setDni(dni);
        u.setEmail(email);
        u.setTelefono(telefono);
        u.setUsername(username);
        u.setPasswordHash(password);
        u.setRol("MEDICO");

        int idUsuario = usuarioDao.insertarRetornandoId(u);

        log.info("insertar() - Usuario MEDICO creado. idUsuario: {}, DNI: {}", idUsuario, dni);

        Medico m = new Medico();
        m.setIdUsuario(idUsuario);
        m.setCmp(cmp);
        m.setIdEspecialidad(idEspecialidad);

        int resultado = medicoDao.insertar(m);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        if (resultado > 0) {
            log.info("insertar() - Médico registrado correctamente. idUsuario: {}, CMP: {}", idUsuario, cmp);
            response.getWriter().write("{\"ok\":true}");
        } else {
            log.warn("insertar() - Usuario creado, pero no se confirmó registro médico. idUsuario: {}, CMP: {}", idUsuario, cmp);
            response.getWriter().write("{\"ok\":false}");
        }
    }

    private void actualizar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Integer idMedico = Integer.parseInt(request.getParameter("idMedico"));
        String cmp = request.getParameter("cmp");
        Integer idEspecialidad = Integer.parseInt(request.getParameter("idEspecialidad"));

        log.info("actualizar({}) - Intentando actualizar médico", idMedico);

        Medico m = new Medico();
        m.setIdMedico(idMedico);
        m.setCmp(cmp);
        m.setIdEspecialidad(idEspecialidad);

        int resultado = medicoDao.actualizar(m);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        if (resultado > 0) {
            log.info("actualizar({}) - Médico actualizado correctamente", idMedico);
            response.getWriter().write("{\"ok\":true}");
        } else {
            log.warn("actualizar({}) - No se pudo actualizar médico", idMedico);
            response.getWriter().write("{\"ok\":false}");
        }
    }

    private void eliminar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Integer idUsuario = Integer.parseInt(request.getParameter("idUsuario"));

        log.info("eliminar({}) - Intentando desactivar médico", idUsuario);

        int resultado = usuarioDao.eliminadoLogico(idUsuario);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        if (resultado > 0) {
            log.info("eliminar({}) - Médico desactivado correctamente", idUsuario);
            response.getWriter().write("{\"ok\":true}");
        } else {
            log.warn("eliminar({}) - No se pudo desactivar médico", idUsuario);
            response.getWriter().write("{\"ok\":false}");
        }
    }

    private void escribirJson(HttpServletResponse response, Object data)
            throws IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(gson.toJson(data));
    }
}
