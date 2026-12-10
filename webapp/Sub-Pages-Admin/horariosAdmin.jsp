<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ include file="/Include/validarAdmin.jsp" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>MediCita - Gestión de Horarios</title>

    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/css/alertify.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/css/themes/default.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/Admin/principal-admin.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/Admin/horarios-admin.css">
</head>

<body data-ctx="${pageContext.request.contextPath}">

<aside class="sidebar">
    <div class="sb-brand">
        <i class="fas fa-hospital-alt"></i>
        <span>MediCita</span>
    </div>

    <div class="sb-user">
        <div class="sb-user-name">
            <i class="fas fa-user-shield"></i> <%= nombre %> <%= apellido %>
        </div>
        <div class="sb-user-role">Administrador del sistema</div>
    </div>

    <span class="sb-section">Gestión de Usuarios</span>
    <a class="sb-item" href="${pageContext.request.contextPath}/Sub-Pages-Admin/principalAdmin.jsp">
        <i class="fas fa-tachometer-alt"></i> Dashboard
    </a>
    <a class="sb-item" href="${pageContext.request.contextPath}/Sub-Pages-Admin/verPacientes.jsp">
        <i class="fas fa-users"></i> Pacientes
    </a>
    <a class="sb-item" href="${pageContext.request.contextPath}/Sub-Pages-Admin/verMedicos.jsp">
        <i class="fas fa-user-md"></i> Ver Médicos
    </a>
    <a class="sb-item" href="${pageContext.request.contextPath}/Sub-Pages-Admin/registrarMedico.jsp">
        <i class="fas fa-user-plus"></i> Registrar Médico
    </a>
    <a class="sb-item" href="${pageContext.request.contextPath}/Sub-Pages-Admin/desactivarMedico.jsp">
        <i class="fas fa-user-slash"></i> Desactivar Médico
    </a>

    <div class="sb-divider"></div>

    <span class="sb-section">Gestión de Citas</span>
    <a class="sb-item" href="${pageContext.request.contextPath}/Sub-Pages-Admin/verCitasAdmin.jsp">
        <i class="fas fa-calendar-check"></i> Todas las Citas
    </a>
    <a class="sb-item active" href="${pageContext.request.contextPath}/Sub-Pages-Admin/horariosAdmin.jsp">
        <i class="fas fa-clock"></i> Horarios
    </a>

    <div class="sb-logout">
        <form action="${pageContext.request.contextPath}/LogoutServlet" method="get">
            <button type="submit" class="btn-logout">
                <i class="fas fa-sign-out-alt"></i> Cerrar Sesión
            </button>
        </form>
    </div>
</aside>

<main class="main">
    <div class="topbar horarios-topbar">
        <div>
            <h1><i class="fas fa-clock"></i> Gestión de Horarios</h1>
            <p>Registra, actualiza y administra los horarios disponibles de los médicos.</p>
        </div>
    </div>

    <div class="horarios-grid">
        <section class="horario-card horario-form-card">
            <div class="card-title">
                <i class="fas fa-calendar-plus"></i> Registrar horario
            </div>

            <form id="formHorario" autocomplete="off">
                <input type="hidden" id="idHorario" name="idHorario">
                <input type="hidden" id="accion" name="accion" value="insertar">

                <div class="form-group">
                    <label for="idMedico">Médico</label>
                    <select id="idMedico" name="idMedico" required>
                        <option value="">Seleccione médico</option>
                    </select>
                </div>

                <div class="form-group">
                    <label for="fecha">Fecha</label>
                    <input type="date" id="fecha" name="fecha" required>
                </div>

                <div class="form-row">
                    <div class="form-group">
                        <label for="horaInicio">Hora inicio</label>
                        <input type="time" id="horaInicio" name="horaInicio" required>
                    </div>

                    <div class="form-group">
                        <label for="horaFin">Hora fin</label>
                        <input type="time" id="horaFin" name="horaFin" required>
                    </div>
                </div>

                <div class="form-actions-horario">
                    <button type="button" id="btnLimpiar" class="btn-action btn-light">
                        <i class="fas fa-eraser"></i> Limpiar
                    </button>
                    <button type="submit" id="btnGuardar" class="btn-action btn-cyan">
                        <i class="fas fa-save"></i> Guardar horario
                    </button>
                </div>
            </form>
        </section>

        <section class="horario-card horario-table-card">
            <div class="table-card-header">
                <div class="card-title">
                    <i class="fas fa-list"></i> Horarios registrados
                </div>
                <button type="button" id="btnRefrescar" class="btn-action btn-light">
                    <i class="fas fa-sync-alt"></i> Actualizar
                </button>
            </div>

            <div class="table-wrap">
                <table class="horarios-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Médico</th>
                            <th>Fecha</th>
                            <th>Inicio</th>
                            <th>Fin</th>
                            <th>Acciones</th>
                        </tr>
                    </thead>
                    <tbody id="tablaHorarios">
                        <tr>
                            <td colspan="6">
                                <div class="empty-state">
                                    <i class="fas fa-spinner fa-spin"></i>
                                    Cargando horarios...
                                </div>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </section>
    </div>
</main>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/alertify.min.js"></script>
<script src="${pageContext.request.contextPath}/js/Admin/horarios-admin.js"></script>

</body>
</html>
