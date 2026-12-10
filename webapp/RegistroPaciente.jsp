<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>MediCita - Registro Paciente</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/registro-paciente.css">

</head>

<body>

<div class="login-container">

    <div class="login-header">
        <h1><i class="fas fa-user-plus"></i> MediCita</h1>
        <p>Registro de Paciente</p>
    </div>

    <div class="login-body">

        <form action="RegistroPacienteServlet" method="post">

            <div class="row">

                <div class="col-md-6 form-group">
                    <label>Nombres</label>
                    <div class="input-group-custom">
                        <i class="fas fa-user"></i>
                        <input type="text" name="nombre" class="form-control" required>
                    </div>
                </div>

                <div class="col-md-6 form-group">
                    <label>Apellidos</label>
                    <div class="input-group-custom">
                        <i class="fas fa-user"></i>
                        <input type="text" name="apellido" class="form-control" required>
                    </div>
                </div>

                <div class="col-md-6 form-group">
                    <label>DNI</label>
                    <div class="input-group-custom">
                        <i class="fas fa-id-card"></i>
                        <input type="text" name="dni" class="form-control" maxlength="8" required>
                    </div>
                </div>

                <div class="col-md-6 form-group">
                    <label>Teléfono</label>
                    <div class="input-group-custom">
                        <i class="fas fa-phone"></i>
                        <input type="text" name="telefono" class="form-control" maxlength="9" required>
                    </div>
                </div>

                <div class="col-md-12 form-group">
                    <label>Email</label>
                    <div class="input-group-custom">
                        <i class="fas fa-envelope"></i>
                        <input type="email" name="email" class="form-control" required>
                    </div>
                </div>

                <div class="col-md-6 form-group">
                    <label>Usuario</label>
                    <div class="input-group-custom">
                        <i class="fas fa-user-circle"></i>
                        <input type="text" name="username" class="form-control" required>
                    </div>
                </div>

                <div class="col-md-6 form-group">
                    <label>Contraseña</label>
                    <div class="input-group-custom">
                        <i class="fas fa-lock"></i>
                        <input type="password" name="password" class="form-control" required>
                    </div>
                </div>

                <div class="col-md-6 form-group">
                    <label>Fecha Nacimiento</label>
                    <input type="date" name="fechaNacimiento" class="form-control" required>
                </div>

                <div class="col-md-6 form-group">
                    <label>Sexo</label>
                    <select name="sexo" class="form-select" required>
                        <option value="">Seleccione</option>
                        <option value="M">Masculino</option>
                        <option value="F">Femenino</option>
                        <option value="O">Otro</option>
                    </select>
                </div>

                <div class="col-md-12 form-group">
                    <label>Dirección</label>
                    <div class="input-group-custom">
                        <i class="fas fa-map-marker-alt"></i>
                        <input type="text" name="direccion" class="form-control" required>
                    </div>
                </div>

            </div>

            <button type="submit" class="btn btn-login">
                REGISTRARSE
            </button>

            <div class="text-center">
                <a href="Login.jsp" class="volver">
                    Ya tengo cuenta
                </a>
            </div>

        </form>

    </div>
</div>

</body>
</html>