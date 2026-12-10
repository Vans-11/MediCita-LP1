const CTX = window.APP.ctx;

let todasCitas = [];

$(document).ready(function() {
    cargarCitas();
});

function cargarCitas() {
    $.ajax({
        url: CTX + "/CitaServlet",
        type: "GET",
        dataType: "json",
        data: {
            accion: "listar"
        },
        success: function(data) {
            todasCitas = (data || []).filter(function(c) {
                return c.estado === "RESERVA";
            });

            renderCitas(todasCitas);
        },
        error: function(xhr) {
            alertify.error("Error cargando citas: " + xhr.status);
            $("#citasContainer").html(
                '<div class="empty-state">' +
                    '<i class="fas fa-exclamation-triangle"></i>' +
                    'Error cargando citas pendientes' +
                '</div>'
            );
        }
    });
}

function renderCitas(data) {
    if (!data || data.length === 0) {
        $("#citasContainer").html(
            '<div class="empty-state">' +
                '<i class="fas fa-calendar-check"></i>' +
                'No tienes citas pendientes' +
            '</div>'
        );
        return;
    }

    let html = "";

    data.forEach(function(c) {
        html += '<div class="cita-card">';

        html += '<div class="cita-top">';
        html += '<div class="cita-paciente">';
        html += '<i class="fas fa-user"></i> ' + valor(c.paciente, "Paciente");
        html += '</div>';
        html += '<span class="badge-reserva">RESERVA</span>';
        html += '</div>';

        html += '<div class="cita-info">';
        html += '<span><i class="fas fa-user-md"></i> Dr. ' + valor(c.medico, "-") + '</span>';
        html += '<span><i class="fas fa-calendar"></i> ' + valor(c.fecha, "-") + '</span>';
        html += '<span><i class="fas fa-clock"></i> ' + valor(c.horaInicio, "-") + ' - ' + valor(c.horaFin, "-") + '</span>';
        html += '<span><i class="fas fa-notes-medical"></i> ' + valor(c.motivo, "-") + '</span>';
        html += '</div>';

        html += '<button class="btn-atender" onclick="abrirAtender(' + c.idCita + ')">';
        html += '<i class="fas fa-stethoscope"></i> Atender Paciente';
        html += '</button>';

        html += '</div>';
    });

    $("#citasContainer").html(html);
}

function valor(v, reemplazo) {
    if (v === null || v === undefined || v === "" || v === false || v === "false") {
        return reemplazo;
    }
    return v;
}

function filtrar() {
    const q = $("#buscador").val().toLowerCase();

    const filtradas = todasCitas.filter(function(c) {
        return (
            valor(c.paciente, "").toLowerCase().includes(q) ||
            valor(c.medico, "").toLowerCase().includes(q) ||
            valor(c.fecha, "").toLowerCase().includes(q) ||
            valor(c.motivo, "").toLowerCase().includes(q)
        );
    });

    renderCitas(filtradas);
}

function abrirAtender(id) {
    $("#atenderId").val(id);
    $("#atenderDiag").val("");
    $("#atenderTrat").val("");
    $("#atenderObs").val("");
    $("#modalAtender").css("display", "flex");
}

function cerrarModal() {
    $("#modalAtender").hide();
}

function registrarAtencion() {
    const idCita = parseInt($("#atenderId").val());
    const diag = $("#atenderDiag").val().trim();
    const trat = $("#atenderTrat").val().trim();
    const obs = $("#atenderObs").val().trim();

    if (!diag || !trat) {
        alertify.error("Completa diagnóstico y tratamiento");
        return;
    }

    $.ajax({
        url: CTX + "/CitaServlet?accion=actualizar",
        type: "POST",
        contentType: "application/json",
        dataType: "json",
        data: JSON.stringify({
            idCita: idCita,
            estado: "ATENDIDA",
            motivo: diag
        }),
        success: function(r) {
            if (r.ok === true) {
                guardarHistorial(idCita, diag, trat, obs);
            } else {
                alertify.error("No se pudo actualizar la cita");
            }
        },
        error: function(xhr) {
            alertify.error("Error actualizando cita: " + xhr.status);
        }
    });
}

function guardarHistorial(idCita, diag, trat, obs) {
    $.ajax({
        url: CTX + "/HistorialServlet?accion=guardar",
        type: "POST",
        contentType: "application/json",
        dataType: "json",
        data: JSON.stringify({
            idCita: idCita,
            diagnostico: diag,
            tratamiento: trat,
            observaciones: obs
        }),
        success: function(r) {
            if (r.ok === true) {
                alertify.success("Atención registrada");
                cerrarModal();
                cargarCitas();
            } else {
                alertify.error("La cita fue atendida, pero no se pudo guardar el historial");
            }
        },
        error: function(xhr) {
            alertify.error("Error guardando historial: " + xhr.status);
        }
    });
}