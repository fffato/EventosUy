<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<div class="modal fade" id="modalAltaInstitucion"
	data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1"
	aria-labelledby="staticBackdropLabel" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
		<div class="modal-content">
			<div class="modal-header">
				<h1 class="modal-title fs-5" id="staticBackdropLabel">Nueva
					Institución</h1>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">


				<form id="altaEventoForm" novalidate>
					<!-- Nombre (único en la plataforma) -->
					<div class="mb-3">
						<label for="nombre" class="form-label">Nombre de la
							Institucion<span class="text-danger">(único)</span>
						</label> <input type="text" class="form-control" id="nombre" name="nombre"
							required minlength="2" placeholder="Ingrese nombre: ">
						<div class="invalid-feedback" id="nombreFeedback">Debe
							ingresar un nombre válido.</div>

					</div>


					<!-- Sitio web -->
					<div class="mb-3">
						<label for="sitio" class="form-label">Sitio</label> <input
							type="url" class="form-control" id="sitio" name="sitio"
							maxlength="10" placeholder="https:">
						<div class="invalid-feedback">Ingresar url válido</div>
					</div>


					<!-- Descripción -->
					<div class="mb-3">
						<label for="descripcion" class="form-label">Descripción</label>
						<textarea class="form-control" id="descripcion" name="descripcion"
							rows="4" placeholder="Descripción..." required></textarea>
						<div class="invalid-feedback">La descripción es obligatoria.</div>
					</div>

					<!-- Imagen (opcional) -->
					<div class="mb-3">
						<label for="imagen" class="form-label">Imagen (opcional)</label> <input
							class="form-control" type="file" id="imagen" name="imagen"
							accept="image/*">
						<div class="form-text">Formatos admitidos: JPG/PNG. Máx:
							1MB.</div>
						<div class="mt-2">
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
			</form>
		</div>
	</div>
</div>
