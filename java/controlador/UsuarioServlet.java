package controlador;

import java.io.IOException;

import com.google.gson.Gson;

import dao.UsuarioDAO;
import entidad.Usuario;
import impl.dao.UsuarioImplDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/UsuarioServlet")
public class UsuarioServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final UsuarioDAO usuarioDao = new UsuarioImplDao();
    private final Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion == null || accion.trim().isEmpty()) {
            accion = "listar";
        }

        switch (accion) {
            case "listar":
                escribirJson(response, usuarioDao.listar());
                break;

            case "buscarPorId":
                Integer id = Integer.parseInt(request.getParameter("id"));
                escribirJson(response, usuarioDao.buscarPorId(id));
                break;

            case "buscarTodoPorId":
                Integer idTodo = Integer.parseInt(request.getParameter("id"));
                escribirJson(response, usuarioDao.buscarTodoPorId(idTodo));
                break;

            default:
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion == null || accion.trim().isEmpty()) {
            accion = "actualizar";
        }

        switch (accion) {
            case "actualizar":
                actualizar(request, response);
                break;

            case "actualizarpassword":
                actualizarPassword(request, response);
                break;

            default:
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida");
                break;
        }
    }

    private void actualizar(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Usuario u = new Usuario();
        u.setIdUsuario(Integer.parseInt(request.getParameter("idUsuario")));
        u.setNombre(request.getParameter("nombre"));
        u.setApellido(request.getParameter("apellido"));
        u.setEmail(request.getParameter("email"));
        u.setTelefono(request.getParameter("telefono"));

        int resultado = usuarioDao.actualizar(u);

        if (resultado > 0) {
            HttpSession session = request.getSession(false);

            if (session != null && session.getAttribute("idUsuario") != null) {
                Integer idSesion = (Integer) session.getAttribute("idUsuario");

                if (idSesion.equals(u.getIdUsuario())) {
                    session.setAttribute("nombre", u.getNombre());
                    session.setAttribute("apellido", u.getApellido());
                }
            }

            escribirJsonRaw(response, "{\"ok\":true}");
        } else {
            escribirJsonRaw(response, "{\"ok\":false}");
        }
    }

    private void actualizarPassword(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer idUsuario = Integer.parseInt(request.getParameter("idUsuario"));
        String password = request.getParameter("password");

        int resultado = usuarioDao.actualizarpassword(idUsuario, password);
        escribirJsonRaw(response, resultado > 0 ? "{\"ok\":true}" : "{\"ok\":false}");
    }

    private void escribirJson(HttpServletResponse response, Object data) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(gson.toJson(data));
    }

    private void escribirJsonRaw(HttpServletResponse response, String json) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
    }
}
