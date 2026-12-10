const CTX = window.APP.ctx;
const ID_USUARIO = window.APP.idUsuario || 0;

$(document).ready(function() {
    cargarContadores();
});

function cargarContadores() {
    $.get(CTX + "/PacientesServlet?accion=listar", function(data) {
        $("#totalPacientes").text((data || []).length);
    }).fail(function() {
        $("#totalPacientes").text("0");
    });

    $.get(CTX + "/MedicoServlet?accion=listar", function(data) {
        $("#totalMedicos").text((data || []).length);
    }).fail(function() {
        $("#totalMedicos").text("0");
    });

    $.get(CTX + "/CitaServlet?accion=listar", function(data) {
        $("#totalCitas").text((data || []).length);
    }).fail(function() {
        $("#totalCitas").text("0");
    });

    $.get(CTX + "/EspecialidadServlet?accion=listar", function(data) {
        $("#totalEspecialidades").text((data || []).length);
    }).fail(function() {
        $("#totalEspecialidades").text("0");
    });
}

function mostrarPasswordAdmin() {
    $("#passwordPanel").slideDown(200);
    $("#adminNewPassword").focus();
}

function ocultarPasswordAdmin() {
    $("#adminNewPassword").val("");
    $("#adminConfirmPassword").val("");
    $("#passwordPanel").slideUp(200);
}

function actualizarPasswordAdmin() {
    const password = $("#adminNewPassword").val().trim();
    const confirmar = $("#adminConfirmPassword").val().trim();

    if (!ID_USUARIO || ID_USUARIO === 0) {
        alertify.error("No se encontró el usuario de sesión");
        return;
    }

    if (!password || !confirmar) {
        alertify.warning("Completa ambos campos");
        return;
    }

    if (password.length < 6) {
        alertify.warning("La contraseña debe tener al menos 6 caracteres");
        return;
    }

    if (password !== confirmar) {
        alertify.error("Las contraseñas no coinciden");
        return;
    }

    $.ajax({
        url: CTX + "/UsuarioServlet?accion=actualizarpassword",
        type: "POST",
        dataType: "json",
        data: {
            idUsuario: ID_USUARIO,
            password: password
        },
        success: function(r) {
            if (r.ok === true) {
                alertify.success("Contraseña actualizada correctamente");
                ocultarPasswordAdmin();
            } else {
                alertify.error("No se pudo actualizar la contraseña");
            }
        },
        error: function(xhr) {
            alertify.error("Error al actualizar contraseña: " + xhr.status);
        }
    });
}