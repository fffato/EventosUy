<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="java.math.BigDecimal" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="publisher.*" %>
<%@ page import="java.util.Locale" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="java.time.LocalDateTime" %>
<%@ page import="java.time.LocalDate" %>

	<%!
	String html(String s){
	  if (s == null) return "";
	  return s.replace("&","&amp;")
	          .replace("<","&lt;")
	          .replace(">","&gt;")
	          .replace("\"","&quot;")
	          .replace("'","&#39;");
	}
	%>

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
 <link
    href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css"
    rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
	integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
	crossorigin="anonymous"></script>
<title>Eventos UY</title>
</head>
<body>
	<jsp:include page="/WEB-INF/templates/nav.jsp" />
	<div class="container">
	 <%
		 String imagenEdicion = (String)request.getAttribute("imgEdicion");
		 String imagenEvento = (String)request.getAttribute("imgEvento");
		 String imagenOrganizador =(String) request.getAttribute("imgOrganizador");
	    String ok = request.getParameter("ok");
	    String okMsg = request.getParameter("msg");
	    if ("1".equals(ok)) {
	%>
	    <div class="alert alert-success alert-dismissible fade show mt-3" role="alert">
    <%= (okMsg != null && !okMsg.isBlank()) ? html(okMsg) : "Registro creado con éxito." %>
      <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>

    <script>
      setTimeout(() => {
        const al = document.querySelector('.alert.alert-success');
        if (al) al.classList.remove('show');
      }, 5000);
      (function(){
        const url = new URL(location.href);
        url.searchParams.delete('ok');
        url.searchParams.delete('msg');
        history.replaceState({}, "", url);
      })();
    </script>
	 <%
	    }
	 %>
		<div class="row">
			<div class=" gy-3 col-3">
				 <jsp:include page="/WEB-INF/templates/SelectorCategoria.jsp" /> 
			</div>

			<div class="col-6 p-2">
			<div class="py-4">
      <div class="row g-4 align-items-start">
        <!-- Imagen, falta esto -->
        <div class="col-md-4">
          <img src="<%= (imagenEdicion == null || imagenEdicion.isEmpty()) 
              ? "./media/noimage.png" 
              : "data:image/jpeg;base64," + imagenEdicion %>"
               class="card-img-top img-thumbnail" alt="Imagen de la edición">
        </div>

        <!-- Texto y datos funcionan menos fecha alta-->
        <div class="col-md-8">
          <h2 class="mb-3 d-flex align-items-center justify-content-between">
  <span>${nombre}</span>
  <%
    
    String estado = (String) request.getAttribute("estado").toString();
    LocalDate fechaFin = null;
    String fechaFinStr = (String) request.getAttribute("fin");
    if (fechaFinStr != null && !fechaFinStr.isBlank()) {
        java.time.format.DateTimeFormatter fmt = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
        fechaFin = LocalDate.parse(fechaFinStr, fmt);
    }

    String organizadorEdicion = (String) request.getAttribute("organizador");
    String organizadorLogueado = (String) session.getAttribute("nickname");

    boolean mostrarBoton = "aceptada".equalsIgnoreCase(estado)
                           && fechaFin != null
                           && fechaFin.isBefore(LocalDate.now())
                           && organizadorEdicion != null
                           && organizadorEdicion.equalsIgnoreCase(organizadorLogueado);

    if (mostrarBoton) {
  %>
    <button type="button" 
        class="btn btn-outline-secondary border-2 btn-sm" 
        data-bs-toggle="modal" 
        data-bs-target="#modalArchivarEdicion">
  <i class="bi bi-archive-fill text-dark fs-5"></i>
	</button>
    
  <%
    }
  %>
</h2>
          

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
          </div>
          </div>
          <%
Object videoAttr = request.getAttribute("urlVideo");
String videoUrl = null;
boolean hayVideo = false;

if (videoAttr != null && videoAttr instanceof String) {
    String raw = ((String) videoAttr).trim();

    // ACA VOY A CHEQUEAR LA URL, primero veo que no este vacia.
    if (!raw.isEmpty()) {
        // intento hacer un link valido
        if (raw.contains("youtube.com/watch?v=")) {
            String videoId = raw.substring(raw.indexOf("watch?v=") + 8);
            int amp = videoId.indexOf('&');
            if (amp != -1) videoId = videoId.substring(0, amp);
            videoUrl = "https://www.youtube.com/embed/" + videoId;
        } else if (raw.contains("youtu.be/")) {
            String videoId = raw.substring(raw.indexOf("youtu.be/") + 9);
            int q = videoId.indexOf('?');
            if (q != -1) videoId = videoId.substring(0, q);
            videoUrl = "https://www.youtube.com/embed/" + videoId;
        } else if (raw.startsWith("https://www.youtube.com/embed/")
                || raw.startsWith("https://www.youtube-nocookie.com/embed/")) {
            videoUrl = raw;
        }

        // Validamos que realmente sea un link embebible
        if (videoUrl != null &&
           (videoUrl.startsWith("https://www.youtube.com/embed/")
         || videoUrl.startsWith("https://www.youtube-nocookie.com/embed/"))) {
            hayVideo = true;
        }
    }
}
%>

<% if (hayVideo) { %>
    <div class="mt-4">
    <div class="ratio ratio-16x9">
    <div class="text-muted small fw-semibold mb-2 d-flex align-items-center" style="letter-spacing: .02em;">
      <i class="bi bi-play-btn-fill me-2"></i> Video de la edición
    </div>
      <iframe
        src="<%= videoUrl %>"
        title="Video de la edición"
        style="border:0;"
        allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
        allowfullscreen>
      </iframe>
    </div>
  </div>
<% } %>
		<%
		  boolean listarRegistros = Boolean.TRUE.equals(request.getAttribute("listarRegistros"));
		  boolean detallarRegistro = Boolean.TRUE.equals(request.getAttribute("detallarRegistro"));
          boolean mostrarRegistrar  = Boolean.TRUE.equals(request.getAttribute("mostrarRegistrar"));

		  @SuppressWarnings("unchecked")
		  List<DtRegistro> registros = (List<DtRegistro>) request.getAttribute("registros");
		  DtRegistro miRegistro = (DtRegistro) request.getAttribute("miRegistro");
		  Map<Integer, DtTipoRegistro> tiposRegistro = (Map<Integer,DtTipoRegistro>)request.getAttribute("tiposRegistro");
		  DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		%>

		<!-- asistente NO registrado registrarse -->
              <% if (mostrarRegistrar) { %>
                <button class="btn btn-primary fw-semibold ms-2 mt-4"
                        type="button"
                        data-bs-toggle="modal"
                        data-bs-target="#modalRegistroAedicion">
                  Registrarse a la edición
                </button>
              <% } %>
	       
	      
	      <!-- organizador de la edicion, cambio para que no tenga boton el listado -->
	      <% if (listarRegistros) { %>
		  <section class="mt-4">
		    <h5 class="mb-3">Listado de registros</h5>
		
		    <% if (registros == null || registros.isEmpty()) { %>
		      <p class="mb-0 text-body-secondary">No hay registros en esta edición.</p>
		    <% } else { %>
		      <ul class="list-group">
		        <% for (DtRegistro r : registros) { %>
		          <li class="list-group-item">
		            <div><strong>Usuario:</strong> <%= r.getNicknameAsistente() %></div>
		            <div><strong>Tipo:</strong> <%= tiposRegistro.get(r.getIdTipoRegistro()).getNombre() %></div>
		            <div><strong>Fecha:</strong> <%= LocalDateTime.parse(r.getFecha()).format(formatter) %></div>
		          </li>
		        <% } %>
		      </ul>
		    <% } %>
		  </section>
		<% } %>
	      
	      <!-- asistente registrado a la edicion, cambio para que no tenga boton los detalles -->
	      <% if (detallarRegistro && miRegistro != null) { %>
		  <section class="mt-4">
		    <h5 class="mb-3">Detalles de mi registro</h5>
		
		    <div class="p-3 border rounded bg-light">
		      <p class="mb-2"><strong>Usuario:</strong> <%= miRegistro.getNicknameAsistente() %></p>
		      <p class="mb-2"><strong>Fecha de registro:</strong> <%= LocalDateTime.parse(miRegistro.getFecha()).format(formatter) %></p>
		      <p class="mb-2"><strong>Tipo de registro:</strong> <%= tiposRegistro.get(miRegistro.getIdTipoRegistro()).getNombre() %></p>
			  <p class="mb-2"><strong>Asistencia:</strong> <%= (miRegistro.isAsistencia())?"SI":"NO" %></p>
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
		  </section>
		<% } %>
		
	    </div>
			</div>

			<div class="col-3">
			<aside class="p-3 border rounded bg-light h-100">

      <!-- evento funciona -->
      <div class="mb-3">
        <div class="fw-bold small text-uppercase text-muted">Evento</div>
        <div class="d-flex align-items-center mt-2">
          <img src="<%= (imagenEvento == null || imagenEvento.isEmpty()) 
              ? "./media/noimage.png" 
              : "data:image/jpeg;base64," + imagenEvento %>"
               alt="Evento" class="rounded me-2" width="48" height="48">
          <div>${evento}</div>
        </div>
      </div>

      <!-- organizador funciona -->
      <div class="mb-3">
        <div class="fw-bold small text-uppercase text-muted">Organizador</div>
        <div class="d-flex align-items-center mt-2">
          <img src="<%= (imagenOrganizador == null || imagenOrganizador.isEmpty()) 
              ? "./media/noimage.png" 
              : "data:image/jpeg;base64," + imagenOrganizador %>"
               alt="Organizador" class="rounded me-2" width="48" height="48">
          <div>${organizador}</div>
        </div>
      </div>

      <hr class="my-3">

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
<div class="d-flex align-items-center justify-content-between mb-2">
  <h6 class="mb-0">Tipos de registro</h6>
  <% if (listarRegistros) { %>
    <button type="button"
            class="btn btn-sm btn-outline-primary rounded-2 d-inline-flex align-items-center justify-content-center p-0"
            style="width: 32px; height: 32px;"
            title="Agregar tipo de registro"
            data-bs-toggle="modal"
            data-bs-target="#modalAltaTipoRegistro">
      <i class="bi bi-plus-lg" aria-hidden="true"></i>
      <span class="visually-hidden">Agregar</span>
    </button>
  <% } %>
</div>


<div class="list-group mb-3">
<%
  List<DtTipoRegistro> tipos = (List<DtTipoRegistro>) request.getAttribute("tipos");


  if (tipos == null || tipos.isEmpty()) {
%>
  <div class="text-body-secondary small">
    No hay tipos de registro para esta edición.
  </div>
<%
  } else {
    for (int recorrer = 0; recorrer < tipos.size(); recorrer++) {
      DtTipoRegistro t = tipos.get(recorrer);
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
     
      <!-- logica para obtener patrocinios (esto nos falta ya que necesitamos del servlet de patrocinio) -->
      <div class="d-flex align-items-center justify-content-between mb-2">
  <h6 class="mb-0">Patrocinios</h6>
  <% if (listarRegistros) { %>
    <button type="button"
            class="btn btn-sm btn-outline-primary rounded-2 d-inline-flex align-items-center justify-content-center p-0"
            style="width: 32px; height: 32px;"
            title="Agregar patrocinio"
            data-bs-toggle="modal"
            data-bs-target="#modalAltaPatrocinio">
      <i class="bi bi-plus-lg" aria-hidden="true"></i>
      <span class="visually-hidden">Agregar</span>
    </button>
  <% } %>
</div>


<div class="list-group mb-3">
<%
  @SuppressWarnings("unchecked")
  List<DtPatrocinio> pats = (List<DtPatrocinio>) request.getAttribute("patrocinios");
  if (pats == null || pats.isEmpty()) {
%>
  <div class="text-body-secondary small">
    No hay patrocinios para esta edición.
  </div>
<%
  } else {
    for (int i = 0; i < pats.size(); i++) {
      DtPatrocinio p = pats.get(i);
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
            <% DtInstitucionArray array = (DtInstitucionArray) request.getAttribute("instituciones");
            DtInstitucion institucion = null;
            for (DtInstitucion inst : (List<DtInstitucion>) array.getItem())
            	    if (inst.getNombre().equals(p.getNombreInstitucion())) {
            	    	institucion = inst;
            	        break;
            	    } 
            %>
         <img
      src="<%= (institucion == null || institucion.getImg64() == null || institucion.getImg64().isEmpty()) 
           ? "./media/noimage.png" 
           : "data:image/png;base64," + institucion.getImg64() %>"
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
            <span class="fw-semibold">Tipo de registro :</span>
            <%
            int idTipo = p.getIdTipoRegistro();
            DtTipoRegistro tipo = tiposRegistro.get(idTipo);
            String nombreTipo = tipo.getNombre();
            %>
            <span><%= nombreTipo %></span>
          </div>
          
          <div class="col-12">
            <span class="fw-semibold">Fecha:</span>
            <span><%= LocalDate.parse(p.getFecha()).format(formatter) %></span>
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

    </aside>
			</div>
		</div>
	</div>
	
	<!-- contenido de los modals aca -->
	
	
	<!-- Modal archivar edicion -->
<div class="modal fade" id="modalArchivarEdicion" tabindex="-1" aria-labelledby="modalArchivarLabel" aria-hidden="true">
  <div class="modal-dialog">
    <div class="modal-content">
      <form method="post" action="${pageContext.request.contextPath}/ediciones">
        <input type="hidden" name="action" value="archivarEdicion" />
        <input type="hidden" name="edicionNombre" value="${nombre}" />
        <div class="modal-header">
          <h5 class="modal-title" id="modalArchivarLabel">Confirmar archivo</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
        </div>
        <div class="modal-body">
          ¿Está seguro que desea archivar esta edición?
        </div>
        <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
          <button type="submit" class="btn btn-danger">Archivar</button>
        </div>
      </form>
    </div>
  </div>
</div>
	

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
  if (p.get('openModal') === '1') {
	const el = document.getElementById('modalRegistroAedicion');
	if (el) new bootstrap.Modal(el).show();
  }
  

});
</script>
</body>
</html>

