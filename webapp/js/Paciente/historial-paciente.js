const CTX = window.APP.ctx;
const ID_USUARIO = window.APP.idUsuario || 0;

let miIdPaciente = null;
let misCitas = [];
let historiales = [];

$(document).ready(function() {
    cargarPaciente();
});

function cargarPaciente() {
    $.ajax({
        url: CTX + "/PacientesServlet",
        type: "GET",
        dataType: "json",
        data: {
            accion: "listar"
        },
        success: function(pacs) {
            const paciente = (pacs || []).find(function(p) {
                return Number(p.idUsuario) === Number(ID_USUARIO);
            });

            if (!paciente) {
                mostrarVacio("No se encontró tu perfil de paciente");
                return;
            }

            miIdPaciente = paciente.idPaciente;
            cargarCitas();
        },
        error: function(xhr) {
            alertify.error("Error cargando paciente: " + xhr.status);
            mostrarVacio("Error cargando paciente");
        }
    });
}

function cargarCitas() {
    $.ajax({
        url: CTX + "/CitaServlet",
        type: "GET",
        dataType: "json",
        data: {
            accion: "listar"
        },
        success: function(data) {
            misCitas = (data || []).filter(function(c) {
                return Number(c.idPaciente) === Number(miIdPaciente);
            });

            cargarHistoriales();
        },
        error: function(xhr) {
            alertify.error("Error cargando citas: " + xhr.status);
            mostrarVacio("Error cargando citas");
        }
    });
}

function cargarHistoriales() {
    $.ajax({
        url: CTX + "/HistorialServlet",
        type: "GET",
        dataType: "json",
        data: {
            accion: "listar"
        },
        success: function(data) {
            historiales = data || [];
            renderHistorial();
        },
        error: function(xhr) {
            alertify.error("Error cargando historial: " + xhr.status);
            mostrarVacio("Error cargando historial");
        }
    });
}

function renderHistorial() {
    let html = "";

    misCitas.forEach(function(cita) {
        const hist = historiales.find(function(h) {
            return Number(h.idCita) === Number(cita.idCita);
        });

        if (!hist) {
            return;
        }

        html += '<div class="hist-card">';

        html += '<h3><i class="fas fa-user-md"></i> Dr. ' + valor(cita.medico, "-") + '</h3>';

        html += '<div class="meta">';
        html += '<i class="fas fa-calendar"></i> ' + valor(cita.fecha, "-");
        html += ' &nbsp;|&nbsp; ';
        html += '<i class="fas fa-clock"></i> ' + valor(cita.horaInicio, "-") + ' - ' + valor(cita.horaFin, "-");
        html += '</div>';

        html += '<div class="hist-field">';
        html += '<label>Estado</label>';
        html += '<p>' + valor(hist.estado, "ATENDIDA") + '</p>';
        html += '</div>';

        html += '<div class="hist-field">';
        html += '<label>Motivo de la cita</label>';
        html += '<p>' + valor(cita.motivo, "-") + '</p>';
        html += '</div>';

        html += '<div class="hist-field">';
        html += '<label>Diagnóstico</label>';
        html += '<p>' + valor(hist.diagnostico, "-") + '</p>';
        html += '</div>';

        html += '<div class="hist-field">';
        html += '<label>Tratamiento</label>';
        html += '<p>' + valor(hist.tratamiento, "-") + '</p>';
        html += '</div>';

        html += '<div class="hist-field">';
        html += '<label>Observaciones</label>';
        html += '<p>' + valor(hist.observaciones, "-") + '</p>';
        html += '</div>';

        html += '</div>';
    });

    if (html === "") {
        mostrarVacio("Aún no tienes historial médico registrado");
        return;
    }

    $("#histContainer").html(html);
}

function mostrarVacio(mensaje) {
    $("#histContainer").html(
        '<div class="empty-state">' +
            '<i class="fas fa-file-medical-alt"></i><br>' +
            mensaje +
        '</div>'
    );
}

function valor(v, reemplazo) {
    if (v === null || v === undefined || v === "" || v === false || v === "false") {
        return reemplazo;
    }
    return v;
}