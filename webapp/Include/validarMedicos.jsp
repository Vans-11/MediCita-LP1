<%
    if (session == null || !"MEDICO".equals(session.getAttribute("rol"))) {
        response.sendRedirect(request.getContextPath() + "/Login.jsp"); return;
    }
    String nombre = (String) session.getAttribute("nombre");
    String apellido = (String) session.getAttribute("apellido");
    int idUsuario = (Integer) session.getAttribute("idUsuario");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

</body>
</html>