<%
    HttpSession s = request.getSession(false);
    if (s == null || s.getAttribute("rol") == null || !s.getAttribute("rol").equals("ADMIN")) {
        response.sendRedirect(request.getContextPath() + "/Login.jsp");
        return;
    }
    String nombre   = (String) s.getAttribute("nombre");
    String apellido = (String) s.getAttribute("apellido");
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