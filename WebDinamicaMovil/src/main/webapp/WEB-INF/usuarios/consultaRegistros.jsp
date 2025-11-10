<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.Map, java.time.LocalDateTime , java.util.List, java.time.format.DateTimeFormatter, java.math.BigDecimal, java.util.Set" %>
<%@ page import="publisher.*" %>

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
	
	<title>Consulta de registros</title>
</head>
<body>
	<jsp:include page="/WEB-INF/templates/nav.jsp" />

	<!-- Contenedor principal -->
	<div class="container my-4">
		<div class="row justify-content-center">
			<div class="col-12 col-md-10 col-lg-8">

				<h2 class="fs-1 fw-bold mb-4 text-center">Registros</h2>

				<%
					String rol = (String)request.getSession(false).getAttribute("rol");
					Map<String,DtEdicion> TodasEdiciones = (Map<String,DtEdicion>) request.getAttribute("TodasEdiciones");
					Map<Integer,DtTipoRegistro> tiposRegistro = (Map<Integer,DtTipoRegistro>) request.getAttribute("tiposRegistro");
					LocalDateTime fechaedicion= null;
					LocalDateTime fechaHoy = LocalDateTime.now();
					if(rol.equals("asistente")) {
						Map<String, List<DtRegistro>> regsporasistente = (Map<String,List<DtRegistro>>)request.getAttribute("registrosPorAsistente");
						List<DtRegistro> registrosAsistente = regsporasistente.get(request.getSession(false).getAttribute("nickname"));

						if(registrosAsistente != null && !registrosAsistente.isEmpty()) {
							for(DtRegistro registro : registrosAsistente) {
								String nombreed = registro.getNombreEdicion();
								DtEdicion dted = TodasEdiciones.get(nombreed);
								fechaedicion = LocalDateTime.parse(dted.getInicio());
								DtTipoRegistro tiporeg = tiposRegistro.get(registro.getIdTipoRegistro());
								DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
				%>

				<!-- Tarjeta de registro -->
				<div class="card mb-3 shadow-sm border-0">
					<div class="row g-0">
						<div class="col-md-4">
							<%
										String edImg = dted.getImg();
										String edSrc = (edImg != null && !edImg.isEmpty())
										             ? (edImg.startsWith("data:image") ? edImg : "data:image/jpeg;base64," + edImg)
										             : (request.getContextPath() + "/media/noimage.png");
										%>
							<img src="<%= edSrc %>" 
								 class="img-fluid rounded-start h-100 object-fit-cover" 
								 alt="<%= nombreed %>">
						</div>
						<div class="col-md-8">
							<div class="card-body">
								<h5 class="card-title mb-1"><%= nombreed %></h5>
								<p class="card-text mb-2">
									<small class="text-muted">País: <%= dted.getPais() %></small><br>
									<small class="text-muted">Ciudad: <%= dted.getCiudad() %></small>
								</p>

								<%
									String collapseId = "detallesDeRegistro_" + registro.getId();
								%>

								<a class="btn btn-primary btn-sm" data-bs-toggle="collapse" href="#<%= collapseId %>" 
								   role="button" aria-expanded="false" aria-controls="<%= collapseId %>">
									Ver detalles del registro
								</a>
							</div>
						</div>
					</div>

					<!-- Detalles del registro -->
					<div class="collapse" id="<%= collapseId %>">
						<div class="card-body border-top">
							<div class="row row-cols-1 row-cols-md-2 g-2">
								<div class="col"><p><strong>Tipo de registro:</strong> <%= tiporeg.getNombre() %></p></div>
								<div class="col"><p><strong>Cupos:</strong> <%= tiporeg.getCupo() %></p></div>
								<div class="col"><p><strong>Fecha de registro:</strong> <%= registro.getFecha().toString() %></p></div>
								<div class="col"><p><strong>Costo:</strong> <%= registro.getCosto() %></p></div>
								<div class="col"><p><strong>Patrocinio:</strong> <%= (registro.getIdPatrocinio() == -1 ? "No" : "Sí") %></p></div>
								<div class="col"><p><strong>Asistencia:</strong> <%= (registro.isAsistencia() ? "SI" : "NO") %></p></div>
							</div>
							<%
								
							if(!registro.isAsistencia() && (fechaHoy.isBefore(fechaedicion))){ %>
							<form action="usuarios?action=confirmarAsistencia" method="post" class="mt-3">
						      <input type="hidden" name="idRegistro" value="<%= registro.getId() %>">
						      <button type="submit" class="btn btn-success btn-sm w-100">Confirmar asistencia</button>
						    </form>
						    <%} %>
						</div>
					</div>
				</div>

				<%
							}
						} else {
				%>
					<div class="card mb-3 text-center border-0 shadow-sm">
						<div class="card-body">
							<h5 class="card-title text-muted">No hay registros para mostrar</h5>
							<p>¡Registrate en una edición!</p>
							<a href="<%= request.getContextPath() %>/eventos" class="btn btn-primary btn-sm">Página Principal</a>
						</div>
					</div>
				<%
						}
					}
				%>

			</div>
		</div>
	</div>
</body>
</html>