<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<nav class="navbar navbar-expand-lg bg-body-tertiary">
	<div class="container-fluid">
		<a class="navbar-brand" href="#">Eventos UY</a>

		<!-- Estas son la tres rayitas que aparecen cuando la pantalla es pequeña-->
		<button class="navbar-toggler" type="button" data-bs-toggle="collapse"
			data-bs-target="#navbarSupportedContent"
			aria-controls="navbarSupportedContent" aria-expanded="false"
			aria-label="Toggle navigation">
			<span class="navbar-toggler-icon"></span>
		</button>

		<div class="collapse navbar-collapse" id="navbarSupportedContent">
			<ul class="navbar-nav me-auto mb-2 mb-lg-0">
				<li class="nav-item">
					<a class="nav-link active" aria-current="page" href="#">Inicio</a>
				</li>
				<li class="nav-item">
					<a class="nav-link" href="#">Eventos</a>
				</li>
				<li class="nav-item">
					<a class="nav-link" href="#">Ediciones</a>
				</li>
				<li class="nav-item"><a class="nav-link"
					href="consulta_usuario_visitante.html">Usuarios</a> <!--agregar esto al nav de todas las que sean de organizador-->
				</li>
			</ul>
			
			<!--Barra de busqueda-->
			<div class="d-flex mx-auto">
				<form class="d-flex" role="search">
					<input class="form-control me-2" type="search"
						placeholder="Eventos, ediciones..." aria-label="Search" />
					<button class="btn btn-outline-success" type="submit">Buscar</button>
				</form>
			</div>
			
			<!-- Agregar logica de para chequear si alguien
				 inicio sesion aqui
			-->
			<button type="button"
				class="btn btn-outline-secondary fw-semibold ms-2"
				data-bs-toggle="modal" data-bs-target="#modalInicioDeSesion">
				iniciar sesión</button>
			<a href="alta_usuario.html">
				<button type="button"
					class="btn btn-outline-secondary fw-semibold ms-2"
					data-bs-toggle="modal" data-bs-target="#">Registrarse</button>
			</a>
		</div>
	</div>
</nav>
