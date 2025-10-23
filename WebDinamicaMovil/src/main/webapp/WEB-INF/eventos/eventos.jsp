
<%@page import="java.net.URLEncoder"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="datatypes.DTEvento"%>
<%@ page import="datatypes.DTEdicion"%>
<%@ page import="datatypes.EstadoEdicion"%>


<%@ page import="java.util.Map"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.Collection"%>
<%@ page import="java.time.LocalDate"%>
<%@ page import="java.util.HashMap" %>
<%@ page import="java.net.URLEncoder"%>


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
	
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
<title>Eventos UY</title>
</head>
<body>
	<jsp:include page="/WEB-INF/templates/nav.jsp" />
	
	<div class="container">
		<div class="row">
			<div class="col-12 col-md-9 p-2">

				<!--Contenido central aqui-->
				<div class="container">
					<div class="row">
						<div class="col">
							<h1 class="fs-1 fw-bold">Ediciones</h1>
						</div>
					</div>

					<%
					if (request.getParameter("succ") != null && !request.getParameter("succ").equals("")) {
					%>
					<div class="alert alert-success" role="alert" id="alertaExito">
						<%=request.getParameter("succ")%>
					</div>
					<script>
								    setTimeout(() => {
								      const alerta = document.getElementById("alertaExito");
								      if (alerta) {
								        alerta.style.transition = "opacity 0.8s ease";
								        alerta.style.opacity = "0";
								        setTimeout(() => alerta.remove(), 800); // elimina del DOM tras desvanecerse
								      }
								    }, 3000);
	 						 	</script>

					<%
					}
					%>

					<%
					if (request.getParameter("err") != null && !request.getParameter("err").equals("")) {
					%>
					<div class="alert alert-danger" role="alert" id="alertaError">
						<%=request.getParameter("err")%>
					</div>
					<script>
								    setTimeout(() => {
								      const alerta = document.getElementById("alertaError");
								      if (alerta) {
								        alerta.style.transition = "opacity 0.8s ease";
								        alerta.style.opacity = "0";
								        setTimeout(() => alerta.remove(), 800); // elimina del DOM tras desvanecerse
								      }
								    }, 3000);
	 						 	</script>

					<%
					}
					%>
				</div>

				<div class="container">

  <%
    // Tomamos las ediciones que ya carga el servlet en doGet
    List<DTEdicion> ediciones = (List<DTEdicion>) request.getAttribute("ediciones");
    if (ediciones == null || ediciones.isEmpty()) {
  %>
    <!-- Cartel cuando NO hay ediciones -->
    <div class="card text-center border-0 shadow-sm my-5">
      <div class="card-body py-5">
        <h3 class="card-title fw-semibold text-secondary mb-3">No hay ediciones disponibles</h3>
        <p class="card-text text-muted fs-5">Aún no hay ediciones registradas en la plataforma.</p>
        <div class="mt-4">
          <i class="bi bi-calendar-x text-muted" style="font-size: 3rem;"></i>
        </div>
      </div>
    </div>
  <%
    } else {
  %>
    <!-- Grid de EDICIONES: imagen + nombre -->
    <!-- Lista vertical: una edición debajo de la otra -->
<div class="d-flex flex-column gap-3 my-2">
  <%
  // Traigo lo que pasa el servlet
  List<DTEdicion> edicion = (List<DTEdicion>) request.getAttribute("ediciones");
  Map<String, DTEvento> eventos = (Map<String, DTEvento>) request.getAttribute("eventos");

  // Índice por nombre de edición para lookup O(1)
  Map<String, DTEdicion> edicionByNombre = new HashMap<>();
  if (edicion != null) {
    for (DTEdicion ed : edicion) {
      edicionByNombre.put(ed.getNombre(), ed);
    }
  }

  boolean hayEdiciones = false;
%>


<div class="d-flex flex-column gap-3 my-2">
<%
  if (eventos != null && !eventos.isEmpty()) {
    for (DTEvento evento : eventos.values()) {
      // Por si alguna implementación devuelve null
      if (evento.getEdiciones() == null) continue;

      for (String nombreEd : evento.getEdiciones()) {
        DTEdicion ed = edicionByNombre.get(nombreEd);
        if (ed == null) continue; // puede pasar si no está en la lista global

        hayEdiciones = true;
%> 
<a class="text-decoration-none text-reset"
   href="<%= request.getContextPath() %>/ediciones?ed=<%= URLEncoder.encode(ed.getNombre(), "UTF-8") %>">  
        <div class="card shadow-sm"> 
          <div class="row g-0 align-items-center">
            <div class="col-auto p-3">
              <img src="./media/<%= ed.getImg() %>"
                   class="img-thumbnail"
                   style="width:160px; height:120px; object-fit:cover;"
                   alt="Imagen de la edición">
            </div>
            <div class="col">
              <div class="card-body">
                <h5 class="card-title mb-1"><%= ed.getNombre() %></h5>
                <p class="card-text text-muted mb-0">
                  Evento: <%= evento.getNombre() %>
                </p>
              </div>
            </div>
          </div>
        </div>
<%
      } // fin for ediciones del evento
    }   // fin for eventos
  }

  if (!hayEdiciones) {
%>
    <div class="card text-center border-0 shadow-sm my-5">
      <div class="card-body py-5">
        <h3 class="card-title fw-semibold text-secondary mb-3">No hay ediciones disponibles</h3>
        <p class="card-text text-muted fs-5">Aún no hay ediciones registradas en la plataforma.</p>
        <div class="mt-4">
          <i class="bi bi-calendar-x text-muted" style="font-size:3rem;"></i>
        </div>
      </div>
    </div>
<%
  }
%>
</div>
</div>
  <%
    } // fin else
  %>
</div>



				
			</div>
		</div>
		<!-- contenido de los modals aca -->

		
		


		<script>
		  document.addEventListener("DOMContentLoaded", () => {
		    const message = "<%=request.getAttribute("toastMessage")%>";
		    const type = "<%=request.getAttribute("toastType")%>";
		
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
		  
		  const modalEdicion = document.getElementById('modalEdicion');
		  modalEdicion.addEventListener('show.bs.modal', event => {
		      const button = event.relatedTarget;
		      const nombre = button.getAttribute('data-evento-nombre');
		      modalEdicion.querySelector('#eventoNombre').value = nombre;
		  });
		  
		  const forms = document.querySelectorAll('.needs-validation')

		  Array.from(forms).forEach(form => {
		    form.addEventListener('submit', event => {
		      if (!form.checkValidity()) {
		        event.preventDefault()
		        event.stopPropagation()
		      }

		      form.classList.add('was-validated')
		    }, false)
		  })
		  
		  document.addEventListener("DOMContentLoaded", () => {
    // Validación para categorías en el formulario de alta de evento
    const formAltaEvento = document.getElementById("altaEventoForm");
    const fieldsetCategoriasEvento = document.getElementById("fieldsetCategoriasEvento");
    const categoriasInput = fieldsetCategoriasEvento.querySelectorAll('input[name="categorias"]');
    
    formAltaEvento.addEventListener("submit", (e) => {
        let categoriasSeleccionadas = Array.from(categoriasInput).filter(input => input.checked);
        
        // Si no se selecciona ninguna categoría, mostrar un mensaje de error
        if (categoriasSeleccionadas.length === 0) {
            e.preventDefault(); // Previene el envío del formulario
            document.getElementById("categoriasFeedback").style.display = "block";
        } else {
            document.getElementById("categoriasFeedback").style.display = "none";
        }
    });

    // Validación para fechas en el formulario de alta de edición
    const formEdicion = document.getElementById("formEdicion");
    const inputFechaInicio = document.getElementById("inicio");
    const inputFechaFin = document.getElementById("fin");

    formEdicion.addEventListener("submit", (e) => {
        const fechaInicio = new Date(inputFechaInicio.value);
        const fechaFin = new Date(inputFechaFin.value);
        
        // Verifica que la fecha de inicio sea anterior a la fecha de fin
        if (fechaInicio > fechaFin) {
            e.preventDefault(); // Previene el envío del formulario
            document.getElementById("finFeedback").style.display = "block";
            document.getElementById("inicioFeedback").style.display = "block";
        } else {
            document.getElementById("finFeedback").style.display = "none";
            document.getElementById("inicioFeedback").style.display = "none";
    	}
    });
});

		  
		  
	</script>
</body>
</html>
