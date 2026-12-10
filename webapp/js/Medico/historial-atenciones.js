const CTX = window.APP.ctx;

const ID_USUARIO = window.APP.idUsuario || 0;

let miIdMedico = null;
let todos = [];

$(document).ready(function() {
    cargarMedicoLogueado();
});

function cargarMedicoLogueado() {
    $.ajax({
        url: CTX + "/MedicoServlet",
        type: "GET",
        dataType: "json",
        data: {
            accion: "listar"
        },
        success: function(medicos) {
            const medico = (medicos || []).find(function(m) {
                return Number(m.idUsuario) === Number(ID_USUARIO);
            });

            if (!medico) {
                mostrarVacio("No se encontró tu perfil de médico");
                return;
            }

            miIdMedico = medico.idMedico;
            cargarHistoriales();
        },
        error: function(xhr) {
            alertify.error("Error cargando médico: " + xhr.status);
            mostrarVacio("Error cargando médico");
        }
    });
}

function cargarHistoriales() {
    $.when(
        $.ajax({
            url: CTX + "/HistorialServlet",
            type: "GET",
            dataType: "json",
            data: {
                accion: "listar"
            }
        }),
        $.ajax({
            url: CTX + "/CitaServlet",
            type: "GET",
            dataType: "json",
            data: {
                accion: "listar"
            }
        })
    ).done(function(histResp, citaResp) {
        const historiales = histResp[0] || [];
        const citas = citaResp[0] || [];

        todos = [];

        historiales.forEach(function(h) {
            const cita = citas.find(function(c) {
                return Number(c.idCita) === Number(h.idCita);
            });

            if (!cita) {
                return;
            }

            if (Number(cita.idMedico) !== Number(miIdMedico)) {
                return;
            }

            todos.push({
                idHistorial: h.idHistorial,
                idCita: h.idCita,
                estado: h.estado,
                diagnostico: h.diagnostico,
                tratamiento: h.tratamiento,
                observaciones: h.observaciones,

                idPaciente: cita.idPaciente,
                paciente: cita.paciente,
                fecha: cita.fecha,
                horaInicio: cita.horaInicio,
                horaFin: cita.horaFin,
                motivo: cita.motivo
            });
        });

        render(todos);

    }).fail(function() {
        alertify.error("Error cargando historial de atenciones");
        mostrarVacio("Error cargando historial de atenciones");
    });
}

function render(data) {
    if (!data || data.length === 0) {
        mostrarVacio("Sin historiales registrados");
        return;
    }

    let html = "";

    data.forEach(function(h) {
        html += '<div class="hist-card">';

        html += '<h3><i class="fas fa-user"></i> ' + valor(h.paciente, "Paciente") + '</h3>';

        html += '<div class="fecha">';
        html += '<i class="fas fa-calendar"></i> ' + valor(h.fecha, "-");
        html += ' &nbsp;|&nbsp; ';
        html += '<i class="fas fa-clock"></i> ' + valor(h.horaInicio, "-") + ' - ' + valor(h.horaFin, "-");
        html += ' &nbsp;|&nbsp; Cita #' + valor(h.idCita, "-");
        html += '</div>';

        html += '<div class="hist-field">';
        html += '<label>Motivo de la cita</label>';
        html += '<p>' + valor(h.motivo, "-") + '</p>';
        html += '</div>';

        html += '<div class="hist-field">';
        html += '<label>Diagnóstico</label>';
        html += '<p>' + valor(h.diagnostico, "-") + '</p>';
        html += '</div>';

        html += '<div class="hist-field">';
        html += '<label>Tratamiento</label>';
        html += '<p>' + valor(h.tratamiento, "-") + '</p>';
        html += '</div>';

        if (h.observaciones) {
            html += '<div class="hist-field">';
            html += '<label>Observaciones</label>';
            html += '<p>' + valor(h.observaciones, "-") + '</p>';
            html += '</div>';
        }

        html += '</div>';
    });

    $("#histContainer").html(html);
}

function filtrar() {
    const q = $("#buscador").val().toLowerCase();

    const filtrados = todos.filter(function(h) {
        return (
            valor(h.paciente, "").toLowerCase().includes(q) ||
            valor(h.fecha, "").toLowerCase().includes(q) ||
            valor(h.motivo, "").toLowerCase().includes(q) ||
            valor(h.diagnostico, "").toLowerCase().includes(q) ||
            valor(h.tratamiento, "").toLowerCase().includes(q) ||
            valor(h.observaciones, "").toLowerCase().includes(q)
        );
    });

    render(filtrados);
}

function mostrarVacio(mensaje) {
    $("#histContainer").html(
        '<div class="empty-state">' +
            '<i class="fas fa-file-medical-alt"></i>' +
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