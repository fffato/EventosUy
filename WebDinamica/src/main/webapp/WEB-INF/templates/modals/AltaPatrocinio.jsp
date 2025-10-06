<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<div class="modal fade" id="modalAltaPatrocinio"
	data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1"
	aria-labelledby="staticBackdropLabel" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
		<div class="modal-content">
			<div class="modal-header">
				<h1 class="modal-title fs-5" id="staticBackdropLabel">Nuevo
					Patrocinio</h1>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">
				<form id="altaPatrocinio" novalidate>
					<!-- Desplegable con opciones para seleccionar uno -->
					<label for="institucionPatrocinadora" class="form-label">
						Seleccionar una institución patrocinadora</label> <select
						class="selectpicker w-100" id="institucionPatrocinadora" required
						data-live-search="true" data-width="100%">
						<option value="" selected disabled>Elige una opción</option>
						<option value="fcIng"
							data-content='<img src="img/noimage.png" width="20"> Facultad de Ingenieria'>Facultad
							de ingeniería</option>

					</select><br> <label for="tipoRegistro" class="form-label">Tipo
						de registro</label> <select class="form-select" id="tipoderegistro"
						required>
						<option value="" selected disabled>Elige una opción</option>
						<option value="general">Estudiante (costo: $1000)</option>


					</select><br> <label for="nivel" class="form-label">Nivel de
						patrocinio</label><br> <select class="selectpicker" id="nivelP"
						required>
						<option
							data-content='<img src="img/medalla-de-platino.png" width="20"> Platino'>Platino</option>
						<option
							data-content='<img src="img/medalla-de-oro.png" width="20"> Oro'>Oro</option>
						<option
							data-content='<img src="img/medalla-de-plata.png" width="20"> Plata'>Plata</option>
						<option
							data-content='<img src="img/medalla-de-bronce.png" width="20"> Bronce'>Bronce</option>
					</select><br> <label for="aporte" class="form-label">Ingresar
						aporte </label> <input type="number" class="form-control"
						id="aporteeconomico" name="aporteeconomico" required
						placeholder="Aporte:"><br> <label for="aporte"
						class="form-label">Ingresar cantidad de cupos gratuitos </label> <input
						type="number" class="form-control" id="cuposGratis"
						name="cuposgratis" required placeholder="Cupos:"><br>

					<label for="nombre" class="form-label">Codigo de patrocinio
					</label> <input type="text" class="form-control" id="nickame_email"
						name="nickameEmail" required placeholder="Código:"><br>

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
