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
										data-event-id="MONROCK" data-event-nombre="Montevideo Rock">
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
                    

                <form action="eventos" method="post" id="altaEventoForm" novalidate>
                	<input type="hidden" name="accion" value="altaEvento" />
                    <!-- Nombre (único en la plataforma) -->
                    <div class="mb-3">
                        <label for="nombre" class="form-label">Nombre <span class="text-danger">(único)</span></label>
                        <input type="text" class="form-control" id="nombre" name="nombre" required minlength="2" placeholder="Nombre único en la plataforma">
                        <div class="invalid-feedback" id="nombreFeedback">Debe ingresar un nombre válido.</div>
                        <div class="form-text" id="nombreCheckText">Comprobando disponibilidad...</div>
                    </div>


                    <!-- Sigla -->
                    <div class="mb-3">
                    <label for="sigla" class="form-label">Sigla</label>
                    	<input type="text" class="form-control" id="sigla" name="sigla" placeholder="Sigla (ej: ABC)">
                    </div>


                    <!-- Descripción -->
                    <div class="mb-3">
                    <label for="descripcion" class="form-label">Descripción</label>
                    <textarea class="form-control" id="descripcion" name="descripcion" rows="4" placeholder="Descripción breve..." required></textarea>
                    <div class="invalid-feedback">La descripción es obligatoria.</div>
                    </div>


                    <!-- Categorías (al menos una) -->
                    <fieldset class="mb-3">
                        <legend class="col-form-label">Categorías <span class="text-danger">(elige al menos una)</span></legend>
                        <div class="d-grid gap-2 overflow-auto pe-2" style="grid-template-columns: repeat(2, 1fr); max-height: 15rem;">
	                        <%
	                        for (String categoria : (List<String>) request.getAttribute("categorias")) {
	                        %>
		                        <div class="form-check">
		                            <input class="form-check-input categoria" type="checkbox" value="educacion" id="cat-educacion" name="categorias">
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
		
</body>
</html>
