const CTX = window.APP.ctx;

function cargarPacientes() {
    $.ajax({
        url: CTX + "/PacientesServlet",
        type: "GET",
        data: { accion: "listar" },
        dataType: "json",
        success: function(data) {
            let html = "";

            if (!data || data.length === 0) {
                html = '<tr><td colspan="8" class="empty-state">' +
                       '<i class="fas fa-users"></i><br>' +
                       'No hay pacientes registrados' +
                       '</td></tr>';
                $("#tablaPacientes").html(html);
                return;
            }

            data.forEach(function(p, index) {
                html += "<tr>";
                html += "<td>" + (index + 1) + "</td>";
                html += "<td>" + (p.nombre || "") + "</td>";
                html += "<td>" + (p.apellido || "") + "</td>";
                html += "<td>" + (p.dni || "") + "</td>";
                html += "<td>" + (p.email || "") + "</td>";
                html += "<td>" + (p.telefono || "") + "</td>";
                html += "<td><span class='badge badge-active'>Activo</span></td>";
                html += "<td><button class='btn-sm btn-view' onclick='verDetalle(" + p.idPaciente + ")'>Ver</button></td>";
                html += "</tr>";
            });

            $("#tablaPacientes").html(html);
        },
        error: function(xhr) {
            console.error(xhr.responseText);
            $("#tablaPacientes").html(
                '<tr><td colspan="8" class="empty-state">' +
                '<i class="fas fa-exclamation-triangle"></i><br>' +
                'Error al cargar pacientes' +
                '</td></tr>'
            );
            alertify.error("No se pudieron cargar los pacientes");
        }
    });
}

function verDetalle(idPaciente) {
    $.ajax({
        url: CTX + "/PacientesServlet",
        type: "GET",
        data: { accion: "buscarPorId", id: idPaciente },
        dataType: "json",
        success: function(p) {
            if (!p) {
                alertify.warning("Paciente no encontrado");
                return;
            }

            alertify.alert(
                "Detalle del paciente",
                "<b>Nombre:</b> " + (p.nombre || "") + " " + (p.apellido || "") + "<br>" +
                "<b>DNI:</b> " + (p.dni || "") + "<br>" +
                "<b>Email:</b> " + (p.email || "") + "<br>" +
                "<b>Teléfono:</b> " + (p.telefono || "") + "<br>" +
                "<b>Fecha nacimiento:</b> " + (p.fechaNacimiento || "") + "<br>" +
                "<b>Sexo:</b> " + (p.sexo || "") + "<br>" +
                "<b>Dirección:</b> " + (p.direccion || "")
            );
        },
        error: function(xhr) {
            console.error(xhr.responseText);
            alertify.error("No se pudo obtener el detalle del paciente");
        }
    });
}

function filtrarTabla() {
    const q = $("#buscador").val().toLowerCase();

    $("#tablaPacientes tr").each(function() {
        $(this).toggle($(this).text().toLowerCase().includes(q));
    });
}

$(document).ready(function() {
    cargarPacientes();
});