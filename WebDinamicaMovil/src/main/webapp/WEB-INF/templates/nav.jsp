<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="datatypes.DTUsuario" %>

<%
    HttpSession sesion = request.getSession(false);
	String rol = (String) session.getAttribute("rol");
%>

<nav class="navbar navbar-expand-lg bg-body-tertiary">

  <div class="container-fluid position-relative">

    <div class="container-fluid">
        
	    <!-- Marca centrada -->
	    <a class="navbar-brand mx-auto fw-semibold" href="<%= request.getContextPath() %>/eventos">
	       Eventos UY
	    </a>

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
	     		<li><a class="dropdown-item" href="usuarios?action=registros">Mis registros</a></li>
	            <li><hr class="dropdown-divider"></li>
	            <li><a class="dropdown-item text-danger" href="usuarios?action=logout">Cerrar sesión</a></li>
	          </ul>
	        </div>
	      </div>

	      <!-- drop de usuario desde pc esto permite que si pasas de verlo en el celu a la compu, ademas de ver la imagen, se ve el nickname -->
	      <div class="d-none d-lg-flex ms-auto align-items-center">
	        <div class="dropdown">
	          <a href="#" class="d-flex align-items-center text-decoration-none dropdown-toggle"
	             id="dropdownUsuarioDesktop" data-bs-toggle="dropdown" aria-expanded="false"
	             style="cursor: pointer;">
	              <img src="./media/<%= sesion.getAttribute("img") %>" 
	                   alt="Usuario"
	                   class="rounded-circle me-2" style="width: 40px; height: 40px; object-fit: cover;">
	              <span class="fw-semibold"><%= sesion.getAttribute("nickname") %></span>
	          </a>
	          <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="dropdownUsuarioDesktop">
	              <li><a class="dropdown-item" href="usuarios?action=registros">Mis registros</a></li>
	              <li><hr class="dropdown-divider"></li>
	              <li><a class="dropdown-item text-danger" href="usuarios?action=logout">Cerrar sesión</a></li>
	          </ul>
	        </div>
	      </div>
	    <% } %>

  </div>
</nav>

