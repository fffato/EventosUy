<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<div class="modal fade" id="modalFinalizarEvento"
	data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1"
	aria-labelledby="modalFinalizarEventoLabel" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
		<div class="modal-content">
			<div class="modal-header bg-danger text-white">
				<h5 class="modal-title" id="modalFinalizarEventoLabel">
					<i class="bi bi-exclamation-triangle-fill me-2"></i> Finalizar Evento
				</h5>
				<button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">
				<p>¿Seguro que desea finalizar el evento?</p>
				<p class="text-danger"><strong>Advertencia:</strong> Una vez finalizado no hay vuelta atrás.</p>

				<form id="FinalizarEventoForm" novalidate action="<%= request.getContextPath() %>/eventos" method="post">
					<input type="hidden" name="accion" value="finalizarEvento">
					<input type="hidden" name="nombreEvento" id="nombreEventoInput" value="">
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
						<button type="submit" class="btn btn-danger">Finalizar</button>
					</div>
				</form>
			</div>
		</div>
	</div>
</div>