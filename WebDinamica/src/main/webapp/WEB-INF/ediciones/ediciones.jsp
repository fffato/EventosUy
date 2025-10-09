<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="datatypes.DTTipoRegistro" %>
<%@ page import="java.math.BigDecimal" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>
<%@ page import="datatypes.DTRegistro" %>
<%@ page import="datatypes.DTPatrocinio" %>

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
          <img src="${pageContext.request.contextPath}/media/${imgEdicion}"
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

            <dt class="col-sm-3">Fecha alta</dt>
            <dd class="col-sm-9">${fechaAlta}</dd>
          </dl>

		<%
		  boolean listarRegistros = Boolean.TRUE.equals(request.getAttribute("listarRegistros"));
		  boolean detallarRegistro = Boolean.TRUE.equals(request.getAttribute("detallarRegistro"));
		  boolean listarPatrocinios = Boolean.TRUE.equals(request.getAttribute("listarPatrocinios"));
          boolean mostrarRegistrar  = Boolean.TRUE.equals(request.getAttribute("mostrarRegistrar"));

		  @SuppressWarnings("unchecked")
		  List<DTRegistro> registros = (List<DTRegistro>) request.getAttribute("registros");
		  DTRegistro miRegistro = (DTRegistro) request.getAttribute("miRegistro");
		%>


		<% if (listarRegistros) { %>
		  <button class="btn btn-secondary fw-semibold ms-2 mt-4"
		          type="button"
		          data-bs-toggle="collapse"
		          data-bs-target="#listadoRegistros"
		          aria-expanded="false"
		          aria-controls="listadoRegistros">
		    Ver listado de registros
		  </button>

		<div class="collapse mt-3" id="listadoRegistros">
		  <div class="p-3 border rounded bg-light">
		    <% if (registros == null || registros.isEmpty()) { %>
		      <p class="mb-0 text-body-secondary">No hay registros en esta edición.</p>
		    <% } else { %>
		      <ul class="list-group">
		        <% for (DTRegistro r : registros) { %>
		          <li class="list-group-item">
		            <div><strong>Usuario:</strong> <%= r.getNicknameAsistente() %></div>
		            <div><strong>Tipo:</strong> <%= r.getIdTipoRegistro() %></div>
		            <div><strong>Fecha:</strong> <%= r.getFecha() %></div>
		          </li>
		        <% } %>  
		      </ul>
		    <% } %>    
		  </div>
		</div>
		<% } %>



		<% if (detallarRegistro && miRegistro != null) { %>
		  <button class="btn btn-secondary fw-semibold ms-2 mt-4"
		          type="button"
		          data-bs-toggle="collapse"
		          data-bs-target="#detalleMiRegistro"
		          aria-expanded="false"
		          aria-controls="detalleMiRegistro">
		    Detalles del registro
		  </button>
		
		  <div class="collapse mt-3" id="detalleMiRegistro">
		    <div class="p-3 border rounded bg-light">
		      <p class="mb-2"><strong>Usuario:</strong> <%= miRegistro.getNicknameAsistente() %></p>
		      <p class="mb-2"><strong>Fecha de registro:</strong> <%= miRegistro.getFecha() %></p>
		      <p class="mb-2"><strong>Tipo de registro:</strong> <%= miRegistro.getIdTipoRegistro() %></p>
		      
		<%
		  boolean esPatro = false;
		  try { esPatro = (miRegistro.getIdPatrocinio() != -1); } catch (Exception ignore) {}
		  java.math.BigDecimal costoMostrar = esPatro
		      ? java.math.BigDecimal.ZERO
		      : (miRegistro.getCosto() == null ? java.math.BigDecimal.ZERO : miRegistro.getCosto());
		%>
		<p class="mb-0">
		  <strong>Costo:</strong> $<%= costoMostrar.toPlainString() %>
		  <% if (esPatro) { %>
		    <span class="badge text-bg-success ms-2">Patrocinado</span>
		  <% } %>
		</p>
		
		
		    </div>
		  </div>
		<% } %>
		
		<!-- asistente NO registrado registrarse -->
              <% if (mostrarRegistrar) { %>
                <button class="btn btn-primary fw-semibold ms-2 mt-4"
                        type="button"
                        data-bs-toggle="modal"
                        data-bs-target="#modalRegistroAedicion">
                  Registrarse a la edición
                </button>
              <% } %>

  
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
          <img src="${pageContext.request.contextPath}/media/${imgEvento}"
               alt="Evento" class="rounded me-2" width="48" height="48">
          <div>${evento}</div>
        </div>
      </div>

      <!-- organizador funciona -->
      <div class="mb-3">
        <div class="fw-bold small text-uppercase text-muted">Organizador</div>
        <div class="d-flex align-items-center mt-2">
          <img src="${pageContext.request.contextPath}/media/${imgOrganizador}"
               alt="Organizador" class="rounded me-2" width="48" height="48">
          <div>${organizador}</div>
        </div>
      </div>

      <hr class="my-3">
      <% if (listarRegistros) { %>
      <!-- IF ES ORGANIZADOR Y A SU VEZ ESTA CONSULTANDO SU PROPIA EDICION MUESTRO ESTE BOTON, SINO NO -->
     <!-- Botón para abrir el modal de alta tipo de registro -->
<button type="button" class="btn btn-primary mb-3" data-bs-toggle="modal" data-bs-target="#modalAltaTipoRegistro">
        Agregar nuevo tipo de Registro
      </button>
      	<% } %>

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

<<<<<<< HEAD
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
    <span class="fw-semibold">Id:</span>
    <span><%= s(t.getId()) %></span> 
  </div>
  <div class="col-sm-6">
    <span class="fw-semibold">Cupo:</span>
    <span><%= t.getCupo() %></span>
  </div>
  <div class="col-sm-6">
    <span class="fw-semibold">Costo</span>
    <span> $<%= money(t.getCosto()) %></span>
  </div>
</div>
       

        
      </div>
    </div>
  </div>
<%
    } // for
  } // else
%>
</div>
 <% if (listarPatrocinios) { %>
       <!-- IF ES ORGANIZADOR MUESTRO ESTO (ESTE CONSULTANDO LA EDICION QUE SEA) -->
      <!-- Botón para abrir el modal de Alta de Patrocinio (falta conectarlo con la logica para que realmente se haga el alta de ese patrocinio) -->
<button type="button"
        class="btn btn-primary mb-3 w-100"
        data-bs-toggle="modal"
        data-bs-target="#modalAltaPatrocinio">
  Agregar patrocinio
</button>
	<% } %>
     
      <!-- logica para obtener patrocinios (esto nos falta ya que necesitamos del servlet de patrocinio) -->
<<<<<<< HEAD
      <h6 class="mb-2">Patrocinios</h6>

<div class="list-group mb-3">
<%
  @SuppressWarnings("unchecked")
  List<DTPatrocinio> pats = (List<DTPatrocinio>) request.getAttribute("patrocinios");

  if (pats == null || pats.isEmpty()) {
%>
  <div class="text-body-secondary small">
    No hay patrocinios para esta edición.
  </div>
<%
  } else {
    for (int i = 0; i < pats.size(); i++) {
      DTPatrocinio p = pats.get(i);
      String collapseId = "pat-" + i;
%>
  <!-- Ítem que abre/cierra el detalle -->
  <a class="list-group-item list-group-item-action"
     data-bs-toggle="collapse" href="#<%= collapseId %>" aria-expanded="false">
    <%= s(p.getNombreInstitucion()) %> 
  </a>

  <!-- Detalle del patrocinio -->
  <div class="collapse mt-2" id="<%= collapseId %>">
    <div class="card shadow-sm">
      <div class="card-body">
        <div class="row g-3 align-items-start" style="overflow: visible;">
        <div class="col-12 col-md-8">
            <span class="fw-semibold">Institución:</span>
            <span><%= s(p.getNombreInstitucion()) %></span>
          </div>
           <div class="col-12 col-md-4">
            <% DTInstitucion institucion;
            for (DTInstitucion inst : (List<DTInstitucion>) request.getAttribute("instituciones"))
            	    if (inst.getNombre().equals(p.getNombreInstitucion())) {
            	        institucion = inst;
            	        break;
            	    } 
            %>
         <img
      src="./media/<%= institucion.getImg() %>"
      class="img-fluid img-thumbnail"
      style="max-width: 100%; height: auto; object-fit: contain; background: #fff;">
  </div>
        
          
          <div class="col-12">
            <span class="fw-semibold">Nivel:</span>
            <span><%= s(p.getNivel()) %></span>
          </div>
          <div class="col-12">
            <span class="fw-semibold">Aporte:</span>
            <span>$<%= money(p.getAporte()) %></span>
          </div>
          <div class="col-12">
            <span class="fw-semibold">Cupos gratuitos:</span>
            <span><%= p.getMaxEntradasPatrocinadas() %></span>
          </div>
          <div class="col-12">
            <span class="fw-semibold">Código:</span>
            <span><%= s(p.getCodigoPromocional()) %></span>
          </div>
          <div class="col-12">
            <span class="fw-semibold">Tipo de registro (ID):</span>
            <span><%= p.getId() %></span>
          </div>
          
        </div>

        <!-- Imagen opcional (igual que tu estático) -->
        <div class="mt-3">
          <img src="<%= request.getContextPath() %>/htmlhardcode/img/tr_general.jpg"
               class="d-block w-100 rounded" alt="<%= s(t.getNombre()) %>">
        </div>
      </div>
<<<<<<< HEAD
    </div>
  </div>
<%
    } // for
  } // else
%>
</div>
||||||| parent of e2dfabe (ediciones jsp cambios para que funcionen correctamente ambos modals)
=======
      <h6 class="mb-2">Patrocinios</h6>

<div class="list-group mb-3">
<%
  @SuppressWarnings("unchecked")
  List<DTPatrocinio> pats = (List<DTPatrocinio>) request.getAttribute("patrocinios");

  if (pats == null || pats.isEmpty()) {
%>
  <div class="text-body-secondary small">
    No hay patrocinios para esta edición.
  </div>
<%
  } else {
    for (int i = 0; i < pats.size(); i++) {
      DTPatrocinio p = pats.get(i);
      String collapseId = "pat-" + i;
%>
  <!-- Ítem que abre/cierra el detalle -->
  <a class="list-group-item list-group-item-action"
     data-bs-toggle="collapse" href="#<%= collapseId %>" aria-expanded="false">
    <%= s(p.getNombreInstitucion()) %> 
  </a>

  <!-- Detalle del patrocinio -->
  <div class="collapse mt-2" id="<%= collapseId %>">
    <div class="card shadow-sm">
      <div class="card-body">
        <div class="row g-2">
          <div class="col-12">
            <span class="fw-semibold">Institución:</span>
            <span><%= s(p.getNombreInstitucion()) %></span>
          </div>
          <div class="col-12">
            <span class="fw-semibold">Nivel:</span>
            <span><%= s(p.getNivel()) %></span>
          </div>
          <div class="col-12">
            <span class="fw-semibold">Aporte:</span>
            <span>$<%= money(p.getAporte()) %></span>
          </div>
          <div class="col-12">
            <span class="fw-semibold">Cupos gratuitos:</span>
            <span><%= p.getMaxEntradasPatrocinadas() %></span>
          </div>
          <div class="col-12">
            <span class="fw-semibold">Código:</span>
            <span><%= s(p.getCodigoPromocional()) %></span>
          </div>
          <div class="col-12">
            <span class="fw-semibold">Tipo de registro (ID):</span>
            <span><%= p.getId() %></span>
          </div>
        </div>
      </div>
    </div>
  </div>
<%
    } // for
  } // else
%>
</div>
>>>>>>> e2dfabe (ediciones jsp cambios para que funcionen correctamente ambos modals)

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
<jsp:param name="postAction" value="${pageContext.request.contextPath}/ediciones" />
  <jsp:param name="nombreEdicion"  value="${nombre}" />
</jsp:include>


<!-- Modal Registro a Edición -->
  <jsp:include page="/WEB-INF/templates/modals/AltaRegistroAEdicion.jsp">
    <jsp:param name="postActionRegistro" value="${pageContext.request.contextPath}/ediciones" />
    <jsp:param name="nombreEdicionRegistro" value="${nombre}" />
  </jsp:include>

<script>
document.addEventListener('DOMContentLoaded', () => {
  const p = new URLSearchParams(location.search);
  if (p.get('openModalTR') === '1') {
    const el = document.getElementById('modalAltaTipoRegistro');
    if (el) new bootstrap.Modal(el).show();
  }
  if (p.get('openModalPat') === '1') {
    const el = document.getElementById('modalAltaPatrocinio');
    if (el) new bootstrap.Modal(el).show();
  }
});
</script>
</body>
</html>

