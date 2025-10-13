<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, java.time.format.DateTimeFormatter, java.math.BigDecimal" %>
<%@ page import="datatypes.*" %>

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
                DTUsuario usuarioSesion = (DTUsuario) request.getSession().getAttribute("usuarioLogueado");
                if (usuarioSesion != null) {
            %>
               
            <% } %>

            <%
                Map<String, DTUsuario> usuarios = (Map<String, DTUsuario>) request.getAttribute("usuarios");
                Map<String, List<DTRegistro>> registrosPorAsistente = (Map<String, List<DTRegistro>>) request.getAttribute("registrosPorAsistente");
                Map<String, List<DTEdicionExtendido>> edicionesPorOrganizador = (Map<String, List<DTEdicionExtendido>>) request.getAttribute("edicionesPorOrganizador");
                Map<Integer, DTTipoRegistro> tiposRegistro = (Map<Integer, DTTipoRegistro>) request.getAttribute("tiposRegistro");
                Map<String, DTEdicion> todasEdiciones = (Map<String, DTEdicion>) request.getAttribute("TodasEdiciones");
                DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
				List<DTInstitucion> instituciones = (List<DTInstitucion>)request.getAttribute("instituciones");
                if (usuarios != null && !usuarios.isEmpty()) {
                    for (DTUsuario usuario : usuarios.values()) {
                        String nickname = usuario.getNickname();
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
                        <div class="accordion-body d-flex">

                            <!-- Imagen -->
                           <div class="me-3">
    					   		<img src="./media/<%= usuario.getImg() %>"
         						alt="Usuario"
        						class="img-thumbnail"
         						style="width: 120px; height: 120px; object-fit: cover;">
						</div>
                           

                            <!-- Información -->
                            <div>
                                <p><strong>Mail:</strong> <%= usuario.getMail() %></p>

                                <% if (usuario instanceof DTAsistente) {
                                    DTAsistente asistente = (DTAsistente) usuario;
                                    List<DTRegistro> registros = registrosPorAsistente != null ? registrosPorAsistente.get(nickname) : null;
                                    Integer idInsti = asistente.getIdInstitucion();
                                    String nombreInsti;
                                    if(idInsti == -1){
                                    	nombreInsti= "El asistente no pertenece a una institución";
                                    }else{
                                    	DTInstitucion dtinsti = instituciones.stream().filter(i -> i.getId() == idInsti).findFirst().get();
                                    	nombreInsti = dtinsti.getNombre();
                                    }
                                    
                                %>
                                    <p><strong>Apellido:</strong> <%= asistente.getApellido() %></p>
                                    <p><strong>Fecha de nacimiento:</strong> <%= asistente.getFechaNac().format(formatoFecha) %></p>
                                    <p><strong>Institucion:</strong> <%=nombreInsti%></p>
                                    <h6 class="mt-3">Registros:</h6>
                                    <% if (registros != null && !registros.isEmpty()) {
                                        for (DTRegistro reg : registros) {
                                            String modalId = "modalReg" + reg.getId();
                                            DTTipoRegistro tipo = tiposRegistro != null ? tiposRegistro.get(reg.getIdTipoRegistro()) : null;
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
                                                    <p><strong>Fecha de registro:</strong> <%= reg.getFecha().format(formatoFecha) %></p>
                                                    <p><strong>Tipo de registro:</strong> <%= nombreTipo %></p>
                                                    <p><strong>Patrocinio:</strong> <%= reg.getCosto().compareTo(BigDecimal.ZERO) == 0 ? "Sí" : "No" %></p>
                                                    <p><strong>Costo:</strong> $<%= reg.getCosto() %></p>
                                                  </div>

                                                  <div class="tab-pane fade" id="edicion<%=modalId%>" role="tabpanel" aria-labelledby="edicion-tab<%=modalId%>">
                                                    <%
                                                      DTEdicion edicionCompleta = todasEdiciones != null ? todasEdiciones.get(reg.getNombreEdicion()) : null;
                                                      if (edicionCompleta != null) {
                                                    %>
                                                      <div class="row">
                                                        <div class="col-md-8">
                                                          <p><strong>Nombre:</strong> <%= edicionCompleta.getNombre() %></p>
                                                          <p><strong>Sigla:</strong> <%= edicionCompleta.getSigla() %></p>
                                                          <p><strong>Ciudad:</strong> <%= edicionCompleta.getCiudad() %></p>
                                                          <p><strong>País:</strong> <%= edicionCompleta.getPais() %></p>
                                                          <p><strong>Organizador:</strong> <%= edicionCompleta.getNombreOrganizador() %></p>
                                                          <p><strong>Inicio:</strong> <%= edicionCompleta.getInicio().format(formatoFecha) %></p>
                                                          <p><strong>Fin:</strong> <%= edicionCompleta.getFin().format(formatoFecha) %></p>
                                                          <p><strong>Estado:</strong> <%= edicionCompleta.getEstado() %></p>
                                                        </div>
                                                        <div class="col-md-4">
                                                          <img src="./media/<%= edicionCompleta.getImg() %>" alt="Edicion" class="img-fluid rounded shadow-sm">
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
                                        }
                                    } else {
                                    %>
                                        <p class="text-muted">No hay registros disponibles.</p>
                                    <%
                                    }
                                } else if (usuario instanceof DTOrganizador) {
                                    DTOrganizador org = (DTOrganizador) usuario;
                                    List<DTEdicionExtendido> edicionesOrg = edicionesPorOrganizador != null ? edicionesPorOrganizador.get(nickname) : null;
                                %>
                                    <p><strong>Descripción:</strong> <%= org.getDescripcion() %></p>
                                    <p><strong>Website:</strong> <a href="<%= org.getWebSite() %>" target="_blank"><%= org.getWebSite() %></a></p>
                                    <h6 class="mt-3">Ediciones:</h6>
                                    <% if (edicionesOrg != null && !edicionesOrg.isEmpty()) {
                                        for (DTEdicionExtendido ed : edicionesOrg) {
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
                                                    <p><strong>Organizador:</strong> <%= ed.getOrganizador() != null ? ed.getOrganizador() : "—" %></p>
                                                    <p><strong>Inicio:</strong> <%= ed.getInicio() != null ? ed.getInicio().format(formatoFecha) : "—" %></p>
                                                    <p><strong>Fin:</strong> <%= ed.getFin() != null ? ed.getFin().format(formatoFecha) : "—" %></p>
                                                    <p><strong>Estado:</strong> <%= ed.getEstado() != null ? ed.getEstado() : "—" %></p>
                                                  </div>
                                                  <div class="col-md-4">
                                                   
                                                   <img src="./media/<%= ed.getImg() %>" alt="Edicion" class="img-fluid rounded shadow-sm">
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
                                        }
                                    } else {
                                    %>
                                        <p class="text-muted">No hay ediciones registradas.</p>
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

</body>
</html>
