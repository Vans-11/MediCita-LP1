const CTX = window.APP.ctx;

$(document).ready(function(){
    cargarEspecialidades();
});

function cargarEspecialidades() {
    $.get(CTX + "/EspecialidadServlet?accion=listar", function(data){

        $("#fEspecialidad").empty();
        $("#fEspecialidad").append('<option value="">Seleccionar...</option>');

        data.forEach(function(e){
            $("#fEspecialidad").append(
                '<option value="' + e.idEspecialidad + '">' + e.nombre + '</option>'
            );
        });

    }).fail(function(){
        alertify.error("No se pudieron cargar las especialidades");
    });
}


function registrar() {
    const datos = {
        nombre: $("#fNombre").val().trim(),
        apellido: $("#fApellido").val().trim(),
        dni: $("#fDni").val().trim(),
        email: $("#fEmail").val().trim(),
        telefono: $("#fTelefono").val().trim(),
        username: $("#fUsername").val().trim(),
        password: $("#fPassword").val().trim(),
        cmp: $("#fCmp").val().trim(),
        idEspecialidad: $("#fEspecialidad").val()
    };

    if (!datos.nombre || !datos.apellido || !datos.dni || !datos.email ||
        !datos.telefono || !datos.username || !datos.password ||
        !datos.cmp || !datos.idEspecialidad) {
        alertify.error("Complete todos los campos obligatorios");
        return;
    }

    $.ajax({
        url: CTX + "/MedicoServlet?accion=insertar",
        type: "POST",
        data: datos,
        success: function(r) {
            if (r.ok === true) {
                alertify.success("Médico registrado exitosamente");
                setTimeout(() => window.location.href = CTX + "/Sub-Pages-Admin/verMedicos.jsp", 1200);
            } else {
                alertify.error("Error al registrar médico");
            }
        },
        error: function() {
            alertify.error("Error de conexión");
        }
    });
}