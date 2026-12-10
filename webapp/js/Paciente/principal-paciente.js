const CTX = window.APP.ctx;

$(document).ready(function() {
    $.get(CTX + "/CitaServlet?accion=listar", function(data) {
        const citas = data || [];
        $("#misReservas").text(citas.filter(function(c) { return c.estado === "RESERVA"; }).length);
        $("#misAtendidas").text(citas.filter(function(c) { return c.estado === "ATENDIDA"; }).length);
        $("#misCanceladas").text(citas.filter(function(c) { return c.estado === "CANCELADA"; }).length);
    }).fail(function() {
        $("#misReservas").text("0");
        $("#misAtendidas").text("0");
        $("#misCanceladas").text("0");
    });
});
