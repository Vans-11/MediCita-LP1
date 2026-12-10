const CTX = window.APP.ctx;
const ID_USUARIO = window.APP.idUsuario || 0;
let horarios = [];
let idHorarioSeleccionado = null;
let idPaciente = null;

$(document).ready(function(){
    
    $.get(CTX + "/EspecialidadServlet?accion=listar", function(data){
        $("#selEsp").html('<option value="">Todas las especialidades</option>');

        const idsAgregados = new Set();

        (data || []).forEach(function(e) {
            if (!idsAgregados.has(e.idEspecialidad)) {
                idsAgregados.add(e.idEspecialidad);

                $("#selEsp").append(
                    '<option value="' + e.idEspecialidad + '">' + e.nombre + '</option>'
                );
            }
        });
    });

    // Cargar horarios disponibles
    $.get(CTX + "/HorarioServlet?accion=listarDisponibles", function(data){
        horarios = data || [];
        renderHorarios(horarios);
    });

    // Obtener id_paciente del usuario
    $.get(CTX + "/PacientesServlet?accion=listar", function(data){
        const p = (data || []).find(p => p.idUsuario === ID_USUARIO);
        if (p) idPaciente = p.idPaciente;
    });
});

function filtrarHorarios() {
    const espId = parseInt($("#selEsp").val());
    // Necesitamos saber qué médicos tienen esa especialidad
    if (!espId) { renderHorarios(horarios); return; }
    $.get(CTX + "/MedicoServlet?accion=listarActivos", function(medicos){
        const idsMedico = medicos.filter(m => m.idEspecialidad === espId).map(m => m.idMedico);
        renderHorarios(horarios.filter(h => idsMedico.includes(h.idMedico)));
    });
}

function renderHorarios(data) {
    idHorarioSeleccionado = null;
    if (!data.length) {
        $("#horariosGrid").html('<div class="no-horarios"><i class="fas fa-calendar-times"></i><br>No hay horarios disponibles para esta especialidad</div>'); return;
    }
    let html = "";

    data.forEach(function(h) {
        html += '<div class="horario-btn" id="h_' + h.idHorario + '" onclick="seleccionar(' + h.idHorario + ')">';
        html += '<div class="doc"><i class="fas fa-user-md"></i> Dr. ' + (h.nombre || '') + ' ' + (h.apellido || '') + '</div>';
        html += '<div class="time"><i class="fas fa-calendar"></i> ' + h.fecha + '</div>';
        html += '<div class="time"><i class="fas fa-clock"></i> ' + h.horaInicio + ' - ' + h.horaFin + '</div>';
        html += '</div>';
    });

    $("#horariosGrid").html(html);
}

function seleccionar(id) {
    $(".horario-btn").removeClass("selected");
    $("#h_" + id).addClass("selected");
    idHorarioSeleccionado = id;
}

function reservar() {
    if (!idHorarioSeleccionado) { alertify.warning("Selecciona un horario"); return; }
    if (!idPaciente) { alertify.error("No se encontró tu perfil de paciente"); return; }
    const motivo = $("#motivo").val().trim();
    if (!motivo) { alertify.warning("Ingresa el motivo de la consulta"); return; }

    $.ajax({
        url: CTX + "/CitaServlet?accion=guardar",
        type: "POST",
        contentType: "application/json",
        dataType: "json",
        data: JSON.stringify({
            idPaciente: idPaciente,
            idHorario: idHorarioSeleccionado,
            motivo: motivo
        }),
        success: function(r) {
            if (r.ok === true) {
                alertify.success("¡Cita reservada exitosamente!");
                setTimeout(() => window.location.href = CTX + "/Sub-Pages-Paciente/misCitas.jsp", 1500);
            } else {
                alertify.error("No se pudo reservar la cita");
            }
        },
        error: function(xhr) {
            alertify.error("Error de conexión: " + xhr.status);
        }
    });
}