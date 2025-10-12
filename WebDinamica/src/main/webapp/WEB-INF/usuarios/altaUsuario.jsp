<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="datatypes.DTInstitucion" %>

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

        <form id="altaUsuarioForm" action="usuarios" method="post" enctype="multipart/form-data" novalidate>
            <input type="hidden" name="accion" value="alta">

            <!-- Nickname -->
            <div class="mb-3">
                <label for="nickname" class="form-label">Nickname</label>
                <input type="text" class="form-control" id="nickname" name="nickname"
                       value="<%= request.getParameter("nickname") != null ? request.getParameter("nickname") : "" %>" required>
            </div>

            <!-- Nombre -->
            <div class="mb-3">
                <label for="nombre" class="form-label">Nombre</label>
                <input type="text" class="form-control" id="nombre" name="nombre"
                       value="<%= request.getParameter("nombre") != null ? request.getParameter("nombre") : "" %>" required>
            </div>

            <!-- Correo -->
            <div class="mb-3">
                <label for="mail" class="form-label">Correo electrónico</label>
                <input type="email" class="form-control" id="mail" name="mail"
                       value="<%= request.getParameter("mail") != null ? request.getParameter("mail") : "" %>" required>
            </div>

            <!-- Contraseña -->
            <div class="mb-3">
                <label for="password" class="form-label">Contraseña</label>
                <input type="password" class="form-control" id="password" name="password" required>
            </div>

            <!-- Confirmar contraseña -->
            <div class="mb-3">
                <label for="passwordConfirm" class="form-label">Confirmar contraseña</label>
                <input type="password" class="form-control" id="passwordConfirm" name="passwordConfirm" required>
            </div>

            <!-- Imagen -->
            <div class="mb-3 text-center">
                <img id="previewImg" src="<%= getServletContext().getContextPath() + "/media/default.png" %>" 
                     alt="Vista previa" class="img-thumbnail" style="width: 150px; height: 150px; object-fit: cover;">
            </div>
            <div class="mb-3">
                <label for="img" class="form-label">Imagen de perfil (opcional)</label>
                <input type="file" class="form-control" id="img" name="img" accept="image/*">
            </div>

            <!-- Rol -->
            <div class="mb-4">
                <label for="rol" class="form-label">Tipo de usuario</label>
                <select class="form-select" id="rol" name="rol" required>
                    <option value="" selected disabled>Seleccione...</option>
                    <option value="asistente">Asistente</option>
                    <option value="organizador">Organizador</option>
                </select>
            </div>

            <!-- Campos Asistente -->
            <div id="asistenteFields" class="d-none">
                <hr>
                <h5 class="mb-3">Datos de Asistente</h5>

                <div class="mb-3">
                    <label for="apellido" class="form-label">Apellido</label>
                    <input type="text" class="form-control" id="apellido" name="apellido">
                </div>

                <div class="mb-3">
                    <label for="fechaNac" class="form-label">Fecha de Nacimiento</label>
                    <input type="date" class="form-control" id="fechaNac" name="fechaNac">
                </div>

                <div class="mb-3">
                    <label for="institucion" class="form-label">Institución (opcional)</label>
                    <select class="form-select" id="institucion" name="institucion">
                        <option value="" selected>Seleccione una institución...</option>
                        <% 
                            List<DTInstitucion> instituciones = (List<DTInstitucion>) request.getAttribute("instituciones");
                            if (instituciones != null) {
                                for (DTInstitucion inst : instituciones) {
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
                    <label for="descripcion" class="form-label">Descripción</label>
                    <textarea class="form-control" id="descripcion" name="descripcion" rows="3"></textarea>
                </div>

                <div class="mb-3">
                    <label for="webSite" class="form-label">Sitio Web (opcional)</label>
                    <input type="text" class="form-control" id="webSite" name="webSite"
                           placeholder="example.com o www.example.com">
                </div>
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
    const rolSelect = document.getElementById('rol');
    const asistenteFields = document.getElementById('asistenteFields');
    const organizadorFields = document.getElementById('organizadorFields');
    const form = document.getElementById('altaUsuarioForm');
    const errorCliente = document.getElementById('errorCliente');
    const inputImg = document.getElementById('img');
    const previewImg = document.getElementById('previewImg');

    // Mostrar campos dependiendo del rol
    rolSelect.addEventListener('change', () => {
        asistenteFields.classList.toggle('d-none', rolSelect.value !== 'asistente');
        organizadorFields.classList.toggle('d-none', rolSelect.value !== 'organizador');
    });

    // Validar contraseñas, email y fecha antes de enviar
    form.addEventListener('submit', function (e) {
        const pass1 = document.getElementById('password').value.trim();
        const pass2 = document.getElementById('passwordConfirm').value.trim();
        const email = document.getElementById('mail').value.trim();
        const fechaNacInput = document.getElementById('fechaNac');

        // Limpiar mensajes previos
        errorCliente.classList.add('d-none');
        errorCliente.textContent = "";

        // Validar contraseñas
        if (pass1 !== pass2) {
            e.preventDefault();
            errorCliente.textContent = "Las contraseñas no coinciden.";
            errorCliente.classList.remove('d-none');
            window.scrollTo({ top: 0, behavior: 'smooth' });
            return;
        }

        // Validar email
        const emailRegex = /^[^@\s]+@[^@\s]+\.[^@\s]+$/;
        if (!emailRegex.test(email)) {
            e.preventDefault();
            errorCliente.textContent = "El correo electrónico no tiene un formato válido (ejemplo: usuario@dominio.com).";
            errorCliente.classList.remove('d-none');
            window.scrollTo({ top: 0, behavior: 'smooth' });
            return;
        }

        // Validar fecha de nacimiento
        if (rolSelect.value === 'asistente' && fechaNacInput.value) {
            const fechaNac = new Date(fechaNacInput.value);
            const hoy = new Date();
            hoy.setHours(0, 0, 0, 0); // ignorar horaa

            if (fechaNac > hoy) {
                e.preventDefault();
                errorCliente.textContent = "La fecha de nacimiento no puede ser posterior a la actual.";
                errorCliente.classList.remove('d-none');
                window.scrollTo({ top: 0, behavior: 'smooth' });
                return;
            }
        }
    });

    // Vista previa de la imagen cargada
    inputImg.addEventListener('change', function() {
        const file = this.files[0];
        if (file) {
            const reader = new FileReader();
            reader.onload = e => previewImg.src = e.target.result;
            reader.readAsDataURL(file);
        }
    });
</script>


</body>
</html>
