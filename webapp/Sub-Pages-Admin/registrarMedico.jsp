<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ include file="/Include/validarAdmin.jsp"%> 
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>MediCita - Registrar Médico</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/css/alertify.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/css/themes/default.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/Admin/registrar-medico.css">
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
    <a class="sb-item active" href="${pageContext.request.contextPath}/Sub-Pages-Admin/registrarMedico.jsp"><span>➕</span> Registrar médico</a>
    <a class="sb-item danger" href="${pageContext.request.contextPath}/Sub-Pages-Admin/desactivarMedico.jsp"><span>🚫</span> Desactivar médico</a>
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
        <h1><i class="fas fa-user-plus"></i> Registrar Médico</h1>
        <p>Completa los datos para registrar un nuevo médico</p>
    </div>
    <div class="form-card">
        <div class="form-section"><i class="fas fa-user"></i> Datos Personales</div>
        <div class="form-grid">
            <div class="form-group"><label>Nombre *</label><input type="text" id="fNombre" placeholder="Nombre"></div>
            <div class="form-group"><label>Apellido *</label><input type="text" id="fApellido" placeholder="Apellido"></div>
            <div class="form-group"><label>DNI *</label><input type="text" id="fDni" maxlength="8" placeholder="12345678"></div>
            <div class="form-group"><label>Teléfono *</label><input type="text" id="fTelefono" maxlength="9" placeholder="987654321"></div>
            <div class="form-group full"><label>Email *</label><input type="email" id="fEmail" placeholder="doctor@mail.com"></div>
        </div>
        <div class="form-section"><i class="fas fa-id-card"></i> Datos de Acceso</div>
        <div class="form-grid">
            <div class="form-group"><label>Username *</label><input type="text" id="fUsername" placeholder="usuario123"></div>
            <div class="form-group"><label>Contraseña *</label><input type="password" id="fPassword" placeholder="mínimo 6 caracteres"></div>
        </div>
        <div class="form-section"><i class="fas fa-stethoscope"></i> Datos Médicos</div>
        <div class="form-grid">
            <div class="form-group"><label>CMP *</label><input type="text" id="fCmp" placeholder="CMP001"></div>
            <div class="form-group"><label>Especialidad *</label><select id="fEspecialidad"><option value="">Seleccionar...</option></select></div>
        </div>
        <div class="form-footer">
            <button class="btn-back" onclick="history.back()"><i class="fas fa-arrow-left"></i> Volver</button>
            <button class="btn-save" onclick="registrar()"><i class="fas fa-save"></i> Registrar Médico</button>
        </div>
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
<script src="${pageContext.request.contextPath}/js/Admin/registrar-medico.js"></script>

</body>
</html>
