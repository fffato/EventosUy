<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Map" %>
<%
    Map<String, String> errores = (Map<String, String>) request.getAttribute("errores");
    Map<String, String[]> formData = (Map<String, String[]>) request.getAttribute("formData");
    if (formData == null) formData = Map.of();
%>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Alta de Usuario</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
<style>
    .text-danger { font-size: 0.875em; }
</style>
</head>
<body>

<div class="container mt-5 mb-5">
    <div class="row justify-content-center">
        <div class="col-md-7">
            <div class="card shadow p-4">
                <h3 class="mb-4 text-center">Alta de Usuario</h3>

                <% if (errores != null && errores.get("general") != null) { %>
                    <div class="alert alert-danger"><%= errores.get("general") %></div>
                <% } %>

                <form method="post" action="usuarios" id="altaForm" novalidate>
                    <input type="hidden" name="action" value="alta">

                    <!-- Nickname -->
                    <div class="mb-3">
                        <label for="nickname" class="form-label">Nickname</label>
                        <input type="text" class="form-control" id="nickname" name="nickname"
                               value="<%= formData.getOrDefault("nickname", new String[]{""})[0] %>" required>
                        <div class="text-danger"><%= errores != null && errores.get("nickname") != null ? errores.get("nickname") : "" %></div>
                    </div>

                    <!-- Nombre -->
                    <div class="mb-3">
                        <label for="nombre" class="form-label">Nombre</label>
                        <input type="text" class="form-control" id="nombre" name="nombre"
                               value="<%= formData.getOrDefault("nombre", new String[]{""})[0] %>" required>
                        <div class="text-danger"><%= errores != null && errores.get("nombre") != null ? errores.get("nombre") : "" %></div>
                    </div>

                    <!-- Correo -->
                    <div class="mb-3">
                        <label for="mail" class="form-label">Correo electrónico</label>
                        <input type="email" class="form-control" id="mail" name="mail"
                               value="<%= formData.getOrDefault("mail", new String[]{""})[0] %>" required>
                        <div class="text-danger"><%= errores != null && errores.get("mail") != null ? errores.get("mail") : "" %></div>
                    </div>

                    <!-- Contraseña -->
                    <div class="mb-3">
                        <label for="password" class="form-label">Contraseña</label>
                        <input type="password" class="form-control" id="password" name="password" required>
                        <div class="text-danger"><%= errores != null && errores.get("password") != null ? errores.get("password") : "" %></div>
                    </div>

                    <!-- Confirmar contraseña -->
                    <div class="mb-3">
                        <label for="passwordConfirm" class="form-label">Confirmar contraseña</label>
                        <input type="password" class="form-control" id="passwordConfirm" name="passwordConfirm" required>
                        <div class="text-danger"><%= errores != null && errores.get("passwordConfirm") != null ? errores.get("passwordConfirm") : "" %></div>
                    </div>

                    <!-- Rol -->
                    <div class="mb-3">
                        <label for="rol" class="form-label">Tipo de usuario</label>
                        <select class="form-select" id="rol" name="rol" required>
                            <option value="">Seleccionar</option>
                            <option value="asistente" <%= "asistente".equals(formData.getOrDefault("rol", new String[]{""})[0]) ? "selected" : "" %>>Asistente</option>
                            <option value="organizador" <%= "organizador".equals(formData.getOrDefault("rol", new String[]{""})[0]) ? "selected" : "" %>>Organizador</option>
                        </select>
                    </div>

                    <!-- Campos Asistente -->
                    <div id="asistenteFields" style="display:none;">
                        <div class="mb-3">
                            <label for="apellido" class="form-label">Apellido</label>
                            <input type="text" class="form-control" id="apellido" name="apellido"
                                   value="<%= formData.getOrDefault("apellido", new String[]{""})[0] %>" required>
                        </div>
                        <div class="mb-3">
                            <label for="fechaNac" class="form-label">Fecha de nacimiento</label>
                            <input type="date" class="form-control" id="fechaNac" name="fechaNac"
                                   value="<%= formData.getOrDefault("fechaNac", new String[]{""})[0] %>" required>
                        </div>
                    </div>

                    <!-- Campos Organizador -->
                    <div id="organizadorFields" style="display:none;">
                        <div class="mb-3">
                            <label for="descripcion" class="form-label">Descripción</label>
                            <textarea class="form-control" id="descripcion" name="descripcion" rows="3" required><%= formData.getOrDefault("descripcion", new String[]{""})[0] %></textarea>
                        </div>
                        <div class="mb-3">
                            <label for="webSite" class="form-label">Sitio web</label>
                            <input type="url" class="form-control" id="webSite" name="webSite"
                                   value="<%= formData.getOrDefault("webSite", new String[]{""})[0] %>">
                            <div class="text-danger"><%= errores != null && errores.get("webSite") != null ? errores.get("webSite") : "" %></div>
                        </div>
                    </div>

                    <div class="text-center">
                        <button type="submit" class="btn btn-primary px-4">Dar de alta</button>
                        <a href="usuarios" class="btn btn-secondary px-4">Cancelar</a>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>

<script>
    const rolSelect = document.getElementById('rol');
    const asistenteFields = document.getElementById('asistenteFields');
    const organizadorFields = document.getElementById('organizadorFields');

    function toggleFields() {
        if (rolSelect.value === 'asistente') {
            asistenteFields.style.display = 'block';
            organizadorFields.style.display = 'none';
        } else if (rolSelect.value === 'organizador') {
            asistenteFields.style.display = 'none';
            organizadorFields.style.display = 'block';
        } else {
            asistenteFields.style.display = 'none';
            organizadorFields.style.display = 'none';
        }
    }

    rolSelect.addEventListener('change', toggleFields);
    toggleFields(); // inicial

    // Validación simple de coincidencia de contraseñas
    document.getElementById('altaForm').addEventListener('submit', function(e) {
        const pass = document.getElementById('password').value;
        const passConf = document.getElementById('passwordConfirm').value;
        if (pass !== passConf) {
            e.preventDefault();
            alert('Las contraseñas no coinciden.');
        }
    });
</script>

</body>
</html>
