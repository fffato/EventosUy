<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<div class="modal fade" id="modalInicioDeSesion"
	data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1"
	aria-labelledby="staticBackdropLabel" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
		<div class="modal-content">
			<div class="modal-header">
				<h1 class="modal-title fs-5" id="staticBackdropLabel">Inicio de
					Sesión</h1>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">


				<form id="InicioSesionForm" novalidate action="<%= request.getContextPath() %>/usuarios" method= "post">
					<input type="hidden" name="accion" value="login">
					<!-- Nickname /email  -->
					<div class="mb-3">
						<label for="nickame_email" class="form-label">Ingresar
							nickname o email</label> <input type="text" class="form-control"
							id="nickame_email" name="nickameEmail" required
							placeholder="Nickname / email">

					</div>


					<!-- Contraseña -->
					<div class="mb-3">
						<label for="contraseña" class="form-label">Contraseña</label> <input
							type="password" class="form-control" id="contraseña"
							name="contraseña" required>
					</div>


					<!-- confirmacion -->
					<div class="mb-3">
						<label for="confirmacionContraseña" class="form-label">Confirmacón</label>
						<input type="password" class="form-control"
							id="confirmacionContraseña">
						<div class="invalid-feedback">Por favor confirme la
							contraseña.</div>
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
