<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="publisher.DtInstitucion" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Alta de Usuario</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow-sm p-4 mx-auto" style="max-width: 700px;">
        <h3 class="mb-4 text-center">Registrar nuevo usuario</h3>

        <!-- Mostrar errores del servidor -->
        <% if (request.getAttribute("alertaError") != null) { %>
            <%= request.getAttribute("alertaError") %>
        <% } %>

        <div id="errorCliente" class="alert alert-danger d-none" role="alert"></div>

        <form id="altaUsuarioForm"
	      action="<%= request.getContextPath() %>/usuarios"
	      method="post"
	      enctype="multipart/form-data"
	      novalidate>

            <input type="hidden" name="accion" value="alta">
            <!-- Rol -->
            <div class="mb-4">
                <label for="rol" class="form-label">Tipo de usuario</label>
                <select class="form-select" id="rol" name="rol" required>
                    <option value="" selected disabled>Seleccione...</option>
                    <option value="asistente"   <%= "asistente".equals(request.getParameter("rol")) ? "selected" : "" %>>Asistente</option>
   					<option value="organizador" <%= "organizador".equals(request.getParameter("rol")) ? "selected" : "" %>>Organizador</option>
                </select>
            </div>

            <!-- Campos Asistente -->
            <div id="asistenteFields" class="d-none">
                <hr>
                <h5 class="mb-3">Datos de Asistente</h5>

                <div class="mb-3">
                    <label for="apellido" class="form-label">Apellido (obligatorio)</label>
                    <input type="text" class="form-control" id="apellido" name="apellido" value="<%= request.getParameter("apellido") != null ? request.getParameter("apellido") : "" %>">
                </div>

                <div class="mb-3">
                    <label for="fechaNac" class="form-label">Fecha de Nacimiento (obligatorio)</label>
                    <input type="date" class="form-control" id="fechaNac" name="fechaNac" value="<%= request.getParameter("fechaNac") != null ? request.getParameter("fechaNac") : "" %>">
                </div>

                <div class="mb-3">
                    <label for="institucion" class="form-label">Institución (opcional)</label>
                    <select class="form-select" id="institucion" name="institucion">
                        <option value="" selected>Seleccione una institución...</option>
                        <% 
                            List<DtInstitucion> instituciones =  (List<DtInstitucion>)request.getAttribute("instituciones");
                            if (instituciones != null) {
                                for (DtInstitucion inst : instituciones) {
                                    String selected = "";
                                    if (request.getParameter("institucion") != null &&
                                        request.getParameter("institucion").equals(inst.getNombre())) {
                                        selected = "selected";
                                    }
                        %>
                            <option value="<%= inst.getNombre() %>" <%= selected %>><%= inst.getNombre() %></option>
                        <% 
                                }
                            } 
                        %>
                    </select>
                </div>
            </div>

            <!-- Campos Organizador -->
            <div id="organizadorFields" class="d-none">
                <hr>
                <h5 class="mb-3">Datos de Organizador</h5>

                <div class="mb-3">
                    <label for="descripcion" class="form-label">Descripción (obligatorio)</label>
                    <textarea class="form-control" id="descripcion" name="descripcion" rows="3" ><%= request.getParameter("descripcion") != null ? request.getParameter("descripcion") : "" %></textarea>
                </div>

                <div class="mb-3">
                    <label for="webSite" class="form-label">Sitio Web (opcional)</label>
                    <input type="text" class="form-control" id="webSite" name="webSite"
                           placeholder="example.com o www.example.com" value="<%= request.getParameter("webSite") != null ? request.getParameter("webSite") : "" %>">
                </div>
            </div>

            <!-- Nickname -->
            <div class="mb-3">
                <label for="nickname" class="form-label">Nickname (obligatorio)</label>
                <input type="text" class="form-control" id="nickname" name="nickname" placeholder="nickUsuario"
                       value="<%= request.getParameter("nickname") != null ? request.getParameter("nickname") : "" %>" required>
            </div>

            <!-- Nombre -->
            <div class="mb-3">
                <label for="nombre" class="form-label">Nombre (obligatorio)</label>
                <input type="text" class="form-control" id="nombre" name="nombre" placeholder="nombreUsuario"
                       value="<%= request.getParameter("nombre") != null ? request.getParameter("nombre") : "" %>" required>
            </div>

            <!-- Correo -->
            <div class="mb-3">
                <label for="mail" class="form-label">Correo electrónico (obligatorio)</label>
                <input type="email" class="form-control" id="mail" name="mail" placeholder="usuario@dominio.com"
                       value="<%= request.getParameter("mail") != null ? request.getParameter("mail") : "" %>" required>
            </div>

            <!-- Contraseña -->
            <div class="mb-3">
                <label for="password" class="form-label">Contraseña (obligatorio)</label>
                <input type="password" class="form-control" id="password" name="password"
                value="<%= request.getParameter("password") != null ? request.getParameter("password") : "" %>" required>
            </div>

            <!-- Confirmar contraseña -->
            <div class="mb-3">
                <label for="passwordConfirm" class="form-label">Confirmar contraseña (obligatorio)</label>
                <input type="password" class="form-control" id="passwordConfirm" name="passwordConfirm"
                value="<%= request.getParameter("passwordConfirm") != null ? request.getParameter("passwordConfirm") : "" %>" required>
            </div>

			<!-- Imagen -->
            <div class="mb-3 text-center">
			       <img id="previewImg"
			     src="<%= request.getContextPath() + "/media/noimage.png" %>"
			     alt="Vista previa" class="img-thumbnail"
			     style="width:150px;height:150px;object-fit:cover;">
            </div>
            <div class="mb-3">
                <label for="img" class="form-label">Imagen de perfil (opcional)</label>
                <input type="file" class="form-control" id="img" name="img" accept="image/*">
            </div>

            

            <!-- Botones -->
            <div class="text-center mt-4">
                <button type="submit" class="btn btn-primary px-4">Dar de alta</button>
                <a href="home" class="btn btn-secondary px-4">Cancelar</a>
            </div>
        </form>
    </div>
</div>

<script>
  const form = document.getElementById('altaUsuarioForm');
  const submitBtn = form.querySelector('button[type="submit"]');

  const rolSelect = document.getElementById('rol');
  const asistenteFields = document.getElementById('asistenteFields');
  const organizadorFields = document.getElementById('organizadorFields');

  const nickInput = document.getElementById('nickname');
  const nombreInput = document.getElementById('nombre');
  const emailInput = document.getElementById('mail');
  const pass1Input = document.getElementById('password');
  const pass2Input = document.getElementById('passwordConfirm');

  
  const apellidoInput = document.getElementById('apellido');
  const fechaNacInput = document.getElementById('fechaNac');
  const descripcionInput = document.getElementById('descripcion');

  // Imagen
  const inputImg = document.getElementById('img');
  const previewImg = document.getElementById('previewImg');

  // Alert de errores
  const errorCliente = document.getElementById('errorCliente');

  // Mensaje abajo de confirmar contraseña
  const passMsg = document.createElement('div');
  passMsg.className = "mt-1 small";
  pass2Input.parentNode.appendChild(passMsg);


  function addObligatorio(labelEl) {
    if (!labelEl) return;
    if (labelEl.querySelector('[data-obligatorio-tag]')) return;
    const tag = document.createElement('span');
    tag.dataset.obligatorioTag = '1';
    tag.className = 'text-danger fw-semibold';
    tag.textContent = ' (Obligatorio)';
    labelEl.appendChild(tag);
  }
  function removeObligatorio(labelEl) {
    if (!labelEl) return;
    const tag = labelEl.querySelector('[data-obligatorio-tag]');
    if (tag) tag.remove();
  }
  function syncLabelForControl(ctrl) {
    const label = form.querySelector(`label[for="${ctrl.id}"]`);
    if (!label) return;
    if (ctrl.required) addObligatorio(label); else removeObligatorio(label);
  }
  function syncAllRequiredLabels() {
    // Revisa todos los controles relevantes del form
    form.querySelectorAll('input, select, textarea').forEach(syncLabelForControl);
  }

  // ---------- toggles de required por rol ----------
  function setRequired(el, isReq) {
    if (!el) return;
    el.required = !!isReq;
    syncLabelForControl(el);
  }
  function applyRoleRequireds() {
    const esAsistente = rolSelect.value === 'asistente';
    const esOrganizador = rolSelect.value === 'organizador';

    // Mostrar/ocultar bloques
    asistenteFields.classList.toggle('d-none', !esAsistente);
    organizadorFields.classList.toggle('d-none', !esOrganizador);

   
    [nickInput, nombreInput, emailInput, pass1Input, pass2Input, rolSelect].forEach(i => setRequired(i, true));

    // Dinámicos por rol
    setRequired(apellidoInput, esAsistente);
    setRequired(fechaNacInput, esAsistente);
    setRequired(descripcionInput, esOrganizador);
  }

  // ---------- validaciones ----------
  function validarPasswordsMsg() {
    const p1 = pass1Input.value.trim();
    const p2 = pass2Input.value.trim();
    if (!p1 && !p2) {
      passMsg.textContent = '';
      passMsg.classList.remove('text-danger','text-success');
      return;
    }
    if (p1 !== p2) {
      passMsg.textContent = ' Las contraseñas no coinciden.';
      passMsg.classList.add('text-danger');
      passMsg.classList.remove('text-success');
    } else {
      passMsg.textContent = ' Las contraseñas coinciden.';
      passMsg.classList.add('text-success');
      passMsg.classList.remove('text-danger');
    }
  }

  function updateSubmitState() {
    // Todos los required completos 
    const requiredControls = form.querySelectorAll('[required]');
    const allRequiredFilled = Array.from(requiredControls).every(el => {
      if (el.type === 'checkbox' || el.type === 'radio') return el.checked;
      return (el.value ?? '').trim() !== '';
    });

    // Email
    const emailOk = /^[^@\s]+@[^@\s]+\.[^@\s]+$/.test(emailInput.value.trim());

    // Passwords
    const p1 = pass1Input.value.trim();
    const p2 = pass2Input.value.trim();
    const passwordsOk = p1 !== '' && p1 === p2;

    submitBtn.disabled = !(allRequiredFilled && emailOk && passwordsOk);
  }

  // ---------- listeners ----------
  document.addEventListener('DOMContentLoaded', () => {
    // Sincroniza “(Obligatorio)” inicial para lo que ya trae required
    syncAllRequiredLabels();

    // Aplica requeridos dinámicos por rol (y vuelve a sincronizar)
    applyRoleRequireds();
    syncAllRequiredLabels();

    // Estado inicial boton
    updateSubmitState();
  });

  rolSelect.addEventListener('change', () => {
    applyRoleRequireds();
    updateSubmitState();
  });

  [pass1Input, pass2Input].forEach(el => {
    el.addEventListener('input', () => { validarPasswordsMsg(); updateSubmitState(); });
  });

  // Recalcular ante cambios en cualquier control del form
  form.querySelectorAll('input, select, textarea').forEach(el => {
    el.addEventListener('input', updateSubmitState);
    el.addEventListener('change', updateSubmitState);
  });

  // Validacion de fecha de nacimiento (solo si es asistente y hay valor)
  form.addEventListener('submit', (e) => {
    errorCliente.classList.add('d-none');
    errorCliente.textContent = "";

    const p1 = pass1Input.value.trim();
    const p2 = pass2Input.value.trim();
    if (p1 !== p2) {
      e.preventDefault();
      errorCliente.textContent = "Las contraseñas no coinciden.";
      errorCliente.classList.remove('d-none');
      window.scrollTo({ top: 0, behavior: 'smooth' });
      return;
    }

    if (rolSelect.value === 'asistente' && fechaNacInput.value) {
      const fechaNac = new Date(fechaNacInput.value);
      const hoy = new Date(); hoy.setHours(0,0,0,0);
      if (fechaNac > hoy) {
        e.preventDefault();
        errorCliente.textContent = "La fecha de nacimiento no puede ser posterior a la actual.";
        errorCliente.classList.remove('d-none');
        window.scrollTo({ top: 0, behavior: 'smooth' });
        return;
      }
    }
  });

  // Vista previa de imagen
  inputImg.addEventListener('change', function () {
    const file = this.files?.[0];
    if (file) {
      const reader = new FileReader();
      reader.onload = e => previewImg.src = e.target.result;
      reader.readAsDataURL(file);
    }
  });
</script>
</body>
</html>
