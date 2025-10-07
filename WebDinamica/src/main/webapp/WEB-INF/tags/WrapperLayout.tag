<%@ tag language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"
	Description="Envoltorio general para toda la pagina"%>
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
				<br>

				<!-- TODO: HACER QUE ESTO FUNCIONE O BORRARLO -->
				<!-- <ul class="list-group">
					<li class="list-group-item fw-medium fs-5">Top 3 Eventos</li>
					<a href="#" class="list-group-item list-group-item-action">Ingenieria
						de Muestra</a>
					<a href="#" class="list-group-item list-group-item-action">Feria
						del libro</a>
					<a href="#" class="list-group-item list-group-item-action">Maraton
						de Montevideo</a>
				</ul> 
				-->
			</div>

			<!--Contenido central aqui-->
			<div class="col-6 p-2">
				<jsp:doBody />
			</div>

			<!--CONTENIDO DE LA COLUMNA DERECHA VA ACÁ-->
			<div class="col-3">
				<jsp:invoke fragment="rightColumn" />
			</div>
		</div>
	</div>
	<jsp:invoke fragment="modals" />
</body>
</html>
