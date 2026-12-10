package controlador;

import java.io.IOException;


import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import dao.CitaDAO;
import dto.CitaDetalle;
import entidad.Cita;
import impl.dao.CitaImplDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import util.LocalDateAdapter;
import util.LocalTimeAdapter;

@WebServlet({ "/CitaServlet", "/CitasServlet" })
public class CitasServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final CitaDAO citaDao = new CitaImplDao();
    private final Gson gson = new GsonBuilder()
            .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
            .registerTypeAdapter(LocalTime.class, new LocalTimeAdapter())
            .create();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion == null || accion.trim().isEmpty()) {
            accion = "listar";
        }

        switch (accion) {
            case "listar":
                listar(response);
                break;
            case "buscarPorId":
                buscarPorId(request, response);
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
            accion = "guardar";
        }

        switch (accion) {
            case "guardar":
            case "insertar":
                insertar(request, response);
                break;
            case "actualizar":
                actualizar(request, response);
                break;
            case "cancelar":
                cancelar(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida");
                break;
        }
    }

    private void listar(HttpServletResponse response) throws IOException {
        List<CitaDetalle> lista = citaDao.listar();
        escribirJson(response, lista);
    }

    private void buscarPorId(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        CitaDetalle cita = citaDao.buscarPorId(id);
        escribirJson(response, cita);
    }

    private void insertar(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Map<String, String> datos = obtenerDatos(request);

        Cita c = new Cita();
        c.setIdPaciente(aEntero(valor(request, datos, "idPaciente")));
        c.setIdHorario(aEntero(valor(request, datos, "idHorario")));
        c.setMotivo(valor(request, datos, "motivo"));

        int resultado = citaDao.insertar(c);
        escribirJson(response, resultado > 0 ? "{\"ok\":true}" : "{\"ok\":false}", true);
    }

    private void actualizar(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Map<String, String> datos = obtenerDatos(request);

        Cita c = new Cita();
        c.setIdCita(aEntero(valor(request, datos, "idCita")));
        c.setEstado(valor(request, datos, "estado"));
        c.setMotivo(valor(request, datos, "motivo"));

        int resultado = citaDao.actualizar(c);
        escribirJson(response, resultado > 0 ? "{\"ok\":true}" : "{\"ok\":false}", true);
    }

    private void cancelar(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Map<String, String> datos = obtenerDatos(request);
        Integer idCita = aEntero(valor(request, datos, "idCita"));
        int resultado = citaDao.cancelar(idCita);
        escribirJson(response, resultado > 0 ? "{\"ok\":true}" : "{\"ok\":false}", true);
    }

    @SuppressWarnings("unchecked")
    private Map<String, String> obtenerDatos(HttpServletRequest request) throws IOException {
        String contentType = request.getContentType();

        if (contentType != null && contentType.toLowerCase().contains("application/json")) {
            return gson.fromJson(request.getReader(), Map.class);
        }

        return Map.of();
    }

    private Integer aEntero(String valor) {
        if (valor == null) {
            return null;
        }
        if (valor.endsWith(".0")) {
            valor = valor.substring(0, valor.length() - 2);
        }
        return Integer.parseInt(valor);
    }

    private String valor(HttpServletRequest request, Map<String, String> datos, String nombre) {
        String valor = request.getParameter(nombre);

        if (valor != null) {
            return valor;
        }

        Object v = datos.get(nombre);
        return v == null ? null : String.valueOf(v);
    }

    private void escribirJson(HttpServletResponse response, Object data) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(gson.toJson(data));
    }

    private void escribirJson(HttpServletResponse response, String json, boolean raw) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
    }
}
