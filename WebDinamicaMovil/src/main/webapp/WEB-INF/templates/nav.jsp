<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="datatypes.DTUsuario" %>

<%
    HttpSession sesion = request.getSession(false);
	String rol = (String) session.getAttribute("rol");
%>

<nav class="navbar navbar-expand-lg bg-body-tertiary">
    <div class="container-fluid">
        <a class="navbar-brand fw-semibold" href="<%= request.getContextPath() %>/home">Eventos UY</a>

        <!-- Icono hamburguesa -->
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
            data-bs-target="#navbarSupportedContent"
            aria-controls="navbarSupportedContent" aria-expanded="false"
            aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>


    <% if (!"visitante".equals(rol)) { %>
      <!-- Usuario desde móvil -->
      <div class="d-lg-none ms-auto">
        <div class="dropdown">
          <a href="#" id="dropdownUsuarioBtn" data-bs-toggle="dropdown" aria-expanded="false"
             style="cursor: pointer;">
            <img src="./media/<%= sesion.getAttribute("img") %>" 
                 alt="Usuario" 
                 class="rounded-circle" style="width: 35px; height: 35px; object-fit: cover;">
          </a>
          <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="dropdownUsuarioBtn">
            <li><a class="dropdown-item" href="usuarios?accion=registros">Mis registros</a></li>
            <li><hr class="dropdown-divider"></li>
            <li><a class="dropdown-item text-danger" href="usuarios?accion=logout">Cerrar sesión</a></li>
          </ul>

        </div>
      
    </div>
    <%} %>
</nav>
