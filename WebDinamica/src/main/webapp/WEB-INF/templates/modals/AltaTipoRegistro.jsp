<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<div class="modal fade" id="modalAltaTipoRegistro" tabindex="-1" aria-hidden="true">
	<div class="modal-dialog modal-lg">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Nuevo tipo de Registro</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Cerrar"></button>
			</div>
			
			<form id="formAltaTipoRegistro" method="post" action="${param.postAction}" novalidate>

  <!-- PARA PODER PONER EN EL SWITCH SEGUN QUE ACTION QUIERO QUE HAGA EL SERVLET, EN ESTE CASO SI LO LLAMO DESDE ACA SERIA ALTATIPOREGISTRO -->
  <input type="hidden" name="action" value="altaTipoRegistro">

  <!-- nombre de la edición en la que estamos -->
  <input type="hidden" name="nombreEdicion" value="${param.nombreEdicion}">
			
			<div class="modal-body">
			<%
  String errTR = request.getParameter("errTR");
  if (errTR != null && !errTR.isBlank()) {
%>
  <div class="alert alert-danger" role="alert"><%= errTR %></div>
<%
  }
%>
			

					<div class="mb-3">

						<label for="nombre" class="form-label">Nombre</label>
            <input
              type="text" class="form-control" id="nombre" name="nombre"
              placeholder="Ingresa el nombre del tipo de registro"
              value="<%= request.getParameter("nombre") != null ? request.getParameter("nombre") : "" %>"
              required>
            <div class="invalid-feedback">El nombre no puede estar vacío.</div>
          </div>
					<div class="mb-3">
						<label for="descripcion" class="form-label">Descripción</label>
						<textarea class="form-control" id="descripcion" name="descripcion" rows="3"
							placeholder="Ingresa el detalle" required><%= request.getParameter("descripcion") != null ? request.getParameter("descripcion") : "" %></textarea>
						<div class="invalid-feedback">La descripción no puede estar vacía.</div>
					</div>
					<div class="mb-3">
						<label for="costo" class="form-label">Costo</label>
						<input type="number" class="form-control" id="costo" name="costo"
							placeholder="Ingresa el costo" min="0" step="0.01"
							value="<%= request.getParameter("costo") != null ? request.getParameter("costo") : "" %>"
							required>
						<div class="invalid-feedback">Ingrese un costo válido.</div>
					</div>
					<div class="mb-3">
						<label for="cupo" class="form-label">Cupo</label>
						<input type="number" class="form-control" id="cupo" name="cupo"
							placeholder="Ingresa los cupos disponibles" min="1" step="1"
							value="<%= request.getParameter("cupo") != null ? request.getParameter("cupo") : "" %>"
							required>
						<div class="invalid-feedback">Ingrese un cupo válido.</div>
					</div>
				</div>
					
				</form>
			<div class="modal-footer">
				<button type="reset" class="btn btn-secondary"
					data-bs-dismiss="modal">Cancelar</button>
				<button type="submit" form="formAltaTipoRegistro"
					class="btn btn-primary">Dar de Alta</button>
			</div>
		</div>
	</div>
</div>
<script>
document.addEventListener('DOMContentLoaded', () => {
  const form = document.getElementById('formAltaTipoRegistro');
  if (!form) return;

  form.addEventListener('submit', (event) => {
    // evitar que "   " pase la validación
    const nombre = document.getElementById('nombre');
    const desc   = document.getElementById('descripcion');
    if (nombre) nombre.value = nombre.value.trim();
    if (desc)   desc.value   = desc.value.trim();

    if (!form.checkValidity()) {
      event.preventDefault();
      event.stopPropagation();
    }
    form.classList.add('was-validated');
  }, false);
});
</script>
