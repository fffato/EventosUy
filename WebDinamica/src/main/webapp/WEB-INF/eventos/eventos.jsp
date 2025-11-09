<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="java.net.URLEncoder"%>
<%@ page import="publisher.DtEvento"%>
<%@ page import="publisher.DtEdicion"%>
<%@ page import="publisher.EstadoEdicion"%>

<%@ page import="java.util.Map"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.Collection"%>
<%@ page import="java.time.LocalDate"%>
<%@ page import="java.util.Collections, java.util.LinkedHashMap" %>
<%@ page import="java.util.stream.Collectors" %>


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
			<div class=" gy-3 col-3">
				<jsp:include page="/WEB-INF/templates/SelectorCategoria.jsp" />
                <jsp:include page="/WEB-INF/templates/EventosHot.jsp" />
			</div>
			<div class="col-6 p-2">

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
				
				List<DtEvento> eventosLista = (List<DtEvento>) request.getAttribute("eventos");
				String categoriaElegida = request.getParameter("cat");
			
				List<DtEvento> eventosFiltrados = Collections.emptyList();
				if (eventosLista != null) {
				   if (categoriaElegida != null && !categoriaElegida.isEmpty()) {
				      eventosFiltrados = eventosLista.stream().filter(e -> e.getCategorias() != null && e.getCategorias().contains(categoriaElegida)).toList();
				    } else {
				        eventosFiltrados = eventosLista;
				    }
				}
				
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


								<%if ("organizador".equals(request.getSession(false).getAttribute("rol"))){ %>

								<button type="button"
					                class="btn btn-sm btn-outline-primary rounded-2 d-inline-flex align-items-center justify-content-center p-0 position-absolute top-0 end-0 m-2"
					                style="width: 32px; height: 32px;"
					                title="Finalizar Evento"
					                data-bs-toggle="modal"
					                data-bs-target="#modalFinalizarEvento"data-nombre-evento="<%= evento.getNombre() %>">
						            <i class="bi bi-dash-lg" aria-hidden="true"></i>
						            <span class="visually-hidden">Agregar</span>
					        	</button>

					        	<%} %>
					        	

								<a href="">
									<h5 class="card-title">
										<%=evento.getNombre()%>
										(<%=evento.getSigla()%>)
									</h5>
								</a>
								
								<p class="card-text"><%=evento.getDescripcion()%></p>
								<p class="card-text">
									<small class="text-body-secondary"> <%
									 for (String categoria : evento.getCategorias()) {
									 %> <%=categoria.toString()%> <%
									 }
									 %>

									</small><br>
									<%
									String fString = evento.getFechaAlta();
									LocalDate f = null;
									if (fString != null && !fString.isEmpty()) {
									    // compatible con el DateTimeFormatter.ISO_DATE del adapter
									    f = LocalDate.parse(fString);
									}
									%>
									
									<% if (f != null) { %>
									<small class="text-body-secondary">Creado el <%=f.getDayOfMonth()%>/<%=f.getMonthValue()%>/<%=f.getYear()%></small>
									<% } %>
								</p>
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
		<div class="modal fade" id="modalAltaEvento" data-bs-backdrop="static"
			data-bs-keyboard="false" tabindex="-1"
			aria-labelledby="staticBackdropLabel" aria-hidden="true">
			<div
				class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
				<div class="modal-content">
					<div class="modal-header">
						<h1 class="modal-title fs-5" id="staticBackdropLabel">Crear
							Evento</h1>
						<button type="button" class="btn-close" data-bs-dismiss="modal"
							aria-label="Close"></button>
					</div>
					<div class="modal-body">


						<form action="eventos" method="post" id="altaEventoForm"
							class="needs-validation" enctype="multipart/form-data" novalidate>
							<input type="hidden" name="accion" value="altaEvento" required />
							<!-- Nombre (único en la plataforma) -->
							<div class="mb-3">
								<label for="nombre" class="form-label">Nombre <span
									class="text-danger">(único)</span></label> <input type="text"
									class="form-control" id="nombreEvento" name="nombre" required
									minlength="2" placeholder="Nombre único en la plataforma">
								<div class="invalid-feedback" id="nombreEventoFeedback">El
									nombre no puede ser vacio.</div>
							</div>


							<!-- Sigla -->
							<div class="mb-3">
								<label for="sigla" class="form-label">Sigla</label> <input
									type="text" class="form-control" id="siglaEvento" name="sigla"
									placeholder="Sigla (ej: ABC)" required />
								<div class="invalid-feedback">La sigla no puede ser vacia.</div>
							</div>


							<!-- Descripción -->
							<div class="mb-3">
								<label for="descripcion" class="form-label">Descripción</label>
								<textarea class="form-control" id="descripcionEvento"
									name="descripcion" rows="4" placeholder="Descripción breve..."
									required></textarea>
								<div class="invalid-feedback">La descripcion no puede ser
									vacia.</div>
							</div>


							<!-- Categorías (al menos una) -->
							<fieldset id="fieldsetCategoriasEvento" class="mb-3">
								<legend class="col-form-label">
									Categorías <span class="text-danger">(elige al menos
										una)</span>
								</legend>
								<div class="d-grid gap-2 overflow-auto pe-2"
									style="grid-template-columns: repeat(2, 1fr); max-height: 15rem;">
									<%
									for (String categoria : (List<String>) request.getAttribute("categorias")) {
									%>
									<div class="form-check">
										<input class="form-check-input categoria" type="checkbox"
											value="<%=categoria.toString()%>" id="cat-educacion"
											name="categorias"> <label class="form-check-label"
											for="cat-educacion"><%=categoria.toString()%></label>
									</div>
									<%
									}
									%>

								</div>

								<div class="invalid-feedback d-block" id="categoriasFeedback"
									style="display: none;">Selecciona al menos una categoría.</div>
							</fieldset>


							<!-- Imagen (opcional) -->
							<div class="mb-3">
								<label for="imagen" class="form-label">Imagen (opcional)</label>
								<input class="form-control" type="file" id="imagen"
									name="imagen" accept="image/*">
								<div class="form-text">Formatos admitidos: JPG/PNG. Máx:
									1MB.</div>
								<div class="mt-2">
									<img id="preview" class="img-preview d-none rounded border"
										alt="Vista previa de la imagen">
								</div>
							</div>
							<div class="modal-footer">
								<button type="button" class="btn btn-secondary"
									data-bs-dismiss="modal">Cancelar</button>
								<button type="submit" class="btn btn-primary"
									id="toastCreacionExitosaBtn">Aceptar</button>
							</div>
						</form>
					</div>
				</div>
			</div>
		</div>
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
		<jsp:include page="/WEB-INF/templates/modals/FinalizarEvento.jsp"></jsp:include>>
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
		<div class="modal fade" id="modalEdicion" tabindex="-1"
			aria-labelledby="modalEdicionLabel" aria-hidden="true">
			<div
				class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
				<form class="modal-content needs-validation" action="eventos"
					method="post" id="formEdicion" enctype="multipart/form-data" novalidate>
					<input type="hidden" name="accion" value="altaEdicion" />

					<div class="modal-header">
						<h5 class="modal-title" id="modalEdicionLabel">Crear edición</h5>
						<button type="button" class="btn-close" data-bs-dismiss="modal"
							aria-label="Cerrar"></button>
					</div>

					<div class="modal-body">
						<!--                 Contexto del evento -->
						<div class="mb-3">
							<label class="form-label">Evento</label> <input type="text"
								class="form-control" name="eventoNombre" id="eventoNombre"
								readonly> <input type="hidden" id="eventoId">
						</div>

						<!-- Campos de la edición  -->
						<div class="row g-2">
							<div class="col-8">
								<label class="form-label">Nombre edición <span
									class="text-danger">(único)</span></label> <input type="text"
									class="form-control" name="nombreEdicion" id="nombreEdicion"
									placeholder="Nombre único en la plataforma" required>
								<div class="invalid-feedback" id="nombreFeedback">Debe
									ingresar un nombre no vacio.</div>
							</div>

							<div class="col-4">
								<label class="form-label">Sigla</label> <input type="text"
									class="form-control" name="sigla" id="sigla"
									placeholder="Sigla (ej: ABC)" required>
								<div class="invalid-feedback" id="siglaFeedback">Debe
									ingresar una sigla no vacia.</div>
							</div>

							<div class="col-6">
								<label class="form-label">Inicio</label> <input type="date"
									class="form-control" name="inicio" id="inicio" required>
								<div class="invalid-feedback" id="inicioFeedback">Debe
									ingresar una fecha de inicio no vacia y anterior a la de fin.</div>
							</div>

							<div class="col-6">
								<label class="form-label">Fin</label> <input type="date"
									class="form-control" name="fin" id="fin" required>
								<div class="invalid-feedback" id="finFeedback">Debe
									ingresar una fecha de fin no vacia y posterior a la de inicio.</div>
							</div>

							<div class="col-6">
								<label class="form-label">Ciudad</label> <input type="text"
									class="form-control" name="ciudad" id="ciudad" required>
								<div class="invalid-feedback" id="ciudadFeedback">Ingrese
									una ciudad.</div>
							</div>

							<div class="col-6">
								<label class="form-label">País</label> <input type="text"
									class="form-control" name="pais" id="pais" required>
								<div class="invalid-feedback" id="paisFeedback">Ingrese
									un pais.</div>
							</div>

							<div class="mb-3">
								<label for="imagen" class="form-label">Imagen (opcional)</label>
								<input class="form-control" type="file" id="imagen"
									name="imagen" accept="image/*">
								<div class="form-text">Formatos admitidos: JPG/PNG. Máx:
									1MB.</div>
								<div class="col-8">
									<img id="preview" class="img-preview d-none rounded border"
										alt="Vista previa de la imagen">
								</div>
							</div>
						</div>
						<div class="mb-3">
								<label for="urlVideo" class="form-label">URL del video (opcional)</label>
								<input type="url" class="form-control" id="urlVideo" name="urlVideo"
									placeholder="https://www.youtube.com/watch?v=..." pattern="https?://.+" />
								<div class="form-text">Ingresa una URL valida.</div>
								<div class="invalid-feedback">Por favor, ingresa una URL valida.</div>
							</div>
						

						<div class="modal-footer">
							<button type="button" class="btn btn-secondary"
								data-bs-dismiss="modal">Cancelar</button>
							<button type="submit" class="btn btn-primary"
								id="toastCreacionExitosaBtn">Aceptar</button>
						</div>
					</div>

				</form>
			</div>
		</div>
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
