const CTX = window.APP.ctx;

function limpiarTexto(valor) {
    return valor == null || valor === "" ? "-" : valor;
}

function cargarMedicos() {
    $.ajax({
        url: CTX + "/MedicoServlet",
        type: "GET",
        dataType: "json",

        /*
         * Esta pantalla es solo para desactivar médicos.
         * Por eso debe mostrar únicamente médicos activos.
         * Los médicos inactivos pueden seguir viéndose en "Ver médicos",
         * pero aquí ya no deben aparecer con botón Desactivar.
         */
        data: { accion: "listarActivos" },

        success: function(data) {
            let html = "";

            if (!data || data.length === 0) {
                html = '<tr><td colspan="6" style="text-align:center;padding:2rem;color:#64748b;">No hay médicos activos para desactivar</td></tr>';
            } else {
                data.forEach(function(m, i) {
                    const nombreCompleto = limpiarTexto(m.nombre) + " " + limpiarTexto(m.apellido);
                    const nombreSeguro = nombreCompleto.replace(/'/g, "\\'");

                    html += "<tr>";
                    html += "<td>" + (i + 1) + "</td>";
                    html += "<td>" + limpiarTexto(m.nombre) + "</td>";
                    html += "<td>" + limpiarTexto(m.apellido) + "</td>";
                    html += "<td>" + limpiarTexto(m.cmp) + "</td>";
                    html += "<td>" + limpiarTexto(m.especialidad) + "</td>";
                    html += "<td>";
                    html += '<button class="btn-deactivate" onclick="desactivarMedico(' + m.idUsuario + ', \'' + nombreSeguro + '\')">';
                    html += '<i class="fas fa-ban"></i> Desactivar';
                    html += "</button>";
                    html += "</td>";
                    html += "</tr>";
                });
            }

            $("#tablaMedicos").html(html);
        },

        error: function(xhr) {
            alertify.error("Error al cargar médicos: " + xhr.status);
        }
    });
}

function desactivarMedico(idUsuario, nombreMedico) {
    if (!idUsuario) {
        alertify.error("No se encontró el usuario del médico");
        return;
    }

    alertify.confirm(
        "Confirmar acción",
        "¿Deseas desactivar al Dr. <strong>" + nombreMedico + "</strong>?",
        function() {
            $.ajax({
                url: CTX + "/MedicoServlet?accion=eliminar",
                type: "POST",
                dataType: "json",
                data: {
                    idUsuario: idUsuario
                },
                success: function(r) {
                    if (r.ok === true) {
                        alertify.success("Médico desactivado correctamente");
                        cargarMedicos();
                    } else {
                        alertify.error("No se pudo desactivar");
                    }
                },
                error: function(xhr) {
                    alertify.error("Error al desactivar médico: " + xhr.status);
                }
            });
        },
        function() {
            alertify.message("Operación cancelada");
        }
    );
}

function filtrarTabla() {
    const q = $("#buscador").val().toLowerCase();

    $("#tablaMedicos tr").each(function() {
        $(this).toggle($(this).text().toLowerCase().includes(q));
    });
}

$(document).ready(function() {
    cargarMedicos();
});