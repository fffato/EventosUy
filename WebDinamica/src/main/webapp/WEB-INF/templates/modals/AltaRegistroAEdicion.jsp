<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<div class="modal fade" id="modalRegistroAedicion"
	data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1"
	aria-labelledby="staticBackdropLabel" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
		<div class="modal-content">
			<div class="modal-header">
				<h1 class="modal-title fs-5" id="staticBackdropLabel">
				Registro a edición de evento
				</h1>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">
				<form id="InicioSesionForm" novalidate>
					<!-- Desplegable con opciones para seleccionar uno -->
					<label for="tipoRegistro" class="form-label">
						Tipo de registro
					</label> 
					<select class="form-select" id="tipoRegistro" required>
						<option value="" selected disabled>Elige una opción</option>
						<option value="estudiante">Estudiante</option>
					</select>
					
					<p id="infoRegistro" class="mt-3 text-muted"></p>

					<script>
						const select = document.getElementById("tipoRegistro");
						const info = document.getElementById("infoRegistro");
						select.addEventListener(
							"change",
							function() {
								if (this.value === "estudiante") {
									info.textContent = "Costo: $1000, Acceso para estudiantes.";
								}
							});
					</script>

					<p class="d-inline-flex gap-1">
						<a class="btn btn-outline-secondary btn-sm mt-4"
							data-bs-toggle="collapse" href="#codigoDePatrocinio"
							role="button" aria-expanded="false"
							aria-controls="collapseExample"> 
							Tengo un código de patrocinio 
						</a>
					</p>

					<div class="collapse" id="codigoDePatrocinio">
						<div class="card card-body">
							<label for="nombre" class="form-label">
								Codigo de patrocinio 
							</label> 
							<input type="text" class="form-control"
								id="nickame_email" name="nickameEmail" required
								placeholder="código:" />
						</div>
					</div>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary"
					data-bs-dismiss="modal">
					Cancelar
				</button>
				<button type="submit" class="btn btn-primary"
					id="toastCreacionExitosaBtn">
					Aceptar
				</button>
			</div>
			</form>
		</div>
	</div>
</div>
