<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>MediCita - Iniciar Sesión</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/css/alertify.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/css/themes/default.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
    
</head>

<body>

<div class="login-container">
    <div class="login-header">
        <h1><i class="fas fa-hospital"></i> MediCita</h1>
        <p>Sistema de Gestión Médica</p>
    </div>

    <div class="login-body">
        <form id="loginForm" method="POST" action="LoginServlet">

            <div class="form-group">
                <label for="usuario">Usuario</label>
                <div class="input-group-custom">
                    <i class="fas fa-user"></i>
                    <input type="text" id="usuario" name="usuario" class="form-control"
                           placeholder="Ingrese su usuario" required>
                </div>
            </div>

            <div class="form-group">
                <label for="password">Contraseña</label>
                <div class="input-group-custom">
                    <i class="fas fa-lock"></i>
                    <input type="password" id="password" name="password" class="form-control"
                           placeholder="Ingrese su contraseña" required>
                </div>
            </div>

            <button type="button" id="btnLogin" class="btn btn-login">
                <span class="spinner-border spinner-border-sm"></span>
                INICIAR SESIÓN
            </button>
			
			<div style="text-align:center; margin-top:18px;">
			    <span style="color:#666;">¿No tienes cuenta?</span><br>
			
			    <a href="RegistroPaciente.jsp"
			       style="
			       display:inline-block;
			       margin-top:10px;
			       text-decoration:none;
			       background:#28a745;
			       color:white;
			       padding:10px 20px;
			       border-radius:8px;
			       font-weight:bold;
			       ">
			       REGISTRARSE
			    </a>
			</div>
			
        </form>
    </div>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/alertify.min.js"></script>

<script>
$(document).ready(function(){

    $("#loginForm").on("submit", function(e){
        e.preventDefault();
    });

    $("#btnLogin").on("click", function(){

        const usuario = $("#usuario").val().trim();
        const password = $("#password").val().trim();

        if(!usuario){
            alertify.error("Ingrese su usuario");
            $("#usuario").focus();
            return;
        }

        if(!password){
            alertify.error("Ingrese su contraseña");
            $("#password").focus();
            return;
        }

        const $btn = $("#btnLogin");
        $btn.addClass("loading").prop("disabled", true);

        $.ajax({
            url: "LoginServlet",
            type: "POST",
            dataType: "json",
            data: {
                usuario: usuario,
                password: password
            },
            success: function(response){
                if(response.ingreso === 1){
                    alertify.success("Inicio de sesión exitoso");

                    setTimeout(function(){
                        window.location.href = response.redirect;
                    }, 800);
                } else {
                    alertify.error("Usuario o contraseña incorrectos");
                    $btn.removeClass("loading").prop("disabled", false);
                }
            },
            error: function(xhr){
                $btn.removeClass("loading").prop("disabled", false);

                if(xhr.status === 401){
                    alertify.error("Usuario o contraseña incorrectos");
                } else {
                    alertify.error("Error al iniciar sesión");
                }

                $("#password").val("").focus();
            }
        });
    });

    $("#loginForm").on("keypress", function(e){
        if(e.which === 13){
            e.preventDefault();
            $("#btnLogin").click();
        }
    });

});
</script>

</body>
</html>