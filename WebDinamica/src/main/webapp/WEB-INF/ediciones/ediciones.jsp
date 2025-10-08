<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="datatypes.DTTipoRegistro" %>
<%@ page import="java.util.*" %>
<%@ page import="java.math.BigDecimal" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>
<%@ page import="datatypes.DTTipoRegistro" %>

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
	crossorigin="anonymous"></script>
<title>Eventos UY</title>
</head>
<body>
	<jsp:include page="/WEB-INF/templates/nav.jsp" />
	<div class="container">
		<div class="row">
			<div class=" gy-3 col-3">
				 <jsp:include page="/WEB-INF/templates/SelectorCategoria.jsp" /> 
			</div>

			<div class="col-6 p-2">
			<div class="py-4">
      <div class="row g-4 align-items-start">
        <!-- Imagen, falta esto -->
        <div class="col-md-4">
          <img src="${pageContext.request.contextPath}/img/IMG-EDEV03.jpeg"
               class="card-img-top img-thumbnail" alt="Imagen de la edición">
        </div>

        <!-- Texto y datos funcionan menos fecha alta-->
        <div class="col-md-8">
          <h2 class="mb-3">${nombre}</h2>

          <dl class="row mb-0">
            <dt class="col-sm-3">Ciudad</dt>
            <dd class="col-sm-9">${ciudad}</dd>

            <dt class="col-sm-3">País</dt>
            <dd class="col-sm-9">${pais}</dd>

            <dt class="col-sm-3">Sigla</dt>
            <dd class="col-sm-9">${sigla}</dd>

            <dt class="col-sm-3">Fecha inicio</dt>
            <dd class="col-sm-9">${inicio}</dd>

            <dt class="col-sm-3">Fecha fin</dt>
            <dd class="col-sm-9">${fin}</dd>

<!-- Resolver fecha alta -->
            <dt class="col-sm-3">Fecha alta</dt>
            <dd class="col-sm-9">21/04/2024</dd>
          </dl>

<!-- Resolver  -->
          <button class="btn btn-secondary fw-semibold ms-2 mt-4"
                  type="button"
                  data-bs-toggle="collapse"
                  data-bs-target="#detallesDeRegistro"
                  aria-expanded="false"
                  aria-controls="detallesDeRegistro">
            Ver detalles del registro
          </button>

          <div class="collapse mt-3" id="detallesDeRegistro">
            <div class="p-3 border rounded bg-light">
              <p class="mb-2"><strong>Fecha de registro:</strong> 30/07/2024</p>
              <p class="mb-2">
                <strong>Tipo de registro:</strong> Corredor 21K<br>
                <small class="text-body-secondary">Inscripción a la media maratón</small>
              </p>
              <p class="mb-2"><strong>Costo:</strong> $500</p>
              <p class="mb-0"><strong>Cupos:</strong> 500</p>
            </div>
          </div>
        </div>
      </div>
    </div>
			</div>

			<div class="col-3">
			<aside class="p-3 border rounded bg-light h-100">

      <!-- evento funciona -->
      <div class="mb-3">
        <div class="fw-bold small text-uppercase text-muted">Evento</div>
        <div class="d-flex align-items-center mt-2">
          <img src="${pageContext.request.contextPath}/img/IMG-EDEV04.jpeg"
               alt="Evento" class="rounded me-2" width="48" height="48">
          <div>${evento}</div>
        </div>
      </div>

      <!-- organizador funciona -->
      <div class="mb-3">
        <div class="fw-bold small text-uppercase text-muted">Organizador</div>
        <div class="d-flex align-items-center mt-2">
          <img src="${pageContext.request.contextPath}/img/IMG-US04.jpeg"
               alt="Organizador" class="rounded me-2" width="48" height="48">
          <div>${organizador}</div>
        </div>
      </div>

      <hr class="my-3">
      <!-- IF ES ORGANIZADOR Y A SU VEZ ESTA CONSULTANDO SU PROPIA EDICION MUESTRO ESTE BOTON, SINO NO -->
     <!-- Botón para abrir el modal de alta tipo de registro -->
<button type="button" class="btn btn-primary mb-3" data-bs-toggle="modal" data-bs-target="#modalAltaTipoRegistro">
        Agregar nuevo tipo de Registro
      </button>

  <%!
// Helpers para usar en el tipo de registro (que viene ahora)
String s(Object o) { return (o == null) ? "" : o.toString(); }

String money(Object o) {
  if (o == null) return "";
  try {
    NumberFormat nf = NumberFormat.getNumberInstance(new Locale("es","UY"));
    if (o instanceof BigDecimal bd) return nf.format(bd);
    return nf.format(new BigDecimal(o.toString()));
  } catch (Exception e) {
    return o.toString();
  }
}
%>

<!-- Tipos de registro -->
<h6 class="mb-2">Tipos de registro</h6>

<div class="list-group mb-3">
<%
  List<DTTipoRegistro> tipos = (List<DTTipoRegistro>) request.getAttribute("tipos");

  if (tipos == null || tipos.isEmpty()) {
%>
  <div class="text-body-secondary small">
    No hay tipos de registro para esta edición.
  </div>
<%
  } else {
    for (int recorrer = 0; recorrer < tipos.size(); recorrer++) {
      DTTipoRegistro t = tipos.get(recorrer);
      String collapseId = "tr-" + recorrer;  
%>
  <!-- Link que abre o cierra el collapse -->
  <a class="list-group-item list-group-item-action"
     data-bs-toggle="collapse"
     href="#<%= collapseId %>"
     aria-expanded="false">
    <%= s(t.getNombre()) %>
  </a>

  <!-- Panel colapsable con detalles -->
  <div class="collapse mt-2" id="<%= collapseId %>">
    <div class="card shadow-sm">
      <div class="card-body">
        <h4 class="card-title mb-1"><%= s(t.getNombre()) %></h4>
        <h6 class="card-subtitle text-body-secondary mb-3">
          <%= s(t.getDescripcion()) %>
        </h6>

        <div class="row g-3">
          <div class="col-sm-6">
            <span class="fw-semibold">Costo</span>
            <span> $<%= money(t.getCosto()) %></span>
          </div>
          <div class="col-sm-6">
            <span class="fw-semibold">Cupo:</span>
            <span><%= t.getCupo() %></span>
          </div>
        </div>

        <!-- Imagen opcional -->
        <div class="mt-3">
          <img src="<%= request.getContextPath() %>/htmlhardcode/img/tr_general.jpg"
               class="d-block w-100 rounded" alt="<%= s(t.getNombre()) %>">
        </div>
      </div>
    </div>
  </div>
<%
    } // for
  } // else
%>
</div>
       <!-- IF ES ORGANIZADOR MUESTRO ESTO (ESTE CONSULTANDO LA EDICION QUE SEA) -->
      <!-- Botón para abrir el modal de Alta de Patrocinio (falta conectarlo con la logica para que realmente se haga el alta de ese patrocinio) -->
<button type="button"
        class="btn btn-primary mb-3 w-100"
        data-bs-toggle="modal"
        data-bs-target="#modalAltaPatrocinio">
  Agregar patrocinio
</button>
      <h6 class="mb-2">Patrocinios</h6>
      <!-- logica para obtener patrocinios (esto nos falta ya que necesitamos del servlet de patrocinio) -->

    </aside>
			</div>
		</div>
	</div>
	<!-- contenido de los modals aca -->>
<!--modal Alta Tipo de Registro-->
<jsp:include page="/WEB-INF/templates/modals/AltaTipoRegistro.jsp">
  <jsp:param name="postAction" value="${pageContext.request.contextPath}/ediciones" />
  <jsp:param name="nombreEdicion" value="${nombre}" />
</jsp:include>
<!--  Modal Alta Patrocinio OJO ACA NO LLAMA A /EDICIONES, DEBE REDIRECCIONAR A LA PAGE DE SERVLET PATROCINIO Y HAY QUE VER COMO MANEJAR BIEN AHI EL LINK   -->
<jsp:include page="/WEB-INF/templates/modals/AltaPatrocinio.jsp">
<jsp:param name="postAction" value="${pageContext.request.contextPath}/patrocinios" />
  <jsp:param name="nombreEdicion"  value="${nombre}" />
</jsp:include>
</body>
</html>
