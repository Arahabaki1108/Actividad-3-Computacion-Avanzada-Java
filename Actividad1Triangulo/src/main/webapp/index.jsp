<%-- 
    Document   : index
    Created on : 27 oct 2025, 1:45:18 p.m.
    Author     : Lisaa
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="jakarta.servlet.http.Cookie" %>
<%@page import="java.util.*" %>
<%
    String nombre = (String) session.getAttribute("nombre");
%>
<!DOCTYPE html>
<html>
    <head>
        <title>Start Page</title>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    </head>
    <body>
    <%
        if (nombre == null) {
    %>
        <form action="TrianguloServlet" method="post">
            <label>Ingresa tu nombre:</label>
            <input type="text" name="nombre" required/><br/>
            <label>Base (cm):</label>
            <input type="text" name="base" required/><br/>
            <label>Altura (cm):</label>
            <input type="text" name="altura" required/><br/>
            <input type="submit" value="Calcular"/>
        </form>
    <%
        }else {
            out.println("<h2>Hola, " + nombre + "</h2>");

            Cookie[] cookies = request.getCookies();
            String base = "", altura = "", area = "", perimetro = "";

            if (cookies != null) {
                for (Cookie c : cookies) {
                    switch (c.getName()) {
                        case "base": base = c.getValue(); break;
                       case "altura": altura = c.getValue(); break;
                        case "area": area = c.getValue(); break;
                        case "perimetro": perimetro = c.getValue(); break;
                    }
                }
            }

            if (!base.isEmpty()) {
            %>
            <h3>Último triángulo calculado:</h3>
            <p>Base: <%= base %> cm</p>
            <p>Altura: <%= altura %> cm</p>
            <p>Área: <%= area %> cm²</p>
            <p>Perímetro: <%= perimetro %> cm</p>
            <%
            }
    %>
        <form action="TrianguloServlet" method="post">
            <label>Base (cm):</label>
            <input type="text" name="base" required/><br/>
            <label>Altura (cm):</label>
            <input type="text" name="altura" required/><br/>
            <input type="submit" value="Calcular"/>
        </form>
    <%
        }
    %>
    </body>
</html>
