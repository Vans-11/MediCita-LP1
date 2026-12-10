const CTX = window.APP.ctx;

$(document).ready(function() {
    $.get(CTX + "/CitaServlet?accion=listar", function(data) {
        const citas = data || [];
        const pendientes = citas.filter(function(c) { return c.estado === "RESERVA"; }).length;
        const atendidas = citas.filter(function(c) { return c.estado === "ATENDIDA"; }).length;
        $("#citasPendientes").text(pendientes);
        $("#citasAtendidas").text(atendidas);
    }).fail(function() {
        $("#citasPendientes").text("0");
        $("#citasAtendidas").text("0");
    });

    $.get(CTX + "/HistorialServlet?accion=listar", function(data) {
        $("#historiales").text((data || []).length);
    }).fail(function() {
        $("#historiales").text("0");
    });
});
