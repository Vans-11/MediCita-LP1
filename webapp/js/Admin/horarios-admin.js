const CTX = document.body.dataset.ctx || "";
let horarios = [];

$(document).ready(function () {
    cargarMedicos();
    listarHorarios();

    $("#formHorario").on("submit", function (e) {
        e.preventDefault();
        guardarHorario();
    });

    $("#btnLimpiar").on("click", function () {
        limpiarFormulario();
    });

    $("#btnRefrescar").on("click", function () {
        listarHorarios();
    });

    $(document).on("click", ".btn-editar-horario", function () {
        editarHorario($(this).data("id"));
    });

    $(document).on("click", ".btn-eliminar-horario", function () {
        eliminarHorario($(this).data("id"));
    });
});

function cargarMedicos() {
    $.ajax({
        url: CTX + "/MedicoServlet",
        type: "GET",
        dataType: "json",
        data: { accion: "listarActivos" },
        success: function (data) {
            const lista = data || [];
            let options = '<option value="">Seleccione médico</option>';

            lista.forEach(function (m) {
                options += '<option value="' + m.idMedico + '">Dr. ' + limpiar(m.nombre) + ' ' + limpiar(m.apellido) + '</option>';
            });

            $("#idMedico").html(options);
        },
        error: function () {
            alertify.error("No se pudieron cargar los médicos");
        }
    });
}

function listarHorarios() {
    $.ajax({
        url: CTX + "/HorarioServlet",
        type: "GET",
        dataType: "json",
        data: { accion: "listar" },
        success: function (data) {
            horarios = data || [];
            pintarTabla(horarios);
        },
        error: function () {
            $("#tablaHorarios").html(
                '<tr><td colspan="6"><div class="empty-state"><i class="fas fa-exclamation-triangle"></i>No se pudieron cargar los horarios</div></td></tr>'
            );
            alertify.error("Error al listar horarios");
        }
    });
}

function pintarTabla(lista) {
    if (!lista || lista.length === 0) {
        $("#tablaHorarios").html(
            '<tr><td colspan="6"><div class="empty-state"><i class="fas fa-calendar-times"></i>No hay horarios registrados</div></td></tr>'
        );
        return;
    }

    let html = "";

    lista.forEach(function (h) {
        const medico = (h.nombre || "") + " " + (h.apellido || "");
        const fecha = formatearFecha(h.fecha);
        const inicio = formatearHora(h.horaInicio);
        const fin = formatearHora(h.horaFin);

        html += "<tr>";
        html += "<td>#" + h.idHorario + "</td>";
        html += '<td><div class="doctor-name">Dr. ' + limpiar(medico.trim()) + '</div><div class="doctor-id">ID médico: ' + h.idMedico + "</div></td>";
        html += '<td><span class="badge-horario badge-fecha"><i class="fas fa-calendar-day"></i> ' + fecha + "</span></td>";
        html += '<td><span class="badge-horario badge-hora"><i class="fas fa-clock"></i> ' + inicio + "</span></td>";
        html += '<td><span class="badge-horario badge-hora"><i class="fas fa-clock"></i> ' + fin + "</span></td>";
        html += '<td><div class="row-actions">';
        html += '<button type="button" class="btn-mini btn-edit btn-editar-horario" data-id="' + h.idHorario + '"><i class="fas fa-edit"></i> Editar</button>';
        html += '<button type="button" class="btn-mini btn-delete btn-eliminar-horario" data-id="' + h.idHorario + '"><i class="fas fa-trash"></i> Eliminar</button>';
        html += "</div></td>";
        html += "</tr>";
    });

    $("#tablaHorarios").html(html);
}

function guardarHorario() {
    const idMedico = $("#idMedico").val();
    const fecha = $("#fecha").val();
    const horaInicio = $("#horaInicio").val();
    const horaFin = $("#horaFin").val();
    const accion = $("#accion").val();

    if (!idMedico || !fecha || !horaInicio || !horaFin) {
        alertify.warning("Completa todos los campos obligatorios");
        return;
    }

    if (horaInicio >= horaFin) {
        alertify.warning("La hora de inicio debe ser menor que la hora fin");
        return;
    }

    $.ajax({
        url: CTX + "/HorarioServlet",
        type: "POST",
        dataType: "json",
        data: {
            accion: accion,
            idHorario: $("#idHorario").val(),
            idMedico: idMedico,
            fecha: fecha,
            horaInicio: horaInicio,
            horaFin: horaFin
        },
        success: function (r) {
            if (r && r.ok === true) {
                alertify.success(r.mensaje || "Horario guardado correctamente");
                limpiarFormulario();
                listarHorarios();
            } else {
                alertify.error((r && r.mensaje) ? r.mensaje : "No se pudo guardar el horario");
            }
        },
        error: function (xhr) {
            const msg = xhr.responseText ? xhr.responseText : "Error al guardar horario";
            alertify.error(msg);
        }
    });
}

function editarHorario(idHorario) {
    const h = horarios.find(function (item) {
        return item.idHorario == idHorario;
    });

    if (!h) {
        alertify.error("Horario no encontrado");
        return;
    }

    $("#idHorario").val(h.idHorario);
    $("#accion").val("actualizar");
    $("#idMedico").val(h.idMedico);
    $("#fecha").val(valorFecha(h.fecha));
    $("#horaInicio").val(valorHora(h.horaInicio));
    $("#horaFin").val(valorHora(h.horaFin));
    $("#btnGuardar").html('<i class="fas fa-save"></i> Actualizar horario');

    window.scrollTo({ top: 0, behavior: "smooth" });
}

function eliminarHorario(idHorario) {
    alertify.confirm(
        "Confirmar eliminación",
        "¿Seguro que deseas eliminar este horario? Si ya tiene citas, la base de datos no permitirá eliminarlo.",
        function () {
            $.ajax({
                url: CTX + "/HorarioServlet",
                type: "POST",
                dataType: "json",
                data: {
                    accion: "eliminar",
                    idHorario: idHorario
                },
                success: function (r) {
                    if (r && r.ok === true) {
                        alertify.success(r.mensaje || "Horario eliminado correctamente");
                        listarHorarios();
                    } else {
                        alertify.error((r && r.mensaje) ? r.mensaje : "No se pudo eliminar el horario");
                    }
                },
                error: function (xhr) {
                    const msg = xhr.responseText ? xhr.responseText : "Error al eliminar horario";
                    alertify.error(msg);
                }
            });
        },
        function () {
            alertify.message("Eliminación cancelada");
        }
    );
}

function limpiarFormulario() {
    $("#formHorario")[0].reset();
    $("#idHorario").val("");
    $("#accion").val("insertar");
    $("#btnGuardar").html('<i class="fas fa-save"></i> Guardar horario');
}

function formatearFecha(valor) {
    if (!valor) return "-";
    if (typeof valor === "string") return valor;
    if (valor.year && valor.month && valor.day) {
        return valor.year + "-" + dos(valor.month) + "-" + dos(valor.day);
    }
    return valor;
}

function valorFecha(valor) {
    return formatearFecha(valor);
}

function formatearHora(valor) {
    if (!valor) return "-";
    if (typeof valor === "string") return valor.substring(0, 5);
    if (valor.hour !== undefined && valor.minute !== undefined) {
        return dos(valor.hour) + ":" + dos(valor.minute);
    }
    return valor;
}

function valorHora(valor) {
    return formatearHora(valor);
}

function dos(n) {
    return String(n).padStart(2, "0");
}

function limpiar(valor) {
    return String(valor || "")
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;")
        .replace(/'/g, "&#039;");
}