<%@page import="java.net.URLEncoder"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="publisher.DtEvento"%>
<%@ page import="publisher.DtEdicion"%>
<%@ page import="publisher.EstadoEdicion"%>


<%@ page import="java.util.Map"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.Collection"%>
<%@ page import="java.time.LocalDate"%>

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
<style>
  /* Tamaño general de imágenes de eventos */
  .card img {
    object-fit: cover;
    max-height: 220px;
  }

  /* Si el nombre del archivo contiene 'noimage', la imagen se hace más chica */
  .card img[src*="noimage"] {
    max-height: 120px; /* ajustá este valor si querés más o menos chica */
    opacity: 0.85;     /* opcional: la hace visualmente más suave */
  }
</style>
</head>
<body>
	<jsp:include page="/WEB-INF/templates/nav.jsp" />
<div class="container my-4">
  <div class="row">
    <div class="col-12">
				<!--Contenido central aqui-->
				<div class="container">
					<div class="row">
						<div class="col">
							<h1 class="fs-1 fw-bold">Eventos</h1>
						</div>
						<%
						if (request.getSession(false) != null && "organizador".equals(request.getSession(false).getAttribute("rol"))) {
						%>
						<div class="col d-flex justify-content-end align-self-center">
							<button type="button"
								class="btn btn-outline-secondary fw-semibold"
								data-bs-toggle="modal" data-bs-target="#modalAltaEvento">
								+ Evento</button>
						</div>
						<%
						}
						%>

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

				<%
				Map<String, DtEvento> eventos = (Map<String, DtEvento>) request.getAttribute("eventos");
				String categoriaElegida = request.getParameter("cat");
				
				List<DtEvento> eventosFiltrados;
				if (categoriaElegida != null)
					eventosFiltrados = eventos.values().stream().filter(e -> e.getCategorias().contains(categoriaElegida)).toList();
				else
					eventosFiltrados = eventos.values().stream().toList();
				for (DtEvento evento : eventosFiltrados) {
					
					if("ENCURSO".equals(evento.getEstado().toString())){
				%>
				<div class="card mb-3">
					<div class="row g-0 align-items-center">
						<div
							class="d-flex justify-content-center align-items-center h-100 col-md-4">
							<img src="<%= (evento.getImg() == null || evento.getImg() == null || evento.getImg().isEmpty()) 
         								  ? "./media/noimage.png" 
         								  : "data:image/jpeg;base64," + evento.getImg() %>"
								class="img-thumbnail img-fluid">
						</div>
						<div class="col-md-8">
							<div class="card-body">
					        	

								<a href="">
									<h5 class="card-title">
										<%=evento.getNombre()%>
										
									</h5>
								</a>
								
								<p class="card-text"></p>
								<p class="d-inline-flex gap-1">
									<a class="btn btn-primary" data-bs-toggle="collapse"
										href="#ediciones<%=evento.getSigla()%>" role="button"
										aria-expanded="false"> Ver ediciones </a>
									<%
									if (request.getSession(false) != null && "organizador".equals(request.getSession(false).getAttribute("rol"))) {
									%>
									<button class="btn btn-outline-secondary fw-semibold"
										data-bs-toggle="modal" data-bs-target="#modalEdicion"
										data-evento-nombre="<%=evento.getNombre()%>">+
										Edición</button>
									<%
									}
									%>
								</p>
							</div>
						</div>

						<div id="ediciones<%=evento.getSigla()%>" class="collapse">
							<div class="container mb-3">
								<div class="row g-2">

									<%
									List<DtEdicion> ediciones = (List<DtEdicion>) request.getAttribute("ediciones");
									List<DtEdicion> edicionesDelEvento = ediciones.stream().filter(e -> evento.getEdiciones().contains(e.getNombre()))
											.toList();
									List<DtEdicion> edicionesDisponibles;
									if ("organizador".equals(request.getSession(false).getAttribute("rol")))
										edicionesDisponibles = edicionesDelEvento.stream().filter(e -> e.getEstado() == EstadoEdicion.ACEPTADA
										|| e.getNombreOrganizador().equals(request.getSession(false).getAttribute("nickname"))).toList();
									else
										edicionesDisponibles = edicionesDelEvento.stream().filter(e -> e.getEstado() == EstadoEdicion.ACEPTADA).toList();
									for (DtEdicion edicion : edicionesDisponibles) {
									%>
									<div class="col">
										<div class="card" style="width: 18rem;">
											<div class="d-flex justify-content-center align-items-center"
												style="height: 150px;">
												<img src="<%= (edicion == null || edicion.getImg() == null || edicion.getImg().isEmpty()) 
         								  ? "./media/noimage.png" 
         								  : "data:image/jpeg;base64," + edicion.getImg() %>"
													class="img-thumbnail w-75 h-100" alt="No imagen">
											</div>
											<div class="card-body">
												<form action="eventos" method="post">
													<input type="hidden" name="accion" value="consultarEdicion"
														required /> <input type="hidden" name="edicion"
														value="<%=edicion.getNombre()%>" required />

													<h5 class="card-title">
														<button type="submit" class="btn btn-outline-dark"
															id="toastCreacionExitosaBtn">
															<%=edicion.getNombre()%>
															(<%=edicion.getSigla()%>)
															<%
															if (request.getSession(false).getAttribute("nickname").equals(edicion.getNombreOrganizador())) {
															%>
															<%=edicion.getEstado().toString()%>
															<%
															}
															%>
														</button>
													</h5>
												</form>
											</div>
										</div>
									</div>
									<%
									}
									%>

									<%
									if (edicionesDisponibles.isEmpty()) {
									%>
									<div class="col">
										<div class="card text-center border-0 shadow-sm my-3">
											<div class="card-body py-4">
												<h5 class="card-title fw-semibold text-secondary mb-2">
													No hay ediciones disponibles</h5>
												<p class="card-text text-muted mb-3">
													<%
													if ("organizador".equals(request.getSession(false).getAttribute("rol"))) {
													%>
													Todavía no has creado ninguna edición para este evento.
													<%
													} else {
													%>
													Este evento aún no tiene ediciones publicadas.
													<%
													}
													%>
												</p>
												<div class="mt-2">
													<i class="bi bi-calendar2-x text-muted"
														style="font-size: 2.5rem;"></i>
												</div>

												<%
												if ("organizador".equals(request.getSession(false).getAttribute("rol"))) {
												%>
												<div class="mt-4">
													<button class="btn btn-outline-primary fw-semibold"
														data-bs-toggle="modal" data-bs-target="#modalEdicion"
														data-evento-nombre="<%=evento.getNombre()%>">+
														Crear edición</button>
												</div>
												<%
												}
												%>
											</div>
										</div>
									</div>
									<%
}
%>


								</div>
							</div>
						</div>
					</div>
				</div>


				<%
					}
				}
				%>

				<%
				if (eventosFiltrados.isEmpty()) {
				%>
				<div class="card text-center border-0 shadow-sm my-5">
					<div class="card-body py-5">
						<h3 class="card-title fw-semibold text-secondary mb-3">No hay
							eventos disponibles</h3>
						<p class="card-text text-muted fs-5">
							<%
							if (categoriaElegida != null) {
							%>
							Aún no existen eventos en la categoría <span class="fw-bold"><%=categoriaElegida%></span>.
							<%
							} else {
							%>
							Aún no hay eventos registrados en la plataforma.
							<%
							}
							%>
						</p>
						<div class="mt-4">
							<i class="bi bi-calendar-x text-muted" style="font-size: 3rem;"></i>
						</div>
					</div>
				</div>
				<%
				}
				%>




				<div class="col-3">
					<!--CONTENIDO DE LA COLUMNA DERECHA VA ACÁ-->
				</div>
			</div>
		</div>
		<!-- contenido de los modals aca -->

		<%
		if (request.getSession(false) != null && "organizador".equals(request.getSession(false).getAttribute("rol"))) {
		%>

		<!-- Modal Alta de evento aqui -->
		
		<!-- toasti inicia aqui -->
		<div class="toast-container position-fixed bottom-0 end-0 p-3">
			<div id="mainToast"
				class="toast align-items-center text-white border-0" role="alert"
				aria-live="assertive" aria-atomic="true">
				<div class="d-flex">
					<div class="toast-body">
						<%=request.getSession(false).getAttribute("toastMessage") != null
		? request.getSession(false).getAttribute("toastMessage")
		: ""%>
					</div>
					<button type="button" class="btn-close btn-close-white me-2 m-auto"
						data-bs-dismiss="toast" aria-label="Close"></button>
				</div>
			</div>
		</div>
		<!-- toast termina aqui -->
		
		<script>
			const modalFinalizarEvento = document.getElementById('modalFinalizarEvento');
			modalFinalizarEvento.addEventListener('show.bs.modal', function (event) {
			    
			    const button = event.relatedTarget;
			   
			    const nombreEvento = button.getAttribute('data-nombre-evento');
			    
			    const input = modalFinalizarEvento.querySelector('#nombreEventoInput');
			    input.value = nombreEvento;
			});
		</script>
		<!-- MODAL de alta de edicion -->
		
		<%
		}
		%>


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