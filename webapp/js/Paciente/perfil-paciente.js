const CTX = window.APP.ctx;
const ID = window.APP.idUsuario || 0;
let idPaciente = null;

$(document).ready(function() {
    cargarUsuario();
    cargarPaciente();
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
            }
        },
        error: function(xhr) {
            alertify.error("Error cargando usuario: " + xhr.status);
        }
    });
}

function cargarPaciente() {
    $.ajax({
        url: CTX + "/PacientesServlet",
        type: "GET",
        dataType: "json",
        data: {
            accion: "listar"
        },
        success: function(pacs) {
            const p = (pacs || []).find(function(item) {
                return Number(item.idUsuario) === Number(ID);
            });

            if (p) {
                idPaciente = p.idPaciente;
                cargarDetallePaciente(idPaciente);
            }
        },
        error: function(xhr) {
            alertify.error("Error cargando paciente: " + xhr.status);
        }
    });
}

function cargarDetallePaciente(id) {
    $.ajax({
        url: CTX + "/PacientesServlet",
        type: "GET",
        dataType: "json",
        data: {
            accion: "buscarPorId",
            id: id
        },
        success: function(p) {
            if (p) {
                $("#pDireccion").val(p.direccion || "");
                $("#pFechaN").val(p.fechaNacimiento || "");
                if (p.sexo) {
                    $("#pSexo").val(p.sexo);
                }
            }
        },
        error: function(xhr) {
            alertify.error("Error cargando detalle de paciente: " + xhr.status);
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
                const inicial = nombre.charAt(0).toUpperCase();

                $(".sb-name").text(nombreCompleto);
                $(".profile-info h2").text(nombreCompleto);
                $(".sb-avatar").text(inicial);
                $(".profile-avatar").text(inicial);

            } else {
                alertify.error("No se pudo actualizar el perfil");
            }
        },
        error: function(xhr) {
            alertify.error("Error al actualizar perfil: " + xhr.status);
        }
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