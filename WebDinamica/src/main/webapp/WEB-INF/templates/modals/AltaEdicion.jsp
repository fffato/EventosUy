<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<div class="modal fade" id="modalEdicion" tabindex="-1"
	aria-labelledby="modalEdicionLabel" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
		<form class="modal-content" id="formEdicion">

			<div class="modal-header">
				<h5 class="modal-title" id="modalEdicionLabel">Crear edición</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Cerrar"></button>
			</div>

			<div class="modal-body">
				<!-- Contexto del evento -->
				<div class="mb-3">
					<label class="form-label">Evento</label> <input type="text"
						class="form-control" id="eventoNombre" disabled> <input
						type="hidden" id="eventoId">
				</div>

				<!-- Campos de la edición  -->
				<div class="row g-2">
					<div class="col-8">
						<label class="form-label">Nombre edición <span
							class="text-danger">(único)</span></label> <input type="text"
							class="form-control" id="edNombre"
							placeholder="Nombre único en la plataforma" required>
						<div class="invalid-feedback" id="nombreFeedback">Debe
							ingresar un nombre válido.</div>
						<div class="form-text" id="nombreCheckText">Comprobando
							disponibilidad...</div>
					</div>

					<div class="col-4">
						<label class="form-label">Sigla</label> <input type="text"
							class="form-control" id="edSigla" maxlength="10"
							placeholder="Sigla (ej: ABC)">
						<div class="invalid-feedback">La sigla no puede superar 10
							caracteres.</div>
					</div>

					<div class="col-6">
						<label class="form-label">Inicio</label> <input type="date"
							class="form-control" id="edInicio">
					</div>

					<div class="col-6">
						<label class="form-label">Fin</label> <input type="date"
							class="form-control" id="edFin">
					</div>

					<div class="col-6">
						<label class="form-label">Ciudad</label> <input type="text"
							class="form-control" id="edCiudad">
					</div>

					<div class="col-6">
						<label class="form-label">País</label> <input type="text"
							class="form-control" id="edPais">
					</div>

					<div class="mb-3">
						<label for="imagen" class="form-label">Imagen (opcional)</label> <input
							class="form-control" type="file" id="imagen" name="imagen"
							accept="image/*">
						<div class="form-text">Formatos admitidos: JPG/PNG. Máx:
							1MB.</div>
						<div class="col-8">
							<img id="preview" class="img-preview d-none rounded border"
								alt="Vista previa de la imagen">
						</div>
					</div>
				</div>

				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">Cancelar</button>
					<button type="submit" class="btn btn-primary"
						id="toastCreacionExitosaBtn">Aceptar</button>
				</div>
			</div>

		</form>
	</div>
</div>
