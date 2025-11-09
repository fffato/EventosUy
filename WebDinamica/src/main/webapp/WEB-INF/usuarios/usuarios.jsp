<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, java.time.format.DateTimeFormatter, java.math.BigDecimal" %>
<%@ page import="java.time.LocalDateTime" %>
<%@ page import="java.time.LocalDate" %>
<%@ page import="publisher.*" %>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
<title>Eventos UY - Usuarios</title>
</head>
<body>

<jsp:include page="/WEB-INF/templates/nav.jsp" />

<div class="container mt-4">
    <div class="row">
        <div class="col-3 gy-3">
            <jsp:include page="/WEB-INF/templates/SelectorCategoria.jsp" />
        </div>

        <div class="col-6 p-2">
            <h1 class="fs-2 fw-bold mb-4">Listado de Usuarios</h1>

            <%
                DtUsuario usuarioSesion = (DtUsuario) request.getSession().getAttribute("usuarioLogueado");
           		
                if (usuarioSesion != null) {
                	
            %>
               
            <% } %>

            <%
                Map<String, DtUsuario> usuarios = (Map<String, DtUsuario>) request.getAttribute("usuarios");
                Map<String, List<DtRegistro>> registrosPorAsistente = (Map<String, List<DtRegistro>>) request.getAttribute("registrosPorAsistente");
                Map<String, List<DtEdicionExtendido>> edicionesPorOrganizador = (Map<String, List<DtEdicionExtendido>>) request.getAttribute("edicionesPorOrganizador");
                Map<Integer, DtTipoRegistro> tiposRegistro = (Map<Integer, DtTipoRegistro>) request.getAttribute("tiposRegistro");
                Map<String, DtEdicion> todasEdiciones = (Map<String, DtEdicion>) request.getAttribute("TodasEdiciones");
                DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
				List<DtInstitucion> instituciones = (List<DtInstitucion>)request.getAttribute("instituciones");
				Map<String,Set<String>> seguidoresPorUsuario = (Map<String,Set<String>>)request.getAttribute("seguidoresPorUser");
				Map<String,Set<String>> seguidosPorUsuario = (Map<String,Set<String>>)request.getAttribute("seguidosPorUser");
				String nicknameLogueado = (String) request.getSession(false).getAttribute("nickname");
				Set<String>seguidosLogueado = seguidosPorUsuario.get(nicknameLogueado);
				String rol = (String)request.getSession(false).getAttribute("rol");
				boolean esVisitante = "visitante".equals(rol);
				
                if (usuarios != null && !usuarios.isEmpty()) {
                    for (DtUsuario usuario : usuarios.values()) {
                        String nickname = usuario.getNickname();
                        Set<String> seguidoresNickname = seguidoresPorUsuario.get(nickname);
                        boolean esMismoUsuario = nickname.equals(nicknameLogueado);
                        boolean loSigo = seguidosLogueado != null && seguidosLogueado.contains(nickname);

                        boolean mostrarBotonSeguir = !esVisitante && !esMismoUsuario && !loSigo;
                        boolean mostrarBotonDejarSeguir = !esVisitante && !esMismoUsuario && loSigo;
            %>

            <div class="accordion mb-3" id="accordion<%=nickname%>">
                <div class="accordion-item shadow-sm">
                    <h2 class="accordion-header" id="heading<%=nickname%>">
                        <button class="accordion-button collapsed" type="button"
                            data-bs-toggle="collapse" data-bs-target="#collapse<%=nickname%>"
                            aria-expanded="false" aria-controls="collapse<%=nickname%>">
                            <%= usuario.getNombre() %> (<%= usuario.getNickname() %>)
                        </button>
                        
                    </h2>

                    <div id="collapse<%=nickname%>" class="accordion-collapse collapse"
                        aria-labelledby="heading<%=nickname%>" data-bs-parent="#accordion<%=nickname%>">
                        <div class="accordion-body d-flex flex-column position-relative">
                        <% if (mostrarBotonSeguir){ %>
                        <div class="position-absolute top-0 end-0 p-2">
					        <form action="<%=request.getContextPath()%>/usuarios" method="post" class="m-0">
					            
					            <input type="hidden" name="accion" value="seguirUsuario">
					            <input type="hidden" name="nicknameSeguir" value="<%= nickname %>">
					            <button type="submit" class="btn btn-primary btn-sm">Seguir</button>
					        </form>
					    </div>
					    <%}else{
					    	if (mostrarBotonDejarSeguir){%> 
					    	<div class="position-absolute top-0 end-0 p-2">
						        <form action="<%=request.getContextPath()%>/usuarios" method="post" class="m-0">
						            
						            <input type="hidden" name="accion" value="dejarDeSeguirUsuario">
						            <input type="hidden" name="nicknameDejarDeSeguir" value="<%= nickname %>">
						            <button type="submit" class="btn btn-primary btn-sm">Dejar de Seguir</button>
						        </form>
					   		 </div>
					   <%}
					    }%>

                            <!-- Imagen -->
                           <div class="me-3">
    					   		<%
								String uimg = usuario.getImg();
								String userImgSrc = (uimg != null && !uimg.isEmpty())
								                  ? (uimg.startsWith("data:image") ? uimg : "data:image/jpeg;base64," + uimg)
								                  : (request.getContextPath() + "/media/noimage.png");
								%>
								<img src="<%= userImgSrc %>" alt="Usuario" class="img-thumbnail"
								     style="width:120px;height:120px;object-fit:cover;" loading="lazy">
						</div>
						
						
						
                           

                            <!-- Información -->
                            <div>
                                <p><strong>Mail:</strong> <%= usuario.getMail() %></p>

                                <% if (usuario instanceof DtAsistente) {
                                    DtAsistente asistente = (DtAsistente) usuario;
                                    List<DtRegistro> registros = registrosPorAsistente != null ? registrosPorAsistente.get(nickname) : null;
                                    Integer idInsti = asistente.getIdInstitucion();
                                    String nombreInsti;
                                    if(idInsti == -1){
                                    	nombreInsti= "El asistente no pertenece a una institución";
                                    }else{
                                    	DtInstitucion dtinsti = instituciones.stream().filter(i -> i.getId() == idInsti).findFirst().get();
                                    	nombreInsti = dtinsti.getNombre();
                                    }
                                    
                                %>
                                    <p><strong>Apellido:</strong> <%= asistente.getApellido() %></p>
                                    <p><strong>Fecha de nacimiento:</strong> <%= LocalDate.parse(asistente.getFechaNac()).format(formatoFecha) %></p>
                                    <p><strong>Institucion:</strong> <%=nombreInsti%></p>
                                    <h6 class="mt-3">Registros:</h6>
                                    <% if (registros != null && !registros.isEmpty()) {
                                        for (DtRegistro reg : registros) {
                                            String modalId = "modalReg" + reg.getId();
                                            DtTipoRegistro tipo = tiposRegistro != null ? tiposRegistro.get(reg.getIdTipoRegistro()) : null;
                                            String nombreTipo = (tipo != null) ? tipo.getNombre() : "Tipo desconocido";
                                    %>
                                        <div class="d-flex align-items-center justify-content-between mb-2">
                                            <span class="text-truncate" style="max-width: 100%;"><%= reg.getNombreEdicion() %></span>
                                            <% 
                                            String nicknameSesion = (String) request.getSession().getAttribute("nickname");
                                            if (nicknameSesion != null && nicknameSesion.equals(asistente.getNickname())) {
                                            %>
                                            <button class="btn btn-outline-primary btn-sm"
                                                    data-bs-toggle="modal"
                                                    data-bs-target="#<%=modalId%>">
                                                Ver información
                                            </button>
                                              <%
        									  }
    										  %>
    										  
                                        </div>
                                       

                                        <!-- Modal Registro -->
                                        <div class="modal fade" id="<%=modalId%>" tabindex="-1" aria-labelledby="<%=modalId%>Label" aria-hidden="true">
                                          <div class="modal-dialog modal-dialog-centered modal-lg">
                                            <div class="modal-content">
                                              <div class="modal-header">
                                                <h5 class="modal-title" id="<%=modalId%>Label">Detalle de Registro / Edición</h5>
                                                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
                                              </div>
                                              <div class="modal-body">
                                                <ul class="nav nav-tabs" id="tab<%=modalId%>" role="tablist">
                                                  <li class="nav-item" role="presentation">
                                                    <button class="nav-link active" id="registro-tab<%=modalId%>" data-bs-toggle="tab" data-bs-target="#registro<%=modalId%>" type="button" role="tab" aria-controls="registro<%=modalId%>" aria-selected="true">Registro</button>
                                                  </li>
                                                  <li class="nav-item" role="presentation">
                                                    <button class="nav-link" id="edicion-tab<%=modalId%>" data-bs-toggle="tab" data-bs-target="#edicion<%=modalId%>" type="button" role="tab" aria-controls="edicion<%=modalId%>" aria-selected="false">Edición</button>
                                                  </li>
                                                </ul>

                                                <div class="tab-content mt-3" id="tabContent<%=modalId%>">
                                                  <div class="tab-pane fade show active" id="registro<%=modalId%>" role="tabpanel" aria-labelledby="registro-tab<%=modalId%>">
                                                    <p><strong>Usuario:</strong> <%= reg.getNicknameAsistente() %></p>
                                                    <p><strong>Edición:</strong> <%= reg.getNombreEdicion() %></p>
                                                    <p><strong>Fecha de registro:</strong> <%= LocalDateTime.parse(reg.getFecha()).format(formatoFecha)%></p>
                                                    <p><strong>Tipo de registro:</strong> <%= nombreTipo %></p>
                                                    <p><strong>Patrocinio:</strong> <%= reg.getCosto().compareTo(BigDecimal.ZERO) == 0 ? "Sí" : "No" %></p>
                                                    <p><strong>Costo:</strong> $<%= reg.getCosto() %></p>
                                                  </div>

                                                  <div class="tab-pane fade" id="edicion<%=modalId%>" role="tabpanel" aria-labelledby="edicion-tab<%=modalId%>">
                                                    <%
                                                      DtEdicion edicionCompleta = todasEdiciones != null ? todasEdiciones.get(reg.getNombreEdicion()) : null;
                                                      if (edicionCompleta != null) {
                                                    %>
                                                      <div class="row">
                                                        <div class="col-md-8">
                                                          <p><strong>Nombre:</strong> <%= edicionCompleta.getNombre() %></p>
                                                          <p><strong>Sigla:</strong> <%= edicionCompleta.getSigla() %></p>
                                                          <p><strong>Ciudad:</strong> <%= edicionCompleta.getCiudad() %></p>
                                                          <p><strong>País:</strong> <%= edicionCompleta.getPais() %></p>
                                                          <p><strong>Organizador:</strong> <%= edicionCompleta.getNombreOrganizador() %></p>
                                                          <p><strong>Inicio:</strong> <%= LocalDateTime.parse(edicionCompleta.getInicio()).format(formatoFecha)%></p>
                                                          <p><strong>Fin:</strong> <%= LocalDateTime.parse(edicionCompleta.getFin()).format(formatoFecha)%></p>
                                                          <p><strong>Estado:</strong> <%= edicionCompleta.getEstado() %></p>
                                                        </div>
                                                        <div class="col-md-4">
                                                          <%
														String eci = edicionCompleta.getImg();
														String eciSrc = (eci != null && !eci.isEmpty())
														              ? (eci.startsWith("data:image") ? eci : "data:image/jpeg;base64," + eci)
														              : (request.getContextPath() + "/media/noimage.png");
														%>
														<img src="<%= eciSrc %>" alt="Edición" class="img-fluid rounded shadow-sm" loading="lazy">
                                                        </div>
                                                      </div>
                                                    <%
                                                      } else {
                                                    %>
                                                      <p class="text-muted">No se encontró información de la edición.</p>
                                                    <%
                                                      }
                                                    %>
                                                  </div>
                                                </div>
                                              </div>
                                              <div class="modal-footer">
                                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
                                              </div>
                                            </div>
                                          </div>
                                        </div>
                                    <%
                                        }%>
								        <button class="btn btn-primary btn-sm"
										        data-bs-toggle="modal"
										        data-bs-target="#modalSeguidores"
										        data-usuario="<%= nickname %>">
										    Seguidores
										</button>
                                    <%} else {
                                    %>
                                        <p class="text-muted">No hay registros disponibles.</p>
                                        <button class="btn btn-primary btn-sm"
										        data-bs-toggle="modal"
										        data-bs-target="#modalSeguidores"
										        data-usuario="<%= nickname %>">
										    Seguidores
										</button>
                                    <%
                                    }
                                } else if (usuario instanceof DtOrganizador) {
                                    DtOrganizador org = (DtOrganizador) usuario;
                                    List<DtEdicionExtendido> edicionesOrg = edicionesPorOrganizador != null ? edicionesPorOrganizador.get(nickname) : null;
                                %>
                                    <p><strong>Descripción:</strong> <%= org.getDescripcion() %></p>
                                    <p><strong>Website:</strong> <a href="<%= org.getWebSite() %>" target="_blank"><%= org.getWebSite() %></a></p>
                                    <h6 class="mt-3">Ediciones:</h6>
                                    
                                   <% 
									if (edicionesOrg != null && !edicionesOrg.isEmpty()) {
									    for (DtEdicionExtendido ed : edicionesOrg) {
									        String modalId = "modalEd" + ed.getNombre().replaceAll("[^a-zA-Z0-9]", "");
									%>
                                   
                                        <div class="d-flex align-items-center justify-content-between mb-2">
                                            <span><%= ed.getNombre() %></span>
                                            <button class="btn btn-outline-success btn-sm" data-bs-toggle="modal" data-bs-target="#<%=modalId%>">Ver información</button>
                                        </div>
                                        

                                        <!-- Modal Edición -->
                                        <div class="modal fade" id="<%=modalId%>" tabindex="-1" aria-labelledby="<%=modalId%>Label" aria-hidden="true">
                                          <div class="modal-dialog modal-dialog-centered modal-lg">
                                            <div class="modal-content">
                                              <div class="modal-header">
                                                <h5 class="modal-title" id="<%=modalId%>Label">Detalle de Edición</h5>
                                                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
                                              </div>
                                              <div class="modal-body">
                                                <div class="row">
                                                  <div class="col-md-8">
                                                    <p><strong>Nombre:</strong> <%= ed.getNombre() %></p>
                                                    <p><strong>Sigla:</strong> <%= ed.getSigla() != null ? ed.getSigla() : "—" %></p>
                                                    <p><strong>Ciudad:</strong> <%= ed.getCiudad() != null ? ed.getCiudad() : "—" %></p>
                                                    <p><strong>País:</strong> <%= ed.getPais() != null ? ed.getPais() : "—" %></p>
                                                    <p><strong>Organizador:</strong> <%= ed.getNomorganizador() != null ? ed.getNomorganizador() : "—" %></p>
                                                    <p><strong>Inicio:</strong> <%= ed.getInicio() != null ? LocalDateTime.parse(ed.getInicio()).format(formatoFecha) : "—" %></p>
                                                    <p><strong>Fin:</strong> <%= ed.getFin() != null ? LocalDateTime.parse(ed.getFin()).format(formatoFecha) : "—" %></p>
                                                    <p><strong>Estado:</strong> <%= ed.getEstado() != null ? ed.getEstado() : "—" %></p>
                                                  </div>
                                                  <div class="col-md-4">
                                                  
                                                   <img src="<%= (ed.getImg()!=null && !ed.getImg().isEmpty())
												            ? ("data:image/jpeg;base64," + ed.getImg())
												            : (request.getContextPath() + "/media/noimage.png") %>"
												     alt="Edición"
												     class="img-fluid rounded shadow-sm">
                                                   
                                                  </div>
                                                </div>
                                              </div>
                                              <div class="modal-footer">
                                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
                                              </div>
                                            </div>
                                          </div>
                                        </div>
                                        
                                        
                                    <%
                                        }%>
                                        <button class="btn btn-primary btn-sm"
										        data-bs-toggle="modal"
										        data-bs-target="#modalSeguidores"
										        data-usuario="<%= nickname %>">
										    Seguidores
										</button>
                                    <% } else {
                                    %>
                                        <p class="text-muted">No hay ediciones registradas.</p>
                                        <button class="btn btn-primary btn-sm"
										        data-bs-toggle="modal"
										        data-bs-target="#modalSeguidores"
										        data-usuario="<%= nickname %>">
										    Seguidores
										</button>
                                    <%
                                    }
                                    
                                }
                                %>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <%
                    }
                    
       
               } else {
            %>
            <div class="alert alert-secondary">No hay usuarios registrados.</div>
            <%
                }
            %>
        </div>

        <div class="col-3">
            <!-- Columna derecha -->
        </div>
    </div>
</div>
   <div class="modal fade" id="modalSeguidores" tabindex="-1" aria-labelledby="modalSeguidoresLabel" aria-hidden="true">
  <div class="modal-dialog modal-dialog-centered">
    <div class="modal-content">
      <div class="modal-header">
        <h5 class="modal-title" id="modalSeguidoresLabel">Seguidores</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
      </div>
      <div class="modal-body">
        <!-- Lista de seguidores se rellena dinámicamente -->
      </div>
      <div class="modal-footer">
        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
      </div>
    </div>
  </div>
</div>                       
<script>
// Obtenemos el modal
var modal = document.getElementById('modalSeguidores');

modal.addEventListener('show.bs.modal', function (event) {
    var button = event.relatedTarget; // Botón que disparó el modal
    var nickname = button.getAttribute('data-usuario'); // Obtenemos el usuario

    var modalBody = modal.querySelector('.modal-body');

    // Map de seguidores desde JSP a JS
    var seguidoresMap = {
        <% for (Map.Entry<String, Set<String>> entry : seguidoresPorUsuario.entrySet()) {
            String nick = entry.getKey();
            Set<String> segs = entry.getValue();
        %>
        "<%= nick %>": [
            <% for (String s : segs) { %>
                "<%= s %>",
            <% } %>
        ],
        <% } %>
    };

    var seguidores = seguidoresMap[nickname] || [];

    if (seguidores.length === 0) {
        modalBody.innerHTML = '<p class="text-muted">No tiene seguidores</p>';
    } else {
        var html = '<ul class="list-group">';
        seguidores.forEach(function(seg) {
            html += '<li class="list-group-item">' + seg + '</li>';
        });
        html += '</ul>';
        modalBody.innerHTML = html;
    }

    // Cambiamos el título del modal
    modal.querySelector('.modal-title').textContent = 'Seguidores de ' + nickname;
});
</script>
</body>
</html>
