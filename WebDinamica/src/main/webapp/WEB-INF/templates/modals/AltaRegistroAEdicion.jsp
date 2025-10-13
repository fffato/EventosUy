<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="datatypes.DTTipoRegistro" %>

<%
String postAction = request.getParameter("postActionRegistro");
String nombreEd   = request.getParameter("nombreEdicionRegistro");

if (postAction == null || postAction.isBlank()) {
    postAction = request.getContextPath() + "/ediciones";
  }
  if (nombreEd == null) {
    Object n = request.getAttribute("nombre");
    nombreEd = (n == null) ? "" : n.toString();
  }

  @SuppressWarnings("unchecked")
  List<DTTipoRegistro> tiposReg = (List<DTTipoRegistro>) request.getAttribute("tipos");
%>

<div class="modal fade" id="modalRegistroAedicion"
     data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1"
     aria-labelledby="modalRegistroLabel" aria-hidden="true">
  <div class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
    <div class="modal-content">
      <form method="post" action="<%= postAction %>">
        <div class="modal-header">
          <h1 class="modal-title fs-5" id="modalRegistroLabel">Registro a edición de evento</h1>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
        </div>

        <div class="modal-body">
        
        <%
            String errRegistro = request.getParameter("err");
            if (errRegistro != null && !errRegistro.isBlank()) {
          %>
            <div class="alert alert-danger d-flex align-items-center mb-3" role="alert">
              <i class="bi bi-exclamation-triangle-fill me-2"></i>
              <span><%= errRegistro %></span>
            </div>
          <% } %>
        
        
          <!-- Hidden obligatorios para el servlet -->
          <input type="hidden" name="action" value="registrarseEdicion">
          <input type="hidden" name="nombreEdicion" value="<%= nombreEd %>">

          <!-- Tipo de registro -->
          <label for="tipoRegistro" class="form-label">Tipo de registro</label>
          <select class="form-select" id="tipoRegistro" name="idTipoRegistro" required>
            <option value="" selected disabled>Elige una opción</option>
            <%
              if (tiposReg != null) {
                for (DTTipoRegistro t : tiposReg) {
            %>
              <option value="<%= t.getId() %>"
                      data-costo="<%= (t.getCosto() == null ? "" : t.getCosto().toPlainString()) %>"
                      data-desc="<%= (t.getDescripcion() == null ? "" : t.getDescripcion()) %>">
                <%= (t.getNombre() == null ? ("Tipo #" + t.getId()) : t.getNombre()) %>
              </option>
            <%
                }
              }
            %>
          </select>

          <!-- Info dinámica del tipo elegido -->
          <div class="mt-3">
            <p id="infoRegistro" class="text-muted"></p>
          </div>

          <!-- Código de patrocinio (opcional) -->
          <a class="btn btn-outline-secondary btn-sm mt-2"
             data-bs-toggle="collapse" href="#bloquePatrocinio" role="button"
             aria-expanded="false" aria-controls="bloquePatrocinio">
            Tengo un código de patrocinio
          </a>

          <div class="collapse mt-2" id="bloquePatrocinio">
            <div class="card card-body">
              <label for="codigo" class="form-label">Código de patrocinio (opcional)</label>
              <input type="text" class="form-control" id="codigo" name="codigoPatrocinio" placeholder="ABC123">
              <div class="form-text">Si dispones de un código, ingrésalo para aplicar el patrocinio.</div>
            </div>
          </div>
        </div>

        <div class="modal-footer">
          <div class="modal-footer">
		  <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
		  <button type="submit" id="btnAceptarRegistro" class="btn btn-primary" disabled>
		    Aceptar
		  </button>
        </div>
      </form>
    </div>
  </div>
</div>

<script>
// Mostrar costo/descripcion del tipo seleccionado
(function() {
  var select = document.getElementById('tipoRegistro');
  var info   = document.getElementById('infoRegistro');
  if (!select || !info) return;

  function fmtMoney(x) {
    if (!x) return '';
    return '$' + x;
  }

  function updateInfo() {
    var opt = select.options[select.selectedIndex];
    if (!opt || !opt.value) {
      info.textContent = '';
      return;
    }
    var costo = opt.getAttribute('data-costo') || '';
    var desc  = opt.getAttribute('data-desc')  || '';
    var partes = [];
    if (costo) partes.push('Costo: ' + fmtMoney(costo));
    if (desc)  partes.push('Descripción: ' + desc);
    info.textContent = partes.join(' · ');
  }

  select.addEventListener('change', updateInfo);
})();
</script>

<script>
document.addEventListener('DOMContentLoaded', function () {
  const modal = document.getElementById('modalRegistroAedicion');
  if (!modal) return; 

  const form = modal.querySelector('form');
  const sel  = modal.querySelector('#tipoRegistro');
  const btn  = modal.querySelector('#btnAceptarRegistro');

  // si falta algo return
  if (!form || !sel || !btn) return;

  function syncButton() {
    const tieneValor = sel.value && sel.value.trim() !== '';
    btn.toggleAttribute('disabled', !tieneValor);
  }
  syncButton();

  // Cambios del select
  sel.addEventListener('change', syncButton);
  sel.addEventListener('input',  syncButton);

  modal.addEventListener('shown.bs.modal', syncButton);

  // Cerrar = reset 
  modal.addEventListener('hidden.bs.modal', () => {
    sel.selectedIndex = 0;
    syncButton();
  });

  form.addEventListener('submit', (e) => {
    if (btn.disabled || !sel.value) {
      e.preventDefault();
      e.stopPropagation();
      form.reportValidity(); 
    }
  });
});
</script>


