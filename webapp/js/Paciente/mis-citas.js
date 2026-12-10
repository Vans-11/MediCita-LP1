const CTX = window.APP.ctx;
const ID_USUARIO = window.APP.idUsuario || 0;

let todasCitas = [];
let miIdPaciente = null;

$(document).ready(function() {
    cargarPacienteYCitas();
});

function cargarPacienteYCitas() {
    $.get(CTX + "/PacientesServlet?accion=listar", function(pacs) {

        const paciente = (pacs || []).find(function(p) {
            return Number(p.idUsuario) === Number(ID_USUARIO);
        });

        if (!paciente) {
            $("#citasGrid").html(
                '<div class="empty-state">' +
                    '<i class="fas fa-user-times"></i><br>' +
                    'No se encontró tu perfil de paciente' +
                '</div>'
            );
            return;
        }

        miIdPaciente = paciente.idPaciente;
        cargarCitas();

    }).fail(function(xhr) {
        alertify.error("Error cargando paciente: " + xhr.status);
        $("#citasGrid").html(
            '<div class="empty-state">' +
                '<i class="fas fa-exclamation-triangle"></i><br>' +
                'Error cargando paciente' +
            '</div>'
        );
    });
}

function cargarCitas() {
    $.get(CTX + "/CitaServlet?accion=listar", function(data) {

        todasCitas = (data || []).filter(function(c) {
            return Number(c.idPaciente) === Number(miIdPaciente);
        });

        filtrar();

    }).fail(function(xhr) {
        alertify.error("Error cargando citas: " + xhr.status);
        $("#citasGrid").html(
            '<div class="empty-state">' +
                '<i class="fas fa-exclamation-triangle"></i><br>' +
                'Error cargando citas' +
            '</div>'
        );
    });
}

function filtrar() {
    const estado = $("#filtroEstado").val();

    const filtradas = estado
        ? todasCitas.filter(function(c) {
            return c.estado === estado;
        })
        : todasCitas;

    if (!filtradas.length) {
        $("#citasGrid").html(
            '<div class="empty-state">' +
                '<i class="fas fa-calendar-times"></i><br>' +
                'No tienes citas' + (estado ? ' con ese estado' : '') +
            '</div>'
        );
        return;
    }

    let html = "";

    filtradas.forEach(function(c) {
        const estadoReal = c.estado || "RESERVA";
        const estadoTexto = mostrarEstado(estadoReal);

        html += '<div class="cita-card ' + estadoReal + '">';

        html += '<div class="cita-top">';
        html += '<div class="cita-medico">';
        html += '<i class="fas fa-user-md"></i> Dr. ' + (c.medico || '-');
        html += '</div>';
        html += '<span class="badge badge-' + estadoReal + '">' + estadoTexto + '</span>';
        html += '</div>';

        html += '<div class="cita-info">';
        html += '<span><i class="fas fa-calendar"></i> ' + (c.fecha || '-') + '</span>';
        html += '<span><i class="fas fa-clock"></i> ' + (c.horaInicio || '-') + ' - ' + (c.horaFin || '-') + '</span>';
        html += '<span><i class="fas fa-notes-medical"></i> ' + (c.motivo || '-') + '</span>';
        html += '</div>';

        if (estadoReal === "RESERVA") {
            html += '<button class="btn-cancelar" onclick="cancelar(' + c.idCita + ')">';
            html += '<i class="fas fa-times"></i> Cancelar cita';
            html += '</button>';
        }

        html += '</div>';
    });

    $("#citasGrid").html(html);
}

function mostrarEstado(estado) {
    if (estado === "RESERVA") {
        return "PENDIENTE";
    }

    return estado;
}

function cancelar(id) {
    alertify.confirm(
        "Cancelar cita",
        "¿Deseas cancelar esta cita?",
        function() {
            $.ajax({
                url: CTX + "/CitaServlet?accion=cancelar",
                type: "POST",
                contentType: "application/json",
                dataType: "json",
                data: JSON.stringify({
                    idCita: id
                }),
                success: function(r) {
                    if (r.ok === true) {
                        alertify.success("Cita cancelada");

                        todasCitas = todasCitas.map(function(c) {
                            if (Number(c.idCita) === Number(id)) {
                                c.estado = "CANCELADA";
                            }
                            return c;
                        });

                        filtrar();
                    } else {
                        alertify.error("No se pudo cancelar");
                    }
                },
                error: function(xhr) {
                    alertify.error("Error al cancelar: " + xhr.status);
                }
            });
        },
        null
    );
}