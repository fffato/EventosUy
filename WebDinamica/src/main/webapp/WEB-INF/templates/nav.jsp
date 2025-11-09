<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="publisher.DtUsuario" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>

<%
    HttpSession sesion = request.getSession(false);
	String rol = (sesion != null && sesion.getAttribute("rol") != null)
	? (String) sesion.getAttribute("rol")
	: "visitante";
	
	//Imagen en sesión (Base64 o vacío)
	String imgSes = (sesion != null) ? (String) sesion.getAttribute("img") : null;
	String avatarSrc = (imgSes != null && !imgSes.isEmpty())
	     ? (imgSes.startsWith("data:image") ? imgSes : "data:image/jpeg;base64," + imgSes)
	     : (request.getContextPath() + "/media/noimage.png");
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

        <!-- Contenido del nav -->
        <div class="collapse navbar-collapse" id="navbarSupportedContent">
            <!-- Menú de navegación -->
            <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                
                 <li class="nav-item">
                    <a class="nav-link" href="usuarios?action=consultaUsuarios">Usuarios</a>
                </li>
                <%
                	if("organizador".equals(rol)) {
                		
                	
                %>
                	<li class="nav-item">
                    <a class="nav-link" href="<%= request.getContextPath() %>/PatrociniosServlet">Instituciones</a>
                	</li>
                
                <% 
                	}
                %>
                
                
            </ul>

            <!-- Barra de búsqueda -->
            <div class="d-flex mx-auto">
                <form class="d-flex" action="<%= request.getContextPath() %>/eventos" role="search">
                    <input class="form-control me-2" name="q" type="search"
                        placeholder="Eventos, ediciones..." aria-label="Search" 
                        <%
                          String query = request.getParameter("q");
                          if (query != null && !"".equals(query)) {
                        %>
                        value="<%= query %>"
                        <% } %>
                        />
                    <button class="btn btn-outline-success" type="submit">Buscar</button>
                </form>
            </div>

            <!-- Sección derecha (login/registro o usuario logueado) -->
            <div class="d-flex align-items-center">

                <% if ("visitante".equals(rol)) { %>
                    <!-- Visitante -->
                    <button type="button"
                        class="btn btn-outline-secondary fw-semibold ms-2"
                        data-bs-toggle="modal" data-bs-target="#modalInicioDeSesion">
                        Iniciar sesión
                    </button>

                    <a href="usuarios?action=alta">
                        <button type="button"
                            class="btn btn-outline-secondary fw-semibold ms-2">
                            Registrarse
                        </button>
                    </a>

                <% } else { %>
                    <!-- Usuario logueado -->
                     
                	 <div class="dropdown ms-3">
                        <a href="#" class="d-flex align-items-center text-decoration-none dropdown-toggle"
                           id="dropdownUsuario" data-bs-toggle="dropdown" aria-expanded="false">

                            <!-- Imagen -->
                            <img src="<%= avatarSrc %>"
						     alt="Usuario"
						     class="rounded-circle me-2"
						     style="width:40px;height:40px;object-fit:cover;">


                            <!-- Nombre -->
                            <span class="fw-semibold"><%= sesion.getAttribute("nickname") %></span>
                        </a>

                        <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="dropdownUsuario">
                            <li>
                            	
                            		
	                                <a class="dropdown-item"
	                                   href="usuarios?action=editar">
	                                   Mi perfil
	                                </a>
	                            
                            </li>
                            <li>
                                <a class="dropdown-item"
                                   href="usuarios?action=registros">
                                   <% if (request.getSession(false).getAttribute("rol").equals("organizador")) { %>
                                       Mis ediciones
                                   <% } else { %>
                                   	   Mis registros
                                   <% } %>
                                </a>
                            </li>
                            <li><hr class="dropdown-divider"></li>
                            <li>
                                <a class="dropdown-item text-danger"
                                   href="usuarios?action=logout">
                                   Cerrar sesión
                                </a>
                            </li>
                        </ul>
                    </div>
                <% } %>
            </div>
        </div>
       	<jsp:include page="/WEB-INF/templates/modals/InicioSesion.jsp" />
    </div>
</nav>
