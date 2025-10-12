<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="logica.ControladorPatrocinioInstitucion" %>
<%@ page import="logica.Factory" %>
<%@ page import="java.util.List" %>
<%@ page import="datatypes.DTInstitucion" %>
<%@ page import="datatypes.DTPatrocinio" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.time.format.DateTimeFormatter" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
        rel="stylesheet"
        integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
        crossorigin="anonymous">
    <script
        src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
        integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
        crossorigin="anonymous">
    </script>
    <title>Eventos UY</title>
</head>
<body>
    <jsp:include page="/WEB-INF/templates/nav.jsp" />
    <div class="container">
        <div class="row">
            <!-- COLUMNA IZQUIERDA -->
            <div class="gy-3 col-3">
                <jsp:include page="/WEB-INF/templates/SelectorCategoria.jsp" />
            </div>

            <!-- COLUMNA CENTRAL -->
            <div class="col-6 p-2">
                <div class="container">
                    <div class="row">
                        <div class="col">
                            <h1 class="fs-1 fw-bold">Instituciones</h1>
                        </div>
                        <div class="col d-flex justify-content-end align-self-center">
                            <button type="button" class="btn btn-outline-secondary fw-semibold"
                                    data-bs-toggle="modal" data-bs-target="#modalAltaInstitucion">
                                + Institución
                            </button>
                        </div>
                    </div>

                    <%
                        List<DTInstitucion> instituciones = (List<DTInstitucion>) request.getAttribute("instituciones");
                        Map<Integer, List<DTPatrocinio>> patrociniosinsti = 
                            (Map<Integer, List<DTPatrocinio>>) request.getAttribute("mapPatrocinios");

                        if (instituciones != null && !instituciones.isEmpty()) {
                            for (DTInstitucion institucion : instituciones) {
                                String idInstitucion = String.valueOf(institucion.getId());
                    %>

                    <div class="card mb-3">
                        <div class="row g-0 align-items-center">
                            <div class="d-flex justify-content-center align-items-start col-md-4" style="min-height: 200px;">
                                <img src="./media/<%= institucion.getImg() %>" class="img-thumbnail w-40">
                            </div>
                            <div class="col-md-8">
                                <div class="card-body">
                                    <a href="">
                                        <h5 class="card-title"><%= institucion.getNombre() %></h5>
                                    </a>
                                    <p class="card-text"><%= institucion.getDescripcion() %></p>
                                    <p class="card-text">
                                        <small class="text-body-secondary">
                                            Sitio: <a href=""><%= institucion.getWebsite() %></a>
                                        </small>
                                    </p>
                                    <p class="d-inline-flex gap-1">
                                        <a class="btn btn-primary" data-bs-toggle="collapse"
                                           href="#patrociniosInstitucion<%= idInstitucion %>"
                                           role="button" aria-expanded="false"
                                           aria-controls="patrociniosInstitucion<%= idInstitucion %>">
                                            Ver Patrocinios
                                        </a>
                                    </p>
                                </div>
                            </div>

                            <!-- Collapse de Patrocinios -->
                            <div class="collapse" id="patrociniosInstitucion<%= idInstitucion %>">
                                <div class="container mb-3">
                                    <div class="row g-2">
                                        <div class="accordion accordion-flush" id="accordionInstitucion<%= idInstitucion %>">
                                            <%
                                                List<DTPatrocinio> patrocinios = patrociniosinsti.get(institucion.getId());
                                                if (patrocinios != null && !patrocinios.isEmpty()) {
                                                	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                                    for (DTPatrocinio patrocinio : patrocinios) {
                                                        int idPatrocinio = patrocinio.getId();
                                            %>

                                            <div class="accordion-item">
                                                <h2 class="accordion-header" id="heading<%= idInstitucion %>_<%= idPatrocinio %>">
                                                    <button class="accordion-button collapsed" type="button"
                                                            data-bs-toggle="collapse"
                                                            data-bs-target="#insti<%= idInstitucion %>_<%= idPatrocinio %>"
                                                            aria-expanded="false"
                                                            aria-controls="insti<%= idInstitucion %>_<%= idPatrocinio %>">
                                                        	<img src="./media/medalla-<%= patrocinio.getNivel().name().toLowerCase() %>.png" 
		    													alt="nivel <%= patrocinio.getNivel().name().toLowerCase() %>" 
		     													width="32" height="32" class="me-2">
     																				
                                                        <%= patrocinio.getNombreEdicion() %>
                                                    </button>
                                                </h2>
                                                <div id="insti<%= idInstitucion %>_<%= idPatrocinio %>"
                                                     class="accordion-collapse collapse"
                                                     aria-labelledby="heading<%= idInstitucion %>_<%= idPatrocinio %>"
                                                     data-bs-parent="#accordionInstitucion<%= idInstitucion %>">
                                                    <div class="accordion-body">
                                                        <div class="row row-cols-2">
                                                            <div class="col">
                                                                <p><strong>Aporte:</strong> <%= patrocinio.getAporte() %></p>
                                                            </div>
                                                            <div class="col">
                                                                <p><strong>Código de patrocinio:</strong> <%= patrocinio.getCodigoPromocional() %></p>
                                                            </div>
                                                            <div class="col">
                                                                <p><strong>Entradas regaladas:</strong> <%= patrocinio.getMaxEntradasPatrocinadas() %></p>
                                                            </div>
                                                            <div class="col">
                                                                <p><strong>Fecha Alta:</strong> <%= patrocinio.getFecha().format(formatter) %></p>
                                                            </div>
                                                        </div>
                                                    </div>
                                                </div>
                                            </div>

                                            <%
                                                    } // fin for patrocinios
                                                } // fin if patrocinios
                                            %>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <!-- fin collapse patrocinios -->

                        </div>
                    </div>

                    <%
                            } // fin for instituciones
                        } // fin if instituciones
                    %>

                </div>
            </div>

            <!-- COLUMNA DERECHA -->
            <div class="col-3">
                <!-- CONTENIDO DERECHA -->
            </div>
        </div>
    </div>
	<%-- ----------Modals------------- --%>
	 <jsp:include page="/WEB-INF/templates/modals/AltaInstitucion.jsp" />
	 <jsp:include page="/WEB-INF/templates/modals/InicioSesion.jsp" />
	 
	<div class="toast-container position-fixed bottom-0 end-0 p-3">
	  <div id="mainToast" class="toast align-items-center text-white border-0" role="alert" aria-live="assertive" aria-atomic="true">
	    <div class="d-flex">
	      <div class="toast-body">
	      	
	       <%= (request.getSession().getAttribute("toastMessage") != null) ? request.getSession().getAttribute("toastMessage") : ""%>
	      </div>
	      <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast" aria-label="Close"></button>
	    </div>
	  </div>
	</div>
	<script>
		  document.addEventListener("DOMContentLoaded", () => {
		    const message = "<%= request.getSession().getAttribute("toastMessage")%>";
		    const type = "<%= request.getSession().getAttribute("toastType")%>";
		
		    if (message && message.trim() !== "null") {
		      const toastEl = document.getElementById("mainToast");
		      const toastBody = toastEl.querySelector(".toast-body");
		
		      if (type === "success") toastEl.classList.add("bg-success");
		      else if (type === "error") toastEl.classList.add("bg-danger");
		      else if (type === "warning") toastEl.classList.add("bg-warning", "text-dark");
		      else toastEl.classList.add("bg-secondary");
		
		      const toast = new bootstrap.Toast(toastEl, { delay: 4000 });
		      toast.show();
		    }
		  });
	</script>
	<%
    
    if (request.getSession().getAttribute("toastMessage") != null) {
        request.getSession().removeAttribute("toastMessage");
        request.getSession().removeAttribute("toastType");
    }
	%>
	 
</body>
</html>

