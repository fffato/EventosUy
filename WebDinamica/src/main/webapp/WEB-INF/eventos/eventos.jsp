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
			<div class="gy-3 col-3">
				<jsp:include page="/WEB-INF/templates/SelectorCategoria.jsp" />
			</div>
			<div class="col-6 p-2">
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
					<script> setTimeout(() => { const alerta = document.getElementById("alertaExito"); if (alerta) { alerta.style.transition = "opacity 0.8s ease"; alerta.style.opacity = "0"; setTimeout(() => alerta.remove(), 800); } }, 3000); </script>
					<%
					}
					%>
					<%
					if (request.getParameter("err") != null && !request.getParameter("err").equals("")) {
					%>
					<div class="alert alert-danger" role="alert" id="alertaError">
						<%=request.getParameter("err")%>
					</div>
					<script> setTimeout(() => { const alerta = document.getElementById("alertaError"); if (alerta) { alerta.style.transition = "opacity 0.8s ease"; alerta.style.opacity = "0"; setTimeout(() => alerta.remove(), 800); } }, 3000); </script>
					<%
					}
					%>
				</div>
				<%
				Map<String, DTEvento> eventos = (Map<String, DTEvento>) request.getAttribute("eventos");
				String categoriaElegida = request.getParameter("cat");
				List<DTEvento> eventosFiltrados;
				if (categoriaElegida != null)
					eventosFiltrados = eventos.values().stream().filter(e -> e.getCategorias().contains(categoriaElegida)).toList();
				else
					eventosFiltrados = eventos.values().stream().toList();
				for (DTEvento evento : eventosFiltrados) {
				%>
				<div class="card mb-3">
					<div class="row g-0 align-items-center">
						<div
							class="d-flex justify-content-center align-items-center h-100 col-md-4">
							<img src="./media/<%=evento.getImg()%>"
								class="img-thumbnail img-fluid">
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
									<small class="text-body-secondary"> <%
 for (String categoria : evento.getCategorias()) {
 %>
										<%=categoria.toString()%> <%
 }
 %>
									</small><br>
									<%
									LocalDate f = evento.getFechaAlta();
									%>
									<small class="text-body-secondary">Creado el <%=f.getDayOfMonth()%>/<%=f.getMonthValue()%>/<%=f.getYear()%></small>
								</p>
								<p class="card-text"></p>
								<p class="d-inline-flex gap-1">
									<a class="btn btn-primary" data-bs-toggle="collapse"
										href="#ediciones<%=evento.getSigla()%>" role="button"
										aria-expanded="false"> Ver ediciones </a>
									<%
									if (request.getSession(false) != null && "organizador".equals(request.getSession(false).getAttribute("rol"))) { // Botón para crear nueva edición
									%>
									<button class="btn btn-outline-secondary fw-semibold"
										data-bs-toggle="modal" data-bs-target="#modalEdicion"
										data-evento-nombre="<%=evento.getNombre()%>">+
										Edición</button>
									<%
									List<DTEdicion> ediciones = (List<DTEdicion>) request.getAttribute("ediciones");
									List<DTEdicion> edicionesDelEvento = ediciones.stream().filter(e -> evento.getEdiciones().contains(e.getNombre()))
											.toList();
									String nicknameSesion = (String) request.getSession(false).getAttribute("nickname"); // Determinar si el usuario es organizador de alguna edicion de este evento 
									boolean esOrganizadorDeEdicion = edicionesDelEvento.stream() .anyMatch(e -> nicknameSesion.equals(e.getNombreOrganizador())); // Filtrar ediciones archivables (solo las que terminaron y son del usuario)
									List<DTEdicion> edicionesArchivables = edicionesDelEvento.stream().filter(e -> nicknameSesion.equals(e.getNombreOrganizador()) && e.getFin().isBefore(java.time.LocalDateTime.now())) .toList();
									%>
									<%
									if (esOrganizadorDeEdicion) {
									%>
									<!-- Botón Archivar Edición -->
									<button class="btn btn-outline-warning fw-semibold"
										data-bs-toggle="modal"
										data-bs-target="<%=edicionesArchivables.isEmpty() ? "#modalSinEdiciones" : "#modalArchivarEdicion"%>"
										data-evento-nombre="<%=evento.getNombre()%>">
										Archivar Edición</button>
									<%
									}
									%>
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
									List<DTEdicion> ediciones = (List<DTEdicion>) request.getAttribute("ediciones");
									List<DTEdicion> edicionesDelEvento = ediciones.stream().filter(e -> evento.getEdiciones().contains(e.getNombre()))
											.toList();
									List<DTEdicion> edicionesDisponibles;
									if ("organizador".equals(request.getSession(false).getAttribute("rol")))
										edicionesDisponibles = edicionesDelEvento.stream().filter(e -> e.getEstado() == EstadoEdicion.ACEPTADA
										|| e.getNombreOrganizador().equals(request.getSession(false).getAttribute("nickname"))).toList();
									else
										edicionesDisponibles = edicionesDelEvento.stream().filter(e -> e.getEstado() == EstadoEdicion.ACEPTADA).toList();
									for (DTEdicion edicion : edicionesDisponibles) {
									%>
									<div class="col">
										<div class="card" style="width: 18rem;">
											<div class="d-flex justify-content-center align-items-center"
												style="height: 150px;">
												<img src="./media/<%=edicion.getImg()%>"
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
									if (edicionesDisponibles.isEmpty()) {
									%>
									<div class="col">
										<div class="card text-center border-0 shadow-sm my-3">
											<div class="card-body py-4">
												<h5 class="card-title fw-semibold text-secondary mb-2">No
													hay ediciones disponibles</h5>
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
			</div>
		</div>
	</div>
	<!-- Modal Archivar Edición -->
	<div class="modal fade" id="modalArchivarEdicion" tabindex="-1"
		aria-labelledby="modalArchivarEdicionLabel" aria-hidden="true">
		<div
			class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
			<form class="modal-content needs-validation" action="eventos"
				method="post" id="formArchivarEdicion" novalidate>
				<input type="hidden" name="accion" value="archivarEdicion" /> <input
					type="hidden" name="eventoNombre" id="eventoNombreArchivar">
				<div class="modal-header">
					<h5 class="modal-title" id="modalArchivarEdicionLabel">Archivar
						edición</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Cerrar"></button>
				</div>
				<div class="modal-body">
					<div class="mb-3">
						<label class="form-label">Edición a archivar</label> <select
							class="form-select" name="edicionNombre"
							id="selectEdicionArchivar" required>
							<option value="" selected disabled>Seleccione una
								edición</option>
							<%
							Map<String, List<DTEdicion>> edicionesParaArchivar = (Map<String, List<DTEdicion>>) request
									.getAttribute("edicionesParaArchivar");
							for (Map.Entry<String, List<DTEdicion>> entry : edicionesParaArchivar.entrySet()) {
								String nombreEvento = entry.getKey();
								List<DTEdicion> listaEdiciones = entry.getValue();
								for (DTEdicion edicion : listaEdiciones) {
							%>
							<option data-evento="<%=nombreEvento%>"
								value="<%=edicion.getNombre()%>">
								<%=edicion.getNombre()%> (<%=edicion.getSigla()%>) - Finaliza:
								<%=edicion.getFin().toLocalDate()%>
							</option>
							<%
							}
							}
							%>
						</select>
						<div class="invalid-feedback">Debe seleccionar una edición.</div>
					</div>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">Cancelar</button>
					<button type="submit" class="btn btn-warning">Archivar</button>
				</div>
			</form>
		</div>
	</div>
	<!-- Modal Sin ediciones para archivar -->
	<div class="modal fade" id="modalSinEdiciones" tabindex="-1"
		aria-labelledby="modalSinEdicionesLabel" aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="modalSinEdicionesLabel">Atención</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Cerrar"></button>
				</div>
				<div class="modal-body">No hay ediciones disponibles para
					archivar.</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">Cerrar</button>
				</div>
			</div>
		</div>
	</div>
	<script> document.addEventListener("DOMContentLoaded", () => { const modalArchivarEdicion = document.getElementById('modalArchivarEdicion'); const selectEdicionArchivar = document.getElementById('selectEdicionArchivar'); const eventoNombreArchivarInput = document.getElementById('eventoNombreArchivar'); modalArchivarEdicion.addEventListener('show.bs.modal', event => { const button = event.relatedTarget; const nombreEvento = button.getAttribute('data-evento-nombre'); eventoNombreArchivarInput.value = nombreEvento; selectEdicionArchivar.value = ""; }); // Validación formularios const forms = document.querySelectorAll('.needs-validation'); Array.from(forms).forEach(form => { form.addEventListener('submit', event => { if (!form.checkValidity()) { event.preventDefault(); event.stopPropagation(); } form.classList.add('was-validated'); }, false); }); }); </script>
</body>
</html>