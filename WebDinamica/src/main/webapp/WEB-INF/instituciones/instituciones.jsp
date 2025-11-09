<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="publisher.DtInstitucion"%>
<%@ page import="publisher.DtPatrocinio"%>
<%@ page import="java.util.Map"%>
<%@ page import="java.time.format.DateTimeFormatter"%>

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
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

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
							<button type="button"
								class="btn btn-outline-secondary fw-semibold"
								data-bs-toggle="modal" data-bs-target="#modalAltaInstitucion">
								+ Institución</button>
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

					<%
					List<DtInstitucion> instituciones = (List<DtInstitucion>) request.getAttribute("instituciones");
					Map<Integer, List<DtPatrocinio>> patrociniosinsti = (Map<Integer, List<DtPatrocinio>>) request
							.getAttribute("mapPatrocinios");

					if (instituciones != null && !instituciones.isEmpty()) {
						for (DtInstitucion institucion : instituciones) {
							String idInstitucion = String.valueOf(institucion.getId());
					%>

					<div class="card mb-3">
						<div class="row g-0 align-items-center">
							<div
								class="d-flex justify-content-center align-items-start col-md-4"
								style="min-height: 200px;">
								<img src="<%= (institucion == null || institucion.getImg64() == null || institucion.getImg64().isEmpty()) 
         								  ? "./media/noimage.png" 
         								  : "data:image/jpeg;base64," + institucion.getImg64() %>"
									class="img-thumbnail w-40">
							</div>
							<div class="col-md-8">
								<div class="card-body">
									<a href="">
										<h5 class="card-title"><%=institucion.getNombre()%></h5>
									</a>
									<p class="card-text"><%=institucion.getDescripcion()%></p>
									<p class="card-text">
										<small class="text-body-secondary"> Sitio: <a href="<%=institucion.getWebsite()%>"><%=institucion.getWebsite()%></a>
										</small>
									</p>
									<p class="d-inline-flex gap-1">
										<a class="btn btn-primary" data-bs-toggle="collapse"
											href="#patrociniosInstitucion<%=idInstitucion%>"
											role="button" aria-expanded="false"
											aria-controls="patrociniosInstitucion<%=idInstitucion%>">
											Ver Patrocinios </a>
									</p>
								</div>
							</div>

							<!-- Collapse de Patrocinios -->
							<div class="collapse"
								id="patrociniosInstitucion<%=idInstitucion%>">
								<div class="container mb-3">
									<div class="row g-2">
										<div class="accordion accordion-flush"
											id="accordionInstitucion<%=idInstitucion%>">
											<%
											List<DtPatrocinio> patrocinios = patrociniosinsti.get(institucion.getId());
											if (patrocinios != null && !patrocinios.isEmpty()) {
												DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
												for (DtPatrocinio patrocinio : patrocinios) {
													int idPatrocinio = patrocinio.getId();
													
											%>
											<!-- Accordion de patrocinio -->
											<div class="accordion-item">
												<h2 class="accordion-header"
													id="heading<%=idInstitucion%>_<%=idPatrocinio%>">
													<button class="accordion-button collapsed" type="button"
														data-bs-toggle="collapse"
														data-bs-target="#insti<%=idInstitucion%>_<%=idPatrocinio%>"
														aria-expanded="false"
														aria-controls="insti<%=idInstitucion%>_<%=idPatrocinio%>">
														<img
															src="./media/medalla-<%=patrocinio.getNivel().name().toLowerCase()%>.png"
															alt="nivel <%=patrocinio.getNivel().name().toLowerCase()%>"
															width="32" height="32" class="me-2">
														<%=patrocinio.getNombreEdicion()%>
													</button>
												</h2>
												<div id="insti<%=idInstitucion%>_<%=idPatrocinio%>"
													class="accordion-collapse collapse"
													aria-labelledby="heading<%=idInstitucion%>_<%=idPatrocinio%>"
													data-bs-parent="#accordionInstitucion<%=idInstitucion%>">
													<div class="accordion-body">
														<div class="row row-cols-2">
															<div class="col">
																<p>
																	<strong>Aporte:</strong>
																	<%=patrocinio.getAporte()%></p>
															</div>
															<div class="col">
																<p>
																	<strong>Código de patrocinio:</strong>
																	<%=patrocinio.getCodigoPromocional()%></p>
															</div>
															<div class="col">
																<p>
																	<strong>Entradas regaladas:</strong>
																	<%=patrocinio.getMaxEntradasPatrocinadas()%></p>
															</div>
															<div class="col">
																<p>
																	<strong>Fecha Alta:</strong>
																	<%=patrocinio.getFecha()%></p>
															</div>
														</div>
													</div>
												</div>
											</div>
											<%
											} // fin for patrocinios
											} else {
											%>
											<!-- Mensaje cuando no hay patrocinios -->
											<div class="accordion-item">
												<h2 class="accordion-header">
													<button class="accordion-button text-secondary bg-light"
														type="button" disabled>
														<i class="bi bi-emoji-frown me-2"></i> Esta institución
														aún no tiene patrocinios registrados.
													</button>
												</h2>
											</div>
											<%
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

	

</body>
</html>

