<%@ page import="java.util.Map" %>
<%@ page import="datatypes.DTUsuario" %>

<div class="container">
    <div class="row">
        <div class="col">
            <h1 class="fs-1 fw-bold">Listado de Usuarios</h1>
        </div>
    </div>

    <%
        Map<String, DTUsuario> usuarios = (Map<String, DTUsuario>) request.getAttribute("usuarios");

        if (usuarios != null && !usuarios.isEmpty()) {
            for (DTUsuario usuario : usuarios.values()) {
    %>
                <div class="card mb-2 p-2">
                    <h3><%= usuario.getNombre() %></h3>
                </div>
    <%
            }
        } else {
    %>
            <p>No hay usuarios registrados.</p>
    <%
        }
    %>
</div>
