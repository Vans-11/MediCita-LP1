<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="jakarta.servlet.http.HttpSession"%>
<%@ include file="/Include/validarAdmin.jsp"%> 
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>MediCita - Panel Admin</title>

    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/css/alertify.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/css/themes/default.min.css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/Admin/principal-admin.css">
    
</head>
<body>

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
    <a class="sb-item active" href="${pageContext.request.contextPath}/Sub-Pages-Admin/principalAdmin.jsp">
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
    <a class="sb-item" href="${pageContext.request.contextPath}/Sub-Pages-Admin/horariosAdmin.jsp">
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
    <div class="topbar">
        <div>
            <h1><i class="fas fa-tachometer-alt"></i> Panel de Administración</h1>
            <p>Bienvenido, <%= nombre %> <%= apellido %> — Gestión general del sistema MediCita</p>
        </div>
    </div>

    <div class="stats-grid">
        <div class="stat-card">
            <div class="stat-icon blue"><i class="fas fa-users"></i></div>
            <div>
                <div class="stat-value" id="totalPacientes">-</div>
                <div class="stat-label">Pacientes registrados</div>
            </div>
        </div>

        <div class="stat-card">
            <div class="stat-icon green"><i class="fas fa-user-md"></i></div>
            <div>
                <div class="stat-value" id="totalMedicos">-</div>
                <div class="stat-label">Médicos registrados</div>
            </div>
        </div>

        <div class="stat-card">
            <div class="stat-icon orange"><i class="fas fa-calendar-check"></i></div>
            <div>
                <div class="stat-value" id="totalCitas">-</div>
                <div class="stat-label">Citas registradas</div>
            </div>
        </div>

        <div class="stat-card">
            <div class="stat-icon purple"><i class="fas fa-stethoscope"></i></div>
            <div>
                <div class="stat-value" id="totalEspecialidades">-</div>
                <div class="stat-label">Especialidades</div>
            </div>
        </div>
    </div>

    <div class="section-title">
        <i class="fas fa-bolt"></i> Acciones Rápidas
    </div>

    <div class="actions-grid">
        <div class="action-card blue">
            <h3><i class="fas fa-users"></i> Pacientes</h3>
            <p>Ver y gestionar todos los pacientes registrados en el sistema.</p>
            <a href="${pageContext.request.contextPath}/Sub-Pages-Admin/verPacientes.jsp" class="btn-action btn-blue">
                Ver Pacientes
            </a>
        </div>

        <div class="action-card green">
            <h3><i class="fas fa-user-md"></i> Médicos</h3>
            <p>Administrar médicos y asignar especialidades.</p>
            <a href="${pageContext.request.contextPath}/Sub-Pages-Admin/verMedicos.jsp" class="btn-action btn-green">
                Ver Médicos
            </a>
        </div>

        <div class="action-card orange">
            <h3><i class="fas fa-calendar-check"></i> Citas</h3>
            <p>Revisar todas las citas: reservadas, atendidas y canceladas.</p>
            <a href="${pageContext.request.contextPath}/Sub-Pages-Admin/verCitasAdmin.jsp" class="btn-action btn-orange">
                Ver Citas
            </a>
        </div>

        <div class="action-card red">
            <h3><i class="fas fa-user-slash"></i> Desactivar Médico</h3>
            <p>Dar de baja a un médico del sistema. Sus datos se conservarán.</p>
            <a href="${pageContext.request.contextPath}/Sub-Pages-Admin/desactivarMedico.jsp" class="btn-action btn-red">
                Desactivar
            </a>
        </div>

        <div class="action-card purple">
            <h3><i class="fas fa-clock"></i> Horarios</h3>
            <p>Registrar y administrar los horarios disponibles de los médicos.</p>
            <a href="${pageContext.request.contextPath}/Sub-Pages-Admin/horariosAdmin.jsp" class="btn-action btn-purple">
                Ver Horarios
            </a>
        </div>

        <div class="action-card purple">
            <h3><i class="fas fa-key"></i> Seguridad</h3>
            <p>Actualizar la contraseña de tu cuenta de administrador.</p>
            <button type="button" class="btn-action btn-purple" onclick="mostrarPasswordAdmin()">
                Cambiar contraseña
            </button>
        </div>
    </div>

    <div class="password-panel" id="passwordPanel">
        <h3><i class="fas fa-lock"></i> Cambiar contraseña</h3>
        <p>Ingresa tu nueva contraseña. No se mostrará en pantalla.</p>

        <div class="password-grid">
            <div class="form-group">
                <label>Nueva contraseña</label>
                <input type="password" id="adminNewPassword" placeholder="Nueva contraseña">
            </div>

            <div class="form-group">
                <label>Confirmar contraseña</label>
                <input type="password" id="adminConfirmPassword" placeholder="Confirmar contraseña">
            </div>
        </div>

        <div class="password-actions">
            <button type="button" class="btn-action btn-purple" onclick="actualizarPasswordAdmin()">
                <i class="fas fa-save"></i> Guardar contraseña
            </button>

            <button type="button" class="btn-action btn-cancel-pass" onclick="ocultarPasswordAdmin()">
                Cancelar
            </button>
        </div>
    </div>
</main>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/alertify.min.js"></script>

<script>
    window.APP = {
        ctx: "${pageContext.request.contextPath}",
        idUsuario: <%= session.getAttribute("idUsuario") != null ? session.getAttribute("idUsuario") : 0 %>
    };
</script>
<script src="${pageContext.request.contextPath}/js/Admin/principal-admin.js"></script>

</body>
</html>