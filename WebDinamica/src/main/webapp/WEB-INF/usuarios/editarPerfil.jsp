<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="publisher.*, java.time.format.DateTimeFormatter, java.util.*" %>

<%
    DtUsuario usuario = (DtUsuario) request.getAttribute("usuarioEditar");
    if (usuario == null) {
        response.sendRedirect("usuarios");
        return;
    }

    Map<String, Set<String>> seguidoresPorUsuario = (Map<String, Set<String>>) request.getAttribute("seguidoresPorUser");
    Map<String, Set<String>> seguidosPorUsuario = (Map<String, Set<String>>) request.getAttribute("seguidosPorUser");
    String nickname = usuario.getNickname();
    Set<String> seguidores = seguidoresPorUsuario != null ? seguidoresPorUsuario.get(nickname) : new HashSet<>();
    Set<String> seguidos = seguidosPorUsuario != null ? seguidosPorUsuario.get(nickname) : new HashSet<>();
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

    <!-- Formulario de edición -->
    <form action="usuarios" method="post" enctype="multipart/form-data" id="editarPerfilForm">
        <input type="hidden" name="accion" value="modificar">

        <!-- Imagen de perfil -->
        <div class="mb-3 text-center">
            <img id="profilePreview" 
                 src="<%= usuario.getImg() != null && !usuario.getImg().isEmpty() 
                       ? request.getContextPath() + "/media/" + usuario.getImg() 
                       : request.getContextPath() + "/media/noimage.png" %>" 
                 alt="Foto de perfil" class="rounded-circle border" style="width:150px;height:150px;object-fit:cover;">
            <div class="mt-2">
                <input type="file" id="profileImage" name="img" class="form-control" accept="image/*">
            </div>
        </div>

        <!-- Nombre -->
        <div class="mb-3">
            <label for="nombre" class="form-label">Nombre</label>
            <input type="text" class="form-control" id="nombre" name="nombre" value="<%= usuario.getNombre() %>" required>
        </div>

        <% if(usuario instanceof DtAsistente) { 
            DtAsistente asistente = (DtAsistente) usuario;
        %>
            <!-- Apellido -->
            <div class="mb-3">
                <label for="apellido" class="form-label">Apellido</label>
                <input type="text" class="form-control" id="apellido" name="apellido" value="<%= asistente.getApellido() %>" required>
            </div>

            <!-- Fecha de nacimiento -->
            <div class="mb-3">
                <label for="fechaNac" class="form-label">Fecha de nacimiento</label>
                <input type="date" class="form-control" id="fechaNac" name="fechaNac" value="<%= asistente.getFechaNac() != null ? asistente.getFechaNac().toString() : "" %>" required>
            </div>
        <% } else if(usuario instanceof DtOrganizador) {
            DtOrganizador org = (DtOrganizador) usuario;
        %>
            <!-- Descripción -->
            <div class="mb-3">
                <label for="descripcion" class="form-label">Descripción</label>
                <textarea class="form-control" id="descripcion" name="descripcion" rows="3" required><%= org.getDescripcion() %></textarea>
            </div>

            <!-- Website -->
            <div class="mb-3">
                <label for="webSite" class="form-label">Website</label>
                <input type="text" class="form-control" id="webSite" name="webSite" 
                       value="<%= org.getWebSite() %>" 
                       pattern="^(https?:\/\/)?([a-zA-Z0-9\-]+\.)+[a-zA-Z]{2,}(/.*)?$"
                       title="Ingrese un sitio web válido, por ejemplo: https://www.example.com, http://example.com o www.example.com">
                <div class="form-text">Debe ingresar un sitio web válido (ej: https://www.example.com o example.com). Opcional.</div>
            </div>
        <% } %>

        <!-- Contraseña -->
        <div class="mb-3">
            <label for="password" class="form-label">Contraseña</label>
            <input type="password" class="form-control" id="password" name="password" value="<%= usuario.getPassword() %>" required>
        </div>

        <button type="submit" class="btn btn-primary">Guardar cambios</button>
        <a href="eventos" class="btn btn-secondary">Cancelar</a>
    </form>

    <!-- Listado de Seguidores y Seguidos -->
    <div class="row mt-5">
        <div class="col-md-6">
            <h4>Seguidores (<%= seguidores.size() %>)</h4>
            <% if (seguidores.isEmpty()) { %>
                <p class="text-muted">No tienes seguidores</p>
                
					   
            <% } else { %>
                <ul class="list-group">
                    <% for(String s : seguidores) { %>
                        <li class="list-group-item"><%= s %></li>
                    <% } %>
                </ul>
            <% } %>
        </div>
        <div class="col-md-6">
            <h4>Seguidos (<%= seguidos.size() %>)</h4>
            <% if (seguidos.isEmpty()) { %>
                <p class="text-muted">No sigues a nadie</p>
                		<form action="<%=request.getContextPath()%>/usuarios" method="get" class="m-0">
					            
					     <input type="hidden" name="action" value="consultaUsuarios">
					     <button type="submit" class="btn btn-primary btn-sm">ver Usuarios</button>
					    </form>
            <% } else { %>
                <ul class="list-group">
                    <% for(String s : seguidos) { %>
                        <li class="list-group-item d-flex justify-content-between align-items-center">
                    <%= s %>
                    <!-- Form para dejar de seguir -->
                    <form action="<%=request.getContextPath()%>/usuarios" method="post" class="m-0">
                        <input type="hidden" name="accion" value="dejarDeSeguirUsuarioperfil">
                        <input type="hidden" name="nicknameDejarDeSeguir" value="<%= s %>">
                        <button type="submit" class="btn btn-danger btn-sm">Dejar de seguir</button>
                    </form>
                </li>
                    <% } %>
                </ul>
            <% } %>
        </div>
    </div>

</div>

<script>
    const profileInput = document.getElementById('profileImage');
    const profilePreview = document.getElementById('profilePreview');
    const form = document.getElementById('editarPerfilForm');

    // Alerta de error reutilizable
    let errorCliente = document.createElement('div');
    errorCliente.className = 'alert alert-danger d-none';
    errorCliente.id = 'errorCliente';
    errorCliente.role = 'alert';
    form.parentNode.insertBefore(errorCliente, form);

    // Vista previa de imagen
    profileInput.addEventListener('change', function () {
        const file = this.files[0];
        if (file) {
            const reader = new FileReader();
            reader.onload = e => profilePreview.src = e.target.result;
            reader.readAsDataURL(file);
        }
    });

    // Validación de fecha
    form.addEventListener('submit', function (e) {
        const fechaNacInput = document.getElementById('fechaNac');
        if (fechaNacInput && fechaNacInput.value) {
            const fechaNac = new Date(fechaNacInput.value);
            const hoy = new Date();
            hoy.setHours(0, 0, 0, 0); // ignorar hora
            if (fechaNac > hoy) {
                e.preventDefault();
                errorCliente.textContent = "La fecha de nacimiento no puede ser posterior a la actual.";
                errorCliente.classList.remove('d-none');
                window.scrollTo({ top: 0, behavior: 'smooth' });
                return;
            }
        }
        errorCliente.classList.add('d-none');
    });
</script>

</body>
</html>