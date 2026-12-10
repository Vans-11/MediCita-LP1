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
            cargarPacientesAtendidos();
        },
        error: function(xhr) {
            alertify.error("Error cargando médico: " + xhr.status);
            mostrarVacio("Error cargando médico");
        }
    });
}

function cargarPacientesAtendidos() {
    $.when(
        $.ajax({
            url: CTX + "/CitaServlet",
            type: "GET",
            dataType: "json",
            data: {
                accion: "listar"
            }
        }),
        $.ajax({
            url: CTX + "/HistorialServlet",
            type: "GET",
            dataType: "json",
            data: {
                accion: "listar"
            }
        })
    ).done(function(citasResp, histResp) {
        const citas = citasResp[0] || [];
        const historiales = histResp[0] || [];

        const citasAtendidasDelMedico = citas.filter(function(c) {
            return c.estado === "ATENDIDA" &&
                   Number(c.idMedico) === Number(miIdMedico);
        });

        todos = [];

        citasAtendidasDelMedico.forEach(function(c) {
            const h = historiales.find(function(hist) {
                return Number(hist.idCita) === Number(c.idCita);
            });

            if (!h) {
                return;
            }

            const yaExiste = todos.some(function(p) {
                return Number(p.idPaciente) === Number(c.idPaciente);
            });

            if (!yaExiste) {
                todos.push({
                    idPaciente: c.idPaciente,
                    paciente: c.paciente,
                    fecha: c.fecha,
                    motivo: c.motivo,
                    diagnostico: h.diagnostico
                });
            }
        });

        render(todos);

    }).fail(function(xhr) {
        alertify.error("Error cargando pacientes atendidos");
        mostrarVacio("Error cargando pacientes atendidos");
    });
}

function render(data) {
    if (!data || data.length === 0) {
        mostrarVacio("Sin pacientes atendidos");
        return;
    }

    let html = "";

    data.forEach(function(p, i) {
        html += "<tr>";
        html += "<td>" + (i + 1) + "</td>";
        html += "<td>" + valor(p.paciente, "-") + "</td>";
        html += "<td>" + valor(p.fecha, "-") + "</td>";
        html += "<td>" + valor(p.motivo, "-") + "</td>";
        html += "<td>" + valor(p.diagnostico, "-") + "</td>";
        html += "</tr>";
    });

    $("#tablaP").html(html);
}

function filtrar() {
    const q = $("#buscador").val().toLowerCase();

    const filtrados = todos.filter(function(p) {
        return (
            valor(p.paciente, "").toLowerCase().includes(q) ||
            valor(p.fecha, "").toLowerCase().includes(q) ||
            valor(p.motivo, "").toLowerCase().includes(q) ||
            valor(p.diagnostico, "").toLowerCase().includes(q)
        );
    });

    render(filtrados);
}

function mostrarVacio(mensaje) {
    $("#tablaP").html(
        '<tr>' +
            '<td colspan="5" style="text-align:center;padding:2rem;color:#64748b;">' +
                mensaje +
            '</td>' +
        '</tr>'
    );
}

function valor(v, reemplazo) {
    if (v === null || v === undefined || v === "" || v === false || v === "false") {
        return reemplazo;
    }
    return v;
}