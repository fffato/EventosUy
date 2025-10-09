<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="datatypes.*, java.time.format.DateTimeFormatter, jakarta.servlet.http.HttpServletRequest" %>

<%
    DTUsuario usuario = (DTUsuario) request.getAttribute("usuarioEditar");
    if (usuario == null) {
        response.sendRedirect("usuarios");
        return;
    }
    DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
%>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Editar Perfil - <%= usuario.getNickname() %></title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</head>
<body>
<jsp:include page="/WEB-INF/templates/nav.jsp" />

<div class="container mt-4">
    <h2>Editar Perfil: <%= usuario.getNombre() %></h2>
    <form method="post" action="usuarios" enctype="multipart/form-data" id="editarPerfilForm">
        <input type="hidden" name="nickname" value="<%= usuario.getNickname() %>">

        <!-- Imagen -->
        <div class="mb-3 text-center">
            <img id="profilePreview" src="<%= usuario.getImg() != null && !usuario.getImg().isEmpty() 
                                             ? usuario.getImg() 
                                             : ((HttpServletRequest)pageContext.getRequest()).getContextPath() + "/media/noimagen.png" %>" 
                 alt="Foto de perfil" class="rounded-circle border" style="width:150px;height:150px;object-fit:cover;">
            <div class="mt-2">
                <input type="file" id="profileImage" name="profileImage" class="form-control" accept="image/*">
            </div>
        </div>

        <!-- Nombre -->
        <div class="mb-3">
            <label for="nombre" class="form-label">Nombre</label>
            <input type="text" class="form-control" id="nombre" name="nombre" value="<%= usuario.getNombre() %>" required>
        </div>

        <% if(usuario instanceof DTAsistente) { 
            DTAsistente asistente = (DTAsistente) usuario;
        %>
            <!-- Apellido -->
            <div class="mb-3">
                <label for="apellido" class="form-label">Apellido</label>
                <input type="text" class="form-control" id="apellido" name="apellido" value="<%= asistente.getApellido() %>" required>
            </div>

            <!-- Fecha de nacimiento -->
            <div class="mb-3">
                <label for="fechaNac" class="form-label">Fecha de nacimiento</label>
                <input type="date" class="form-control" id="fechaNac" name="fechaNac" value="<%= asistente.getFechaNac() %>" required>
            </div>
        <% } else if(usuario instanceof DTOrganizador) {
            DTOrganizador org = (DTOrganizador) usuario;
        %>
            <!-- Descripción -->
            <div class="mb-3">
                <label for="descripcion" class="form-label">Descripción</label>
                <textarea class="form-control" id="descripcion" name="descripcion" rows="3" required><%= org.getDescripcion() %></textarea>
            </div>

            <!-- Sitio Web -->
            <div class="mb-3">
                <label for="webSite" class="form-label">Sitio Web</label>
                <input type="url" class="form-control" id="webSite" name="webSite" value="<%= org.getWebSite() %>">
            </div>
        <% } %>

        <!-- Contraseña -->
        <div class="mb-3">
            <label for="password" class="form-label">Nueva Contraseña</label>
            <input type="password" class="form-control" id="password" name="password" placeholder="Dejar vacío para no cambiar">
        </div>

        <!-- Botones -->
        <div class="mb-3">
            <button type="submit" class="btn btn-primary">Guardar cambios</button>
            <button type="button" class="btn btn-outline-danger" onclick="window.location.href='usuarios'">Cancelar</button>
        </div>
    </form>
</div>

<script>
    const profileImage = document.getElementById('profileImage');
    const profilePreview = document.getElementById('profilePreview');

    // Previsualización de imagen al seleccionar archivo
    profileImage.addEventListener('change', function() {
        const file = this.files[0];
        if(file) {
            const reader = new FileReader();
            reader.onload = e => profilePreview.src = e.target.result;
            reader.readAsDataURL(file);
        }
    });
</script>
</body>
</html>
