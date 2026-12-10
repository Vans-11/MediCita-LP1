const CTX = window.APP.ctx;
const ID = window.APP.idUsuario || 0;

$(document).ready(function() {
    cargarUsuario();
    cargarMedico();
});

function cargarUsuario() {
    $.ajax({
        url: CTX + "/UsuarioServlet",
        type: "GET",
        dataType: "json",
        data: {
            accion: "buscarPorId",
            id: ID
        },
        success: function(u) {
            if (u) {
                $("#pNombre").val(u.nombre || "");
                $("#pApellido").val(u.apellido || "");
                $("#pEmail").val(u.email || "");
                $("#pTelefono").val(u.telefono || "");
                $("#pDni").val(u.dni || "");
                $("#bannerNombre").text("Dr. " + (u.nombre || "") + " " + (u.apellido || ""));
            }
        },
        error: function(xhr) {
            alertify.error("Error cargando usuario: " + xhr.status);
        }
    });
}

function cargarMedico() {
    $.ajax({
        url: CTX + "/MedicoServlet",
        type: "GET",
        dataType: "json",
        data: {
            accion: "listar"
        },
        success: function(data) {
            const m = (data || []).find(function(item) {
                return Number(item.idUsuario) === Number(ID);
            });

            if (m) {
                $("#pCmp").val(m.cmp || "");
                $("#bannerEsp").text(m.especialidad || "Médico");
            } else {
                $("#bannerEsp").text("Médico");
            }
        },
        error: function(xhr) {
            alertify.error("Error cargando datos del médico: " + xhr.status);
            $("#bannerEsp").text("Médico");
        }
    });
}

function guardar() {
    const nombre = $("#pNombre").val().trim();
    const apellido = $("#pApellido").val().trim();
    const email = $("#pEmail").val().trim();
    const telefono = $("#pTelefono").val().trim();

    if (!nombre || !apellido || !email || !telefono) {
        alertify.warning("Completa nombre, apellido, email y teléfono");
        return;
    }

    $.ajax({
        url: CTX + "/UsuarioServlet?accion=actualizar",
        type: "POST",
        dataType: "json",
        data: {
            idUsuario: ID,
            nombre: nombre,
            apellido: apellido,
            email: email,
            telefono: telefono
        },
		success: function(r) {
		    if (r.ok === true) {
		        alertify.success("Perfil actualizado");

		        const nombreCompleto = nombre + " " + apellido;
		        const nombreMedico = "Dr. " + nombreCompleto;
		        const inicial = nombre.charAt(0).toUpperCase();

		        $("#bannerNombre").text(nombreMedico);
		        $(".sb-name").text(nombreMedico);
		        $(".profile-info h2").text(nombreMedico);
		        $(".sb-avatar").text(inicial);
		        $(".profile-avatar").text(inicial);

		    } else {
		        alertify.error("No se pudo actualizar el perfil");
		    }
		},
    });
}

function mostrarPasswordBox() {
    $("#passwordBox").slideToggle(200);
}

function actualizarPassword() {
    const password = $("#newPassword").val().trim();
    const confirmar = $("#confirmPassword").val().trim();

    if (!password || !confirmar) {
        alertify.warning("Completa ambos campos de contraseña");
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
            idUsuario: ID,
            password: password
        },
        success: function(r) {
            if (r.ok === true) {
                alertify.success("Contraseña actualizada correctamente");
                $("#newPassword").val("");
                $("#confirmPassword").val("");
                $("#passwordBox").slideUp(200);
            } else {
                alertify.error("No se pudo actualizar la contraseña");
            }
        },
        error: function(xhr) {
            alertify.error("Error al actualizar contraseña: " + xhr.status);
        }
    });
}