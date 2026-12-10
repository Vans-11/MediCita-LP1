package controlador;

import java.io.IOException;

import java.util.List;
import java.util.Map;

import com.google.gson.Gson;

import dao.HistorialDAO;
import dto.HistorialDetalle;
import entidad.Historial;
import impl.dao.HistorialImplDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/HistorialServlet")
public class HistorialServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private final HistorialDAO historialDao = new HistorialImplDao();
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
			List<HistorialDetalle> lista = historialDao.listar();
			escribirJson(response, lista);
			break;

		case "buscarPorId":
			Integer id = Integer.parseInt(request.getParameter("id"));
			escribirJson(response, historialDao.buscarPorId(id));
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
			accion = "insertar";
		}

		switch (accion) {
		case "insertar":
		case "guardar":
			insertar(request, response);
			break;

		case "actualizar":
			actualizar(request, response);
			break;

		default:
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida");
			break;
		}
	}

	private void insertar(HttpServletRequest request, HttpServletResponse response) throws IOException {
		Map<String, String> datos = obtenerDatos(request);
		Historial h = new Historial();
		h.setIdCita(aEntero(valor(request, datos, "idCita")));
		h.setDiagnostico(valor(request, datos, "diagnostico"));
		h.setTratamiento(valor(request, datos, "tratamiento"));
		h.setObservaciones(valor(request, datos, "observaciones"));

		int resultado = historialDao.insertar(h);
		escribirJsonRaw(response, resultado > 0 ? "{\"ok\":true}" : "{\"ok\":false}");
	}

	private void actualizar(HttpServletRequest request, HttpServletResponse response) throws IOException {
		Map<String, String> datos = obtenerDatos(request);
		Historial h = new Historial();
		h.setIdHistorial(aEntero(valor(request, datos, "idHistorial")));
		h.setDiagnostico(valor(request, datos, "diagnostico"));
		h.setTratamiento(valor(request, datos, "tratamiento"));
		h.setObservaciones(valor(request, datos, "observaciones"));

		int resultado = historialDao.actualizar(h);
		escribirJsonRaw(response, resultado > 0 ? "{\"ok\":true}" : "{\"ok\":false}");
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

	private void escribirJsonRaw(HttpServletResponse response, String json) throws IOException {
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		response.getWriter().write(json);
	}
}
