<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ include file="/Include/validarAdmin.jsp"%> 
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>MediCita - Desactivar Médico</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/css/alertify.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/css/themes/default.min.css">
   	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/Admin/desactivar-medico.css">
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
    <a class="sb-item danger active" href="${pageContext.request.contextPath}/Sub-Pages-Admin/desactivarMedico.jsp"><span>🚫</span> Desactivar médico</a>
    <div class="sb-divider"></div>
    <div class="sb-section-label">📅 Citas</div>
    <a class="sb-item" href="${pageContext.request.contextPath}/Sub-Pages-Admin/verCitasAdmin.jsp"><span>📅</span> Ver todas las citas</a>
    <a class="sb-item" href="${pageContext.request.contextPath}/Sub-Pages-Admin/horariosAdmin.jsp"><span>🕒</span> Horarios</a>
    <div class="sb-logout">
        <a href="${pageContext.request.contextPath}/LogoutServlet" style="text-decoration:none;">
            <button><i class="fas fa-sign-out-alt"></i> Cerrar sesión</button>
        </a>
    </div>
</div>

<div class="main">
    <div class="page-header">
        <h1><i class="fas fa-user-slash"></i> Desactivar Médico</h1>
        <p>Selecciona el médico que deseas desactivar del sistema</p>
    </div>
    <div class="warning-banner">
        <i class="fas fa-exclamation-triangle"></i>
        <span>Esta acción desactivará al médico. El médico no podrá acceder al sistema pero sus datos se conservarán.</span>
    </div>
    <div class="search-bar">
        <input type="text" id="buscador" placeholder="🔍 Buscar médico..." oninput="filtrarTabla()">
    </div>
    <div class="table-card">
        <table>
            <thead>
                <tr><th>#</th><th>Nombre</th><th>Apellido</th><th>CMP</th><th>Especialidad</th><th>Acción</th></tr>
            </thead>
            <tbody id="tablaMedicos">
                <tr><td colspan="6" style="text-align:center;padding:2rem;color:#64748b;"><i class="fas fa-spinner fa-spin"></i> Cargando...</td></tr>
            </tbody>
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
<script src="${pageContext.request.contextPath}/js/Admin/desactivar-medico.js"></script>

</body>
</html>
