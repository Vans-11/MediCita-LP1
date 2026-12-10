const CTX = window.APP.ctx;

function cargarMedicos() {
    $.ajax({
        url: CTX + "/MedicoServlet",
        type: "GET",
        dataType: "json",
        data: { accion: "listar" },
        success: function(data) {
            var html = "";
            if (!data || data.length === 0) {
            	html = '<tr><td colspan="9">No hay médicos</td></tr>';
            } else {
                for (var i = 0; i < data.length; i++) {
                    var m = data[i];
                    html += '<tr>';
                    html += '<td>' + (i+1) + '</td>';
                    html += '<td>' + m.nombre + '</td>';
                    html += '<td>' + m.apellido + '</td>';
                    html += '<td>' + m.dni + '</td>';
                    html += '<td>' + m.cmp + '</td>';
                    html += '<td>' + m.especialidad + '</td>';
                    html += '<td>' + m.email + '</td>';
                    var estadoTexto = m.estado === "A" ? "Activo" : "Inactivo";
                    var estadoClase = m.estado === "A" ? "badge-active" : "badge-inactive";
                    html += '<td><span class="badge ' + estadoClase + '">' + estadoTexto + '</span></td>';
                    
                    html += '<td><button class="btn-sm btn-edit" onclick="abrirEditar(' 
                        + m.idMedico + ',\'' 
                        + m.cmp + '\',' 
                        + m.idEspecialidad + ')"><i class="fas fa-edit"></i></button></td>';
                    html += '</tr>';
                }
            }
            $("#tablaMedicos").html(html);
        },
        error: function(xhr) {
            alertify.error("Error: " + xhr.status);
        }
    });
}

function cargarEspecialidades(selectId, seleccionado) {
    $.ajax({
        url: CTX + "/EspecialidadServlet",
        type: "GET",
        dataType: "json",
        data: { accion: "listar" },
        success: function(data) {
            const $select = $("#" + selectId);

            $select.empty();
            $select.append($("<option>", {
                value: "",
                text: "Seleccione una especialidad"
            }));

            data.forEach(function(e) {
                const $option = $("<option>", {
                    value: e.idEspecialidad,
                    text: e.nombre
                });

                if (String(e.idEspecialidad) === String(seleccionado)) {
                    $option.prop("selected", true);
                }

                $select.append($option);
            });
        },
        error: function(xhr) {
            alertify.error("No se pudieron cargar las especialidades: " + xhr.status);
        }
    });
}

function abrirEditar(id, cmp, idEspecialidad) {
    $("#editIdMedico").val(id);
    $("#editCmp").val(cmp);
    cargarEspecialidades("editEspecialidad", idEspecialidad);
    $("#modalEditar").addClass("show");
}

function guardarEdicion() {
    $.ajax({
        url: CTX + "/MedicoServlet?accion=actualizar",
        type: "POST",
        dataType: "json",
        data: {
            idMedico: $("#editIdMedico").val(),
            cmp: $("#editCmp").val().trim(),
            idEspecialidad: $("#editEspecialidad").val()
        },
        success: function(r) {
            if (r.ok === true) {
                alertify.success("Médico actualizado");
                cerrarModal("modalEditar");
                cargarMedicos();
            } else {
                alertify.error("No se pudo actualizar");
            }
        },
        error: function(xhr) {
            alertify.error("Error al actualizar médico: " + xhr.status);
        }
    });
}

function abrirModalRegistrar() { window.location.href = CTX + "/Sub-Pages-Admin/registrarMedico.jsp"; }
function cerrarModal(id) { $("#" + id).removeClass("show"); }

function filtrarTabla() {
    const q = $("#buscador").val().toLowerCase();
    $("#tablaMedicos tr").each(function() {
        $(this).toggle($(this).text().toLowerCase().includes(q));
    });
}

$(document).ready(cargarMedicos);