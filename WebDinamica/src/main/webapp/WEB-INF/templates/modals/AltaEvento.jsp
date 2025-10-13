<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<div class="modal fade" id="modalAltaEvento" data-bs-backdrop="static"
	data-bs-keyboard="false" tabindex="-1"
	aria-labelledby="staticBackdropLabel" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
		<div class="modal-content">
			<div class="modal-header">
				<h1 class="modal-title fs-5" id="staticBackdropLabel">Crear
					Evento</h1>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">


				<form id="altaEventoForm" novalidate>
					<!-- Nombre (único en la plataforma) -->
					<div class="mb-3">
						<label for="nombre" class="form-label">Nombre <span
							class="text-danger">(único)</span></label> <input type="text"
							class="form-control" id="nombre" name="nombre" required
							minlength="2" placeholder="Nombre único en la plataforma">
						<div class="invalid-feedback" id="nombreFeedback">Debe
							ingresar un nombre válido.</div>
						<div class="form-text" id="nombreCheckText">Comprobando
							disponibilidad...</div>
					</div>


					<!-- Sigla -->
					<div class="mb-3">
						<label for="sigla" class="form-label">Sigla</label> <input
							type="text" class="form-control" id="sigla" name="sigla"
							maxlength="10" placeholder="Sigla (ej: ABC)">
						<div class="invalid-feedback">La sigla no puede superar 10
							caracteres.</div>
					</div>


					<!-- Descripción -->
					<div class="mb-3">
						<label for="descripcion" class="form-label">Descripción</label>
						<textarea class="form-control" id="descripcion" name="descripcion"
							rows="4" placeholder="Descripción breve..." required></textarea>
						<div class="invalid-feedback">La descripción es obligatoria.</div>
					</div>


					<!-- Categorías (al menos una) -->
					<fieldset class="mb-3">
						<legend class="col-form-label">
							Categorías <span class="text-danger">(elige al menos una)</span>
						</legend>
						<div class="form-check">
							<input class="form-check-input categoria" type="checkbox"
								value="educacion" id="cat-educacion" name="categorias">
							<label class="form-check-label" for="cat-educacion">Deporte</label>
						</div>
						<div class="form-check">
							<input class="form-check-input categoria" type="checkbox"
								value="salud" id="cat-salud" name="categorias"> <label
								class="form-check-label" for="cat-salud">Salud</label>
						</div>
						<div class="form-check">
							<input class="form-check-input categoria" type="checkbox"
								value="tecnologia" id="cat-tecnologia" name="categorias">
							<label class="form-check-label" for="cat-tecnologia">Tecnología</label>
						</div>
						<div class="form-check">
							<input class="form-check-input categoria" type="checkbox"
								value="cultura" id="cat-cultura" name="categorias"> <label
								class="form-check-label" for="cat-cultura">Cultura</label>
						</div>

						<div class="invalid-feedback d-block" id="categoriasFeedback"
							style="display: none;">Selecciona al menos una categoría.</div>
					</fieldset>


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
