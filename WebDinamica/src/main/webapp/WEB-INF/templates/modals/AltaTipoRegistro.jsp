<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<div class="modal fade" id="miModal" tabindex="-1" aria-hidden="true">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Nuevo tipo de Registro</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Cerrar"></button>
			</div>
			<div class="modal-body">
				<form id="formAltaTipoRegistro" novalidate>

					<div class="mb-3">

						<label for="Nombre:" class="form-label">Nombre:</label> <input
							type="text" class="form-control" id="nombre"
							placeholder="Ingresa el nombre del tipo de registro" required>
						<div class="invalid-feedback">El nombre no puede estar
							vacio.</div>
					</div>
					<div class="mb-3">
						<label for="Descripcion:" class="form-label">Descripcion:</label>
						<textarea class="form-control" id="descripcion" rows="3"
							placeholder="Ingresa el detalle" required></textarea>
						<div class="invalid-feedback">La descripcion no puede estar
							vacia.</div>
					</div>
					<div class="mb-3">
						<label for="costo" class="form-label">Costo:</label> <input
							type="number" class="form-control" id="costo"
							placeholder="Ingresa el costo" min="0" step="0.01" required>
						<div class="invalid-feedback">Ingrese un costo valido.</div>
					</div>
					<div class="mb-3">
						<label for="cupo" class="form-label">Cupo:</label> <input
							type="number" class="form-control" id="cupo"
							placeholder="Ingresa los cupos disponibles" min="1" step="1"
							required>
						<div class="invalid-feedback">Ingrese un cupo valido.</div>
					</div>
				</form>
			</div>
			<div class="modal-footer">
				<button type="reset" class="btn btn-secondary"
					data-bs-dismiss="modal">Cancelar</button>
				<button type="submit" form="formAltaTipoRegistro"
					class="btn btn-primary">Dar de Alta</button>
			</div>
		</div>
	</div>
</div>
