<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="publisher.DtTipoRegistro" %>
<%@ page import="publisher.DtInstitucionArray" %>
<%@ page import="publisher.DtInstitucion" %>

<div class="modal fade" id="modalAltaPatrocinio" tabindex="-1" aria-labelledby="labelAltaPatrocinio" aria-hidden="true">
  <div class="modal-dialog modal-lg"><!-- sin scrollable, grande para que entre todo -->
    <div class="modal-content">

      <form id="formAltaPatrocinio" method="post" action="${param.postAction}" novalidate>
        <!-- para el switch del servlet -->
        <input type="hidden" name="action" value="altaPatrocinio">
        <!-- edición destino -->
        <input type="hidden" name="nombreEdicion" value="${param.nombreEdicion}">

        <div class="modal-header">
          <h1 class="modal-title fs-5" id="labelAltaPatrocinio">Nuevo Patrocinio</h1>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
        </div>

        <div class="modal-body">
        
  <%
  String errPat = request.getParameter("errPat");
  if (errPat != null && !errPat.isBlank()) {
%>
  <div class="alert alert-danger" role="alert"><%= errPat %></div>
<%
  }
%>
          <%
          	  DtInstitucionArray array = (DtInstitucionArray) request.getAttribute("instituciones");
	          List<DtInstitucion> instituciones = array.getItem();
              boolean hayInstituciones = (instituciones != null && !instituciones.isEmpty());

            // tipos (de la edición actual)
            Object tiposObj = request.getAttribute("tipos");
            List<DtTipoRegistro> tiposList = null;
            if (tiposObj instanceof List) {
              tiposList = (List<DtTipoRegistro>) tiposObj;
            } else if (tiposObj instanceof Collection) {
              tiposList = new ArrayList<>((Collection<DtTipoRegistro>) tiposObj);
            }
            boolean hayTipos = (tiposList != null && !tiposList.isEmpty());

            // niveles (opcional)
            Object nivObj = request.getAttribute("niveles");
            List<String> niveles = null;
            if (nivObj instanceof List) niveles = (List<String>) nivObj;
            boolean hayNiveles = (niveles != null && !niveles.isEmpty());
          %>

          <div class="mb-3">
            <label for="institucionId" class="form-label">Institución patrocinadora</label>
            <select class="form-select" id="institucionId" name="institucionId" <%= hayInstituciones ? "" : "disabled" %> required>
              <option value="" selected disabled><%= hayInstituciones ? "Elige una opción" : "No hay instituciones disponibles" %></option>
              <%
                if (hayInstituciones) {
                  for (Object it : instituciones) {
                    String value; String label;
                    try {
                      java.lang.reflect.Method idI = it.getClass().getMethod("getId");
                      java.lang.reflect.Method nomI = it.getClass().getMethod("getNombre");
                      Object id  = idI.invoke(it);
                      Object nom = nomI.invoke(it);
                      value = (id == null) ? "" : String.valueOf(id);
                      label = (nom == null) ? "" : String.valueOf(nom);
                    } catch (Exception ignore) {
                      value = String.valueOf(it);
                      label = value;
                    }
              %>
                <option value="<%= value %>"><%= label %></option>
              <%
                  }
                }
              %>
            </select>
            <div class="invalid-feedback">Seleccioná una institución.</div>
          </div>

          <div class="mb-3">
  <label for="idTipoRegistro" class="form-label">Tipo de registro</label>
  <select class="form-select" id="idTipoRegistro" name="idTipoRegistro" <%= hayTipos ? "" : "disabled" %> required>
    <option value="" selected disabled><%= hayTipos ? "Elige una opción" : "No hay tipos disponibles" %></option>
    <%
      if (hayTipos) {
        for (DtTipoRegistro tr : tiposList) {
          String optVal;
          try {
            java.lang.reflect.Method idTipo = tr.getClass().getMethod("getId");
            Object id = idTipo.invoke(tr);
            optVal = (id == null) ? tr.getNombre() : String.valueOf(id);
          } catch (Exception e) {
            optVal = tr.getNombre();
          }
          String costoStr = (tr.getCosto() != null) ? tr.getCosto().toPlainString() : "";
    %>
      <option value="<%= optVal %>" data-costo="<%= costoStr %>"><%= tr.getNombre() %></option>
    <%
        }
      }
    %>
  </select>
  <div class="invalid-feedback">Seleccioná un tipo de registro.</div>
</div>

          <div class="mb-3">
            <label for="nivel" class="form-label">Nivel de patrocinio</label>
            <select class="form-select" id="nivel" name="nivel" required>
              <%
                if (hayNiveles) {
              %>
                <option value="" selected disabled>Elige una opción</option>
              <%
                  for (String n : niveles) {
              %>
                <option value="<%= n %>"><%= n %></option>
              <%
                  }
                } else {
              %>
                <option value="PLATINO">PLATINO</option>
                <option value="ORO">ORO</option>
                <option value="PLATA">PLATA</option>
                <option value="BRONCE">BRONCE</option>
              <%
                }
              %>
            </select>
            <div class="invalid-feedback">Seleccioná un nivel.</div>
          </div>

          <div class="mb-3">
            <label for="aporte" class="form-label">Aporte económico</label>
            <input type="number" class="form-control" id="aporte" name="aporte" placeholder="Aporte" min="0" step="0.01" required>
            <div class="invalid-feedback">Ingresá un aporte válido.</div>
          </div>

          <div class="mb-3">
            <label for="entradasGratis" class="form-label">Cupos gratuitos</label>
            <input type="number" class="form-control" id="entradasGratis" name="entradasGratis" placeholder="Cupos" min="0" step="1" required>
            <div class="invalid-feedback" id="msgCuposInvalidos">Ingresá una cantidad válida.</div>
          </div>

          <div class="mb-3">
            <label for="codigo" class="form-label">Código de patrocinio</label>
            <input type="text" class="form-control" id="codigo" name="codigo" placeholder="Código" required>
            <div class="invalid-feedback">Ingresá un código.</div>
          </div>
        </div><!-- /modal-body -->

        <div class="modal-footer">
          <button type="reset" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
          <button type="submit" class="btn btn-primary">Dar de Alta</button>
        </div>
      </form>

    </div>
  </div>
</div>

<script>
document.addEventListener('DOMContentLoaded', () => {
  const form         = document.getElementById('formAltaPatrocinio');
  const aporteInput  = document.getElementById('aporte');
  const gratisInput  = document.getElementById('entradasGratis');
  const tipoSelect   = document.getElementById('idTipoRegistro');
  const codigoInput  = document.getElementById('codigo');

  if (!form) return;

  const clearCustom = () => { if (gratisInput) gratisInput.setCustomValidity(''); };
  [aporteInput, gratisInput, tipoSelect].forEach(el => {
    if (!el) return;
    el.addEventListener('input', clearCustom);
    el.addEventListener('change', clearCustom);
  });

  form.addEventListener('submit', (ev) => {
    if (codigoInput) codigoInput.value = codigoInput.value.trim();

    // Validación del 20 porcitneto
    if (gratisInput) gratisInput.setCustomValidity('');

    const aporte = aporteInput ? parseFloat(String(aporteInput.value).replace(',', '.')) : NaN;
    const gratis = gratisInput ? parseInt(gratisInput.value, 10) : NaN;

    let costo = NaN;
    if (tipoSelect && tipoSelect.selectedIndex > 0) {
      const opt = tipoSelect.options[tipoSelect.selectedIndex];
      const raw = opt.getAttribute('data-costo') || '';
      costo = raw ? parseFloat(String(raw).replace(',', '.')) : NaN;
    }

    if (Number.isFinite(aporte) && Number.isFinite(gratis) && Number.isFinite(costo)) {
      const totalGratis = gratis * costo;   
      const maxGratis   = aporte * 0.20; 
      if (totalGratis > maxGratis) {
    	  const msg = `El valor total de los cupos gratuitos ($${totalGratis.toFixed(2)}) supera el 20 % del aporte ($${maxGratis.toFixed(2)}).`;
    	  if (gratisInput) {
    	    gratisInput.setCustomValidity(msg);
    	    const feedback = document.getElementById('msgCuposInvalidos');
    	    if (feedback) feedback.textContent = msg;
    	  }
    	} else {
    	  const feedback = document.getElementById('msgCuposInvalidos');
    	  if (feedback) feedback.textContent = 'Ingresá una cantidad válida.';
    	}
    }

    if (!form.checkValidity()) {
      ev.preventDefault();
      ev.stopPropagation();
    }
    form.classList.add('was-validated');
  });
});
</script>


