const CTX = window.APP.ctx;
const ID_USUARIO = window.APP.idUsuario || 0;

let todas = [];
let miIdMedico = null;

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
            cargar();
        },
        error: function(xhr) {
            alertify.error("Error cargando médico: " + xhr.status);
            mostrarVacio("Error cargando médico");
        }
    });
}

function cargar() {
    $.ajax({
        url: CTX + "/CitaServlet",
        type: "GET",
        dataType: "json",
        data: {
            accion: "listar"
        },
        success: function(data) {
            todas = (data || []).filter(function(c) {
                return Number(c.idMedico) === Number(miIdMedico);
            });
            filtrar();
        },
        error: function(xhr) {
            alertify.error("Error cargando citas: " + xhr.status);
            mostrarVacio("Error cargando citas");
        }
    });
}

function filtrar() {
    const q = $("#buscador").val().toLowerCase();
    const est = $("#filtroEstado").val();

    const filtrada = todas.filter(function(c) {
        const coincideEstado = !est || c.estado === est;
        const texto = (
            valor(c.paciente, "") + " " +
            valor(c.fecha, "") + " " +
            valor(c.horaInicio, "") + " " +
            valor(c.horaFin, "") + " " +
            valor(c.motivo, "") + " " +
            valor(c.estado, "")
        ).toLowerCase();

        return coincideEstado && (!q || texto.includes(q));
    });

    renderCitas(filtrada);
}

function renderCitas(data) {
    if (!data || data.length === 0) {
        mostrarVacio("No hay citas");
        return;
    }

    let html = "";

    data.forEach(function(c, i) {
        const estado = valor(c.estado, "RESERVA");

        html += "<tr>";
        html += "<td>" + (i + 1) + "</td>";
        html += "<td>" + valor(c.paciente, "-") + "</td>";
        html += "<td>" + valor(c.fecha, "-") + "</td>";
        html += "<td>" + valor(c.horaInicio, "-") + " - " + valor(c.horaFin, "-") + "</td>";
        html += "<td>" + valor(c.motivo, "-") + "</td>";
        html += "<td><span class='badge badge-" + estado + "'>" + mostrarEstado(estado) + "</span></td>";
        html += "<td>";

        if (estado === "RESERVA") {
            html += "<button class='btn-sm btn-atender' onclick='cambiarEstado(" + c.idCita + ",\"ATENDIDA\")'>";
            html += "<i class='fas fa-check'></i> Marcar atendida";
            html += "</button>";
            html += "<button class='btn-sm btn-cancelar' onclick='cambiarEstado(" + c.idCita + ",\"CANCELADA\")'>";
            html += "<i class='fas fa-times'></i> Cancelar";
            html += "</button>";
        } else if (estado === "ATENDIDA") {
            html += "<span class='estado-info atendida-info'>";
            html += "<i class='fas fa-check-circle'></i> Atención registrada";
            html += "</span>";
        } else if (estado === "CANCELADA") {
            html += "<span class='estado-info cancelada-info'>";
            html += "<i class='fas fa-ban'></i> Cita cancelada";
            html += "</span>";
        } else {
            html += "<span class='estado-info'>";
            html += "<i class='fas fa-lock'></i> Sin cambios";
            html += "</span>";
        }

        html += "</td>";
        html += "</tr>";
    });

    $("#tablaCitas").html(html);
}

function cambiarEstado(id, estado) {
    const cita = todas.find(function(c) {
        return Number(c.idCita) === Number(id);
    });

    if (!cita) {
        alertify.error("No se encontró la cita");
        return;
    }

    const mensaje = estado === "ATENDIDA"
        ? "¿Marcar esta cita como atendida?"
        : "¿Cancelar esta cita?";

    alertify.confirm("Confirmar", mensaje, function() {
        $.ajax({
            url: CTX + "/CitaServlet?accion=actualizar",
            type: "POST",
            contentType: "application/json",
            dataType: "json",
            data: JSON.stringify({
                idCita: id,
                estado: estado,
                motivo: cita.motivo || "Actualizado por médico"
            }),
            success: function(r) {
                if (r.ok === true) {
                    alertify.success("Estado actualizado");
                    cargar();
                } else {
                    alertify.error("No se pudo actualizar");
                }
            },
            error: function(xhr) {
                alertify.error("Error al actualizar: " + xhr.status);
            }
        });
    }, null);
}

function mostrarVacio(mensaje) {
    $("#tablaCitas").html(
        "<tr>" +
            "<td colspan='7' style='text-align:center;padding:2rem;color:#64748b;'>" +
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