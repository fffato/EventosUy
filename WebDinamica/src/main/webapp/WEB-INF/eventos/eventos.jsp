	<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="datatypes.DTEvento"%>
<%@ page import="datatypes.DTEdicion"%>
<%@ page import="datatypes.EstadoEdicion"%>


<%@ page import="java.util.Map"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.Collection"%>
<%@ page import="java.time.LocalDate"%>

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
				<!--Contenido central aqui-->
				<div class="container">
					<div class="row">
						<div class="col">
							<h1 class="fs-1 fw-bold">Eventos</h1>
						</div>
						<div class="col d-flex justify-content-end align-self-center">
							<button type="button"
								class="btn btn-outline-secondary fw-semibold"
								data-bs-toggle="modal" data-bs-target="#modalAltaEvento">
								+ Evento</button>
						</div>
					</div>
				</div>

				<%
					for (DTEvento evento: ((Map<String, DTEvento>) request.getAttribute("eventos")).values()) {
				%>
				<div class="card mb-3">
					<div class="row g-0 align-items-center">
						<div
							class="d-flex justify-content-center align-items-center h-100 col-md-4">
							<img src="ACA VA LA RUTA A LA IMAGEN" class="img-thumbnail w-25">
						</div>
						<div class="col-md-8">
							<div class="card-body">
								<a href="">
									<h5 class="card-title">
										<%=evento.getNombre()%>
										(<%=evento.getSigla()%>)
									</h5>
								</a>
								<p class="card-text"><%=evento.getDescripcion()%></p>
								<p class="card-text">
									<small class="text-body-secondary"> 
									<%
									for (String categoria : evento.getCategorias()) {
 									%>
										<%=categoria.toString()%> 
									<%
									}
 									%>
 									
									</small><br>
									<%
									LocalDate f = evento.getFechaAlta();
									%>
									<small class="text-body-secondary">Creado el <%=f.getDayOfMonth()%>-<%=f.getMonthValue()%>-<%=f.getYear()%></small>
								</p>
								<p class="card-text"></p>
								<p class="d-inline-flex gap-1">
									<a class="btn btn-primary" data-bs-toggle="collapse"
										href="#ediciones<%=evento.getSigla()%>" role="button"
										aria-expanded="false"> Ver ediciones </a>
									<button class="btn btn-outline-secondary fw-semibold"
										data-bs-toggle="modal" data-bs-target="#modalEdicion"
										data-evento-nombre="<%=evento.getNombre()%>">
										+ Edición</button>
								</p>
							</div>
						</div>

						<div id="ediciones<%=evento.getSigla()%>" class="collapse">
							<div class="container mb-3">
								<div class="row g-2">

									<%
									List<DTEdicion> ediciones = (List<DTEdicion>) request.getAttribute("ediciones");
									List<DTEdicion> edicionesDelEvento = ediciones.stream().filter(e -> evento.getEdiciones().contains(e.getNombre()))
											.toList();
									List<DTEdicion> edicionesDisponibles;
									if (request.getAttribute("rol") != "organizador")
										edicionesDisponibles = edicionesDelEvento.stream().filter(e -> e.getEstado() == EstadoEdicion.ACEPTADA).toList();
									else
										edicionesDisponibles = edicionesDelEvento;
									for (DTEdicion edicion : edicionesDisponibles) {
									%>
									<div class="col">
										<div class="card" style="width: 18rem;">
											<div class="d-flex justify-content-center align-items-center"
												style="height: 150px;">
												<img src="ACA VA LA IMAGEN DE LA EDICION"
													class="img-thumbnail w-50" alt="No imagen">
											</div>
											<div class="card-body">
												<a href="consulta_de_edicion_asistente.html">
													<h5 class="card-title"><%=edicion.getNombre()%>
														(<%=edicion.getSigla()%>) <%= edicion.getEstado().toString() %>
													</h5>
												</a>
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
				%>




				<div class="col-3">
					<!--CONTENIDO DE LA COLUMNA DERECHA VA ACÁ-->
				</div>
			</div>
		</div>
		<!-- contenido de los modals aca -->
		
	<!-- Modal Alta de evento aqui -->
    <div class="modal fade" id="modalAltaEvento" data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1" aria-labelledby="staticBackdropLabel" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
            <div class="modal-content">
                <div class="modal-header">
                    <h1 class="modal-title fs-5" id="staticBackdropLabel">Crear Evento</h1>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    

                <form action="eventos" method="post" id="altaEventoForm" class="needs-validation" novalidate>
                	<input type="hidden" name="accion" value="altaEvento" required/>
                    <!-- Nombre (único en la plataforma) -->
                    <div class="mb-3">
                        <label for="nombre" class="form-label">Nombre <span class="text-danger">(único)</span></label>
                        <input type="text" class="form-control" id="nombreEvento" name="nombre" required minlength="2" placeholder="Nombre único en la plataforma">
                        <div class="invalid-feedback" id="nombreEventoFeedback">El nombre no puede ser vacio.</div>
                    </div>


                    <!-- Sigla -->
                    <div class="mb-3">
                    <label for="sigla" class="form-label">Sigla</label>
                    	<input type="text" class="form-control" id="siglaEvento" name="sigla" placeholder="Sigla (ej: ABC)" required />
						<div class="invalid-feedback">La sigla no puede ser vacia.</div>
                    </div>


                    <!-- Descripción -->
                    <div class="mb-3">
                    	<label for="descripcion" class="form-label">Descripción</label>
                    	<textarea class="form-control" id="descripcionEvento" name="descripcion" rows="4" placeholder="Descripción breve..." required></textarea>
                    	<div class="invalid-feedback">La descripcion no puede ser vacia.</div>
                    </div>


                    <!-- Categorías (al menos una) -->
                    <fieldset id="fieldsetCategoriasEvento" class="mb-3">
                        <legend class="col-form-label">Categorías <span class="text-danger">(elige al menos una)</span></legend>
                        <div class="d-grid gap-2 overflow-auto pe-2" style="grid-template-columns: repeat(2, 1fr); max-height: 15rem;">
	                        <%
	                        for (String categoria : (List<String>) request.getAttribute("categorias")) {
	                        %>
		                        <div class="form-check">
		                            <input class="form-check-input categoria" type="checkbox" value="<%= categoria.toString() %>" id="cat-educacion" name="categorias">
		                            <label class="form-check-label" for="cat-educacion"><%= categoria.toString() %></label>
		                        </div>
	                        <%
	                        }
	                        %>
                        
                        </div>

                        <div class="invalid-feedback d-block" id="categoriasFeedback" style="display:none;">Selecciona al menos una categoría.</div>
                    </fieldset>


                    <!-- Imagen (opcional) -->
                    <div class="mb-3">
                        <label for="imagen" class="form-label">Imagen (opcional)</label>
                        <input class="form-control" type="file" id="imagen" name="imagen" accept="image/*">
                        <div class="form-text">Formatos admitidos: JPG/PNG. Máx: 1MB.</div>
                        <div class="mt-2">
                            <img id="preview" class="img-preview d-none rounded border" alt="Vista previa de la imagen">
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                        <button type="submit" class="btn btn-primary" id="toastCreacionExitosaBtn">Aceptar</button>
                    </div>
                </form>
                </div>
            </div>
        </div>
    </div>
    
    <div class="toast-container position-fixed bottom-0 end-0 p-3">
  <div id="mainToast" class="toast align-items-center text-white border-0" role="alert" aria-live="assertive" aria-atomic="true">
    <div class="d-flex">
      <div class="toast-body">
        <%= request.getAttribute("toastMessage") != null ? request.getAttribute("toastMessage") : "" %>
      </div>
      <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast" aria-label="Close"></button>
    </div>
  </div>
</div>
<% if ("organizador".equals(request.getAttribute("rol"))) { %>
        <!-- MODAL de alta de edicion -->
    <div class="modal fade" id="modalEdicion" tabindex="-1" aria-labelledby="modalEdicionLabel" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
        <form class="modal-content needs-validation" action="eventos" method="post" id="formEdicion" novalidate>
        	<input type="hidden" name="accion" value="altaEdicion"/>

            <div class="modal-header">
                <h5 class="modal-title" id="modalEdicionLabel">Crear edición</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
            </div>

            <div class="modal-body">
<!--                 Contexto del evento -->
                <div class="mb-3">
                	<label class="form-label">Evento</label>
	                <input type="text" class="form-control" name="eventoNombre" id="eventoNombre" readonly>
	                <input type="hidden" id="eventoId">
                </div>
                
				<!-- Campos de la edición  -->
                <div class="row g-2">
                <div class="col-8">
                    <label class="form-label">Nombre edición <span class="text-danger">(único)</span></label>
                    <input type="text" class="form-control" name="nombreEdicion" id="nombreEdicion" placeholder="Nombre único en la plataforma" required>
                    <div class="invalid-feedback" id="nombreFeedback">Debe ingresar un nombre no vacio.</div>
                </div>

                <div class="col-4">
                    <label class="form-label">Sigla</label>
                    <input type="text" class="form-control" name="sigla" id="sigla" placeholder="Sigla (ej: ABC)" required>
                    <div class="invalid-feedback" id="siglaFeedback">Debe ingresar una sigla no vacia.</div>
                </div>

                <div class="col-6">
                    <label class="form-label">Inicio</label>
                    <input type="date" class="form-control" name="inicio" id="inicio" required>
                    <div class="invalid-feedback" id="siglaFeedback">Debe ingresar una fecha de inicio no vacia y anterior a la de fin.</div>
                </div>

                <div class="col-6">
                    <label class="form-label">Fin</label>
                    <input type="date" class="form-control" name="fin" id="fin" required>
                    <div class="invalid-feedback" id="siglaFeedback">Debe ingresar una fecha de fin no vacia y posterior a la de inicio.</div>
                </div>

                <div class="col-6">
                    <label class="form-label">Ciudad</label>
                    <input type="text" class="form-control" name="ciudad" id="ciudad" required>
                    <div class="invalid-feedback" id="siglaFeedback">Ingrese una ciudad.</div>
                </div>

                <div class="col-6">
                    <label class="form-label">País</label>
                    <input type="text" class="form-control" name="pais" id="pais" required>
                    <div class="invalid-feedback" id="siglaFeedback">Ingrese un pais.</div>
                </div>

                <div class="mb-3">
                    <label for="imagen" class="form-label">Imagen (opcional)</label>
                    <input class="form-control" type="file" id="imagen" name="imagen" accept="image/*">
                    <div class="form-text">Formatos admitidos: JPG/PNG. Máx: 1MB.</div>
                    <div class="col-8">
                        <img id="preview" class="img-preview d-none rounded border" alt="Vista previa de la imagen">
                    </div>
                </div>
            </div>

            <div class="modal-footer">
                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                <button type="submit" class="btn btn-primary" id="toastCreacionExitosaBtn">Aceptar</button>
            </div>
            </div>

        </form>
    </div>
    </div>

<% } %>


	<script>
		  document.addEventListener("DOMContentLoaded", () => {
		    const message = "<%= request.getAttribute("toastMessage")%>";
		    const type = "<%= request.getAttribute("toastType")%>";
		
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
		  
		  document.addEventListener("DOMContentLoaded", () => {

			  const forms = document.querySelectorAll('.needs-validation');
			  Array.from(forms).forEach(form => {
			    form.addEventListener('submit', event => {
			      validarCategorias(event);
			      validarFechas(event);

			      if (!form.checkValidity()) {
			        event.preventDefault();
			        event.stopPropagation();
			      }

			      form.classList.add('was-validated');
			    }, false);
			  });


			  function validarCategorias(event) {
			    const fieldset = document.getElementById("fieldsetCategoriasEvento");
			    if (!fieldset) return; // no aplica en formEdicion

			    const checkboxes = fieldset.querySelectorAll(".categoria");
			    const feedback = document.getElementById("categoriasFeedback");

			    const algunaMarcada = Array.from(checkboxes).some(chk => chk.checked);

			    if (!algunaMarcada) {
			      event.preventDefault();
			      event.stopPropagation();
			      feedback.style.display = "block";
			      fieldset.classList.add("is-invalid");
			    } else {
			      feedback.style.display = "none";
			      fieldset.classList.remove("is-invalid");
			    }
			  }

			  function validarFechas(event) {
			    const inicio = document.getElementById("inicio");
			    const fin = document.getElementById("fin");

			    if (!inicio || !fin) return; // no aplica al altaEvento

			    if (inicio.value && fin.value) {
			      const startDate = new Date(inicio.value);
			      const endDate = new Date(fin.value);

			      if (startDate >= endDate) {
			        event.preventDefault();
			        event.stopPropagation();
			        fin.classList.add("is-invalid");

			        // Eliminar feedback duplicado si ya existe
			        if (!fin.nextElementSibling || !fin.nextElementSibling.classList.contains("invalid-feedback")) {
			          const fb = document.createElement("div");
			          fb.classList.add("invalid-feedback");
			          fb.textContent = "La fecha de fin debe ser posterior a la de inicio.";
			          fin.insertAdjacentElement("afterend", fb);
			        }
			      } else {
			        fin.classList.remove("is-invalid");
			        if (fin.nextElementSibling && fin.nextElementSibling.classList.contains("invalid-feedback")) {
			          fin.nextElementSibling.remove();
			        }
			      }
			    }
			  }

			  // === MANEJO DEL MODAL DE EDICIÓN ===
			  const modalEdicion = document.getElementById('modalEdicion');
			  if (modalEdicion) {
			    modalEdicion.addEventListener('show.bs.modal', event => {
			      const button = event.relatedTarget;
			      const nombre = button.getAttribute('data-evento-nombre');
			      modalEdicion.querySelector('#eventoNombre').value = nombre;
			    });

			    const formEdicion = document.getElementById("formEdicion");
			    formEdicion.addEventListener("submit", (event) => {
			      validarFechas(event);
			      if (!fechasValidas || !formEdicion.checkValidity()) {
			        event.preventDefault();
			        event.stopPropagation();
			      }
			      formEdicion.classList.add("was-validated");
			    });
			  }

			});

		  
		  
	</script>
</body>
</html>
