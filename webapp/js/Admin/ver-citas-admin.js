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
            todasCitas = data || [];
            actualizarContadores();
            renderTabla(todasCitas);
        },
        error: function(xhr) {
            alertify.error("Error cargando citas: " + xhr.status);
            mostrarVacio("Error cargando citas");
        }
    });
}

function actualizarContadores() {
    $("#cntReserva").text(todasCitas.filter(function(c) {
        return c.estado === "RESERVA";
    }).length);

    $("#cntAtendida").text(todasCitas.filter(function(c) {
        return c.estado === "ATENDIDA";
    }).length);

    $("#cntCancelada").text(todasCitas.filter(function(c) {
        return c.estado === "CANCELADA";
    }).length);
}

function renderTabla(data) {
    if (!data || data.length === 0) {
        mostrarVacio("No hay citas registradas");
        return;
    }

    let html = "";

    data.forEach(function(c, i) {
        const estado = valor(c.estado, "RESERVA");

        html += "<tr>";
        html += "<td>" + (i + 1) + "</td>";
        html += "<td>" + valor(c.paciente, "-") + "</td>";
        html += "<td>Dr. " + valor(c.medico, "-") + "</td>";
        html += "<td>" + valor(c.fecha, "-") + "</td>";
        html += "<td>" + valor(c.horaInicio, "-") + " - " + valor(c.horaFin, "-") + "</td>";
        html += "<td>" + valor(c.motivo, "-") + "</td>";
        html += "<td><span class='badge badge-" + estado + "'>" + mostrarEstado(estado) + "</span></td>";

        html += "<td>";
        if (estado === "RESERVA") {
            html += "<button class='btn-sm btn-cancel-cita' onclick='cancelarCita(" + c.idCita + ")'>";
            html += "<i class='fas fa-times'></i> Cancelar";
            html += "</button>";
        } else if (estado === "ATENDIDA") {
            html += "<span style='color:#065f46;font-weight:600;font-size:.8rem;'>Atención registrada</span>";
        } else if (estado === "CANCELADA") {
            html += "<span style='color:#991b1b;font-weight:600;font-size:.8rem;'>Cita cancelada</span>";
        } else {
            html += "<span style='color:#64748b;font-size:.8rem;'>Sin acción</span>";
        }
        html += "</td>";

        html += "</tr>";
    });

    $("#tablaCitas").html(html);
}

function filtrar() {
    const q = $("#buscador").val().toLowerCase();
    const est = $("#filtroEstado").val();

    const filtradas = todasCitas.filter(function(c) {
        const texto = JSON.stringify(c).toLowerCase();
        const coincideEstado = !est || c.estado === est;
        const coincideTexto = !q || texto.includes(q);

        return coincideEstado && coincideTexto;
    });

    renderTabla(filtradas);
}

function cancelarCita(id) {
    alertify.confirm(
        "Confirmar",
        "¿Cancelar esta cita?",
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
                        cargarCitas();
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

function mostrarVacio(mensaje) {
    $("#tablaCitas").html(
        "<tr>" +
            "<td colspan='8' style='text-align:center;padding:2rem;color:#64748b;'>" +
                mensaje +
            "</td>" +
        "</tr>"
    );
}

function mostrarEstado(estado) {
    if (estado === "RESERVA") {
        return "PENDIENTE";
    }

    return valor(estado, "-");
}

function valor(v, reemplazo) {
    if (v === null || v === undefined || v === "" || v === false || v === "false") {
        return reemplazo;
    }

    return v;
}