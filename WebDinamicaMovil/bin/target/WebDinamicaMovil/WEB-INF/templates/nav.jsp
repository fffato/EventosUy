<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="publisher.DtUsuario" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%
    HttpSession sesion = request.getSession(false);
    String rol = (String) sesion.getAttribute("rol");
    String imgSes = (sesion != null) ? (String) sesion.getAttribute("img") : null;
	String avatarSrc = (imgSes != null && !imgSes.isEmpty())
	 ? (imgSes.startsWith("data:image") ? imgSes : "data:image/jpeg;base64," + imgSes)
		: (request.getContextPath() + "/media/noimage.png");%>
%>

<nav class="navbar navbar-expand-lg bg-body-tertiary">
  <div class="container position-relative">

    <!-- Marca centrada -->
    <a class="navbar-brand mx-auto fw-semibold position-absolute start-50 translate-middle-x" 
       href="<%= request.getContextPath() %>/eventos">
       Eventos UY
    </a>

    <% if (!"visitante".equals(rol)) { %>
      <!-- Usuario (visible solo en móviles) -->
      <div class="d-lg-none ms-auto">
        <div class="dropdown">
          <a href="#" id="dropdownUsuarioBtn" data-bs-toggle="dropdown" aria-expanded="false" class="d-block">
          	
          	
            <img src="<%= avatarSrc %>" 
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

      <!-- Usuario para la version de compu, asi se ve tambien el nickname -->
      <div class="d-none d-lg-flex ms-auto align-items-center">
        <div class="dropdown">
          <a href="#" class="d-flex align-items-center text-decoration-none dropdown-toggle"
             id="dropdownUsuarioDesktop" data-bs-toggle="dropdown" aria-expanded="false">

            <img src="<%= avatarSrc %>" 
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