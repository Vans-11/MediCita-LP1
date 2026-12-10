package controlador;

import java.io.BufferedReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import dao.HorarioDAO;
import dto.HorarioDetalle;
import entidad.Horario;
import impl.dao.HorarioImplDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import util.LocalDateAdapter;
import util.LocalTimeAdapter;

@WebServlet("/HorarioServlet")
public class HorarioServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log = LogManager.getLogger(HorarioServlet.class);

    private final HorarioDAO horarioDao = new HorarioImplDao();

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

        try {
            switch (accion) {

                case "listar":
                    listar(request, response);
                    break;

                case "listarDisponibles":
                    listarDisponibles(request, response);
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
            enviarResultado(response, false, 0, "Error interno: " + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion == null || accion.trim().isEmpty()) {
            accion = "insertar";
        }

        try {
            switch (accion) {

                case "insertar":
                case "guardar":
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
            log.error("doPost() - Error en acción {}: {}", accion, e.getMessage(), e);
            enviarResultado(response, false, 0, "Error interno: " + e.getMessage());
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        log.info("listar() - Iniciando listado de horarios");

        List<HorarioDetalle> lista = horarioDao.listar();

        escribirJson(response, lista);

        log.info("listar() - {} horarios enviados", lista.size());
    }

    private void listarDisponibles(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        log.info("listarDisponibles() - Iniciando listado de horarios disponibles");

        /*
         * IMPORTANTE:
         * En tu servlet anterior, listar y listarDisponibles usaban horarioDao.listar().
         * Lo dejo igual para no romper lo que ya te funciona.
         *
         * Si tu DAO tiene un método listarDisponibles(), puedes cambiar esta línea:
         * List<HorarioDetalle> lista = horarioDao.listarDisponibles();
         */
        List<HorarioDetalle> lista = horarioDao.listar();

        escribirJson(response, lista);

        log.info("listarDisponibles() - {} horarios disponibles enviados", lista.size());
    }

    private void buscarPorId(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Integer id = Integer.parseInt(request.getParameter("id"));

        log.info("buscarPorId({}) - Buscando horario", id);

        HorarioDetalle horario = horarioDao.buscarPorId(id);

        escribirJson(response, horario);

        if (horario != null) {
            log.info("buscarPorId({}) - Horario encontrado", id);
        } else {
            log.warn("buscarPorId({}) - Horario no encontrado", id);
        }
    }

    private void insertar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Horario h = obtenerHorarioDesdeRequest(request, false);

        log.info("insertar() - Intentando registrar horario. Médico: {}, Fecha: {}, Hora: {} - {}",
                h.getIdMedico(), h.getFecha(), h.getHoraInicio(), h.getHoraFin());

        int resultado = horarioDao.insertar(h);

        if (resultado > 0) {
            log.info("insertar() - Horario registrado correctamente");
            enviarResultado(response, true, resultado, "Horario registrado correctamente");
        } else {
            log.warn("insertar() - No se pudo registrar horario");
            enviarResultado(response, false, resultado, "No se pudo registrar el horario");
        }
    }

    private void actualizar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Horario h = obtenerHorarioDesdeRequest(request, true);

        log.info("actualizar({}) - Intentando actualizar horario. Fecha: {}, Hora: {} - {}",
                h.getIdHorario(), h.getFecha(), h.getHoraInicio(), h.getHoraFin());

        int resultado = horarioDao.actualizar(h);

        if (resultado > 0) {
            log.info("actualizar({}) - Horario actualizado correctamente", h.getIdHorario());
            enviarResultado(response, true, resultado, "Horario actualizado correctamente");
        } else {
            log.warn("actualizar({}) - No se pudo actualizar horario", h.getIdHorario());
            enviarResultado(response, false, resultado, "No se pudo actualizar el horario");
        }
    }

    private void eliminar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Integer idHorario = obtenerEntero(request, "idHorario", "id");

        log.info("eliminar({}) - Intentando eliminar horario", idHorario);

        int resultado = horarioDao.eliminar(idHorario);

        if (resultado > 0) {
            log.info("eliminar({}) - Horario eliminado correctamente", idHorario);
            enviarResultado(response, true, resultado, "Horario eliminado correctamente");
        } else {
            log.warn("eliminar({}) - No se pudo eliminar horario", idHorario);
            enviarResultado(response, false, resultado, "No se pudo eliminar el horario");
        }
    }

    private Horario obtenerHorarioDesdeRequest(HttpServletRequest request, boolean requiereId)
            throws IOException {

        Map<String, String> datos = leerDatos(request);

        Horario h = new Horario();

        if (requiereId) {
            h.setIdHorario(parseEntero(datos, "idHorario", "id"));
        }

        h.setIdMedico(parseEntero(datos, "idMedico", "id_medico"));
        h.setFecha(LocalDate.parse(parseTexto(datos, "fecha")));
        h.setHoraInicio(LocalTime.parse(parseTexto(datos, "horaInicio", "horaI", "hora_inicio")));
        h.setHoraFin(LocalTime.parse(parseTexto(datos, "horaFin", "horaF", "hora_fin")));

        return h;
    }

    private Map<String, String> leerDatos(HttpServletRequest request)
            throws IOException {

        Map<String, String> datos = new HashMap<>();

        String contentType = request.getContentType();

        if (contentType != null && contentType.toLowerCase().contains("application/json")) {
            StringBuilder sb = new StringBuilder();

            try (BufferedReader reader = request.getReader()) {
                String linea;
                while ((linea = reader.readLine()) != null) {
                    sb.append(linea);
                }
            }

            if (sb.length() > 0) {
                @SuppressWarnings("unchecked")
                Map<String, Object> json = gson.fromJson(sb.toString(), Map.class);

                if (json != null) {
                    for (Map.Entry<String, Object> entry : json.entrySet()) {
                        if (entry.getValue() != null) {
                            datos.put(entry.getKey(), String.valueOf(entry.getValue()));
                        }
                    }
                }
            }

        } else {
            request.getParameterMap().forEach((clave, valores) -> {
                if (valores != null && valores.length > 0) {
                    datos.put(clave, valores[0]);
                }
            });
        }

        return datos;
    }

    private Integer obtenerEntero(HttpServletRequest request, String... claves)
            throws IOException {

        Map<String, String> datos = leerDatos(request);
        return parseEntero(datos, claves);
    }

    private Integer parseEntero(Map<String, String> datos, String... claves) {

        String valor = parseTexto(datos, claves);

        if (valor.endsWith(".0")) {
            valor = valor.substring(0, valor.length() - 2);
        }

        return Integer.parseInt(valor);
    }

    private String parseTexto(Map<String, String> datos, String... claves) {

        for (String clave : claves) {
            String valor = datos.get(clave);

            if (valor != null && !valor.trim().isEmpty() && !"null".equalsIgnoreCase(valor.trim())) {
                return valor.trim();
            }
        }

        throw new IllegalArgumentException("Falta parámetro: " + String.join(" / ", claves));
    }

    private void enviarResultado(HttpServletResponse response, boolean ok, int resultado, String mensaje)
            throws IOException {

        Map<String, Object> r = new HashMap<>();
        r.put("ok", ok);
        r.put("resultado", resultado);
        r.put("mensaje", mensaje);

        escribirJson(response, r);
    }

    private void escribirJson(HttpServletResponse response, Object data)
            throws IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(gson.toJson(data));
    }
}