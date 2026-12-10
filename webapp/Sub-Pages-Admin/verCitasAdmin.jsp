<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ include file="/Include/validarAdmin.jsp"%> 
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>MediCita - Ver Citas</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/css/alertify.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/css/themes/default.min.css">
   	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/Admin/ver-citas-admin.css">
</head>
<body>
<div class="sidebar">
    <div class="sb-profile">
        <div class="sb-avatar">AD</div>
        <div><div class="sb-name"><%= nombre %> <%= apellido %></div><div class="sb-role">Administrador</div></div>
    </div>
    <div class="sb-section-label">📋 Pacientes</div>
    <a class="sb-item" href="${pageContext.request.contextPath}/PacientesServlet"><span>🗂️</span> Ver pacientes</a>
    <div class="sb-divider"></div>
    <div class="sb-section-label">👨‍⚕️ Médicos</div>
    <a class="sb-item" href="${pageContext.request.contextPath}/Sub-Pages-Admin/verMedicos.jsp"><span>👨‍⚕️</span> Ver médicos</a>
    <a class="sb-item" href="${pageContext.request.contextPath}/Sub-Pages-Admin/registrarMedico.jsp"><span>➕</span> Registrar médico</a>
    <a class="sb-item danger" href="${pageContext.request.contextPath}/Sub-Pages-Admin/desactivarMedico.jsp"><span>🚫</span> Desactivar médico</a>
    <div class="sb-divider"></div>
    <div class="sb-section-label">📅 Citas</div>
    <a class="sb-item active" href="${pageContext.request.contextPath}/Sub-Pages-Admin/verCitasAdmin.jsp"><span>📅</span> Ver todas las citas</a>
    <a class="sb-item" href="${pageContext.request.contextPath}/Sub-Pages-Admin/horariosAdmin.jsp"><span>🕒</span> Horarios</a>
    <div class="sb-logout">
        <a href="${pageContext.request.contextPath}/LogoutServlet" style="text-decoration:none;">
            <button><i class="fas fa-sign-out-alt"></i> Cerrar sesión</button>
        </a>
    </div>
</div>

<div class="main">
    <div class="page-header">
        <div><h1><i class="fas fa-calendar-check"></i> Todas las Citas</h1><p>Gestión completa de citas del sistema</p></div>
    </div>
    <div class="stats-row">
        <div class="stat-mini"><div class="dot dot-reserva"></div> Reservadas: <strong id="cntReserva">-</strong></div>
        <div class="stat-mini"><div class="dot dot-atendida"></div> Atendidas: <strong id="cntAtendida">-</strong></div>
        <div class="stat-mini"><div class="dot dot-cancelada"></div> Canceladas: <strong id="cntCancelada">-</strong></div>
    </div>
    <div class="filters">
        <input type="text" id="buscador" placeholder="🔍 Buscar..." oninput="filtrar()">
        <select id="filtroEstado" onchange="filtrar()">
            <option value="">Todos los estados</option>
            <option value="RESERVA">RESERVA</option>
            <option value="ATENDIDA">ATENDIDA</option>
            <option value="CANCELADA">CANCELADA</option>
        </select>
    </div>
    <div class="table-card">
        <table>
            <thead><tr><th>#</th><th>Paciente</th><th>Médico</th><th>Fecha</th><th>Hora</th><th>Motivo</th><th>Estado</th><th>Acción</th></tr></thead>
            <tbody id="tablaCitas"><tr><td colspan="8" style="text-align:center;padding:2rem;color:#64748b;"><i class="fas fa-spinner fa-spin"></i> Cargando...</td></tr></tbody>
        </table>
    </div>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/alertify.min.js"></script>
<script>
    window.APP = {
        ctx: "${pageContext.request.contextPath}",
        idUsuario: <%= session.getAttribute("idUsuario") != null ? session.getAttribute("idUsuario") : 0 %>
    };
</script>
<script src="${pageContext.request.contextPath}/js/Admin/ver-citas-admin.js"></script>

</body>
</html>
