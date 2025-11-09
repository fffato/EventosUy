<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.Map, java.util.List, java.time.format.DateTimeFormatter, java.math.BigDecimal, java.util.Set, java.util.HashSet" %>
<%@ page import="java.time.LocalDateTime" %>
<%@ page import="publisher.*" %>
<%@ page import="java.util.stream.Collectors" %>


<!DOCTYPE html>
<html lang="en">
	<head>

		<meta charset="UTF-8">
		<meta name="viewport" content="width=device-width, initial-scale=1.0">
		<link
			href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
			rel="stylesheet"
			integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
			crossorigin="anonymous">
		<script
			src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
			integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
			crossorigin="anonymous">
		</script>
		<link rel="stylesheet"
			href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
		
		<title>Consulta de registros</title>
	</head>
	<body>
		<jsp:include page="/WEB-INF/templates/nav.jsp" />
		<div class="container">
			<div class="row">
				<div class=" gy-3 col-3">
					 <jsp:include page="/WEB-INF/templates/SelectorCategoria.jsp" /> 
				</div>
	
				<div class="col-6 p-2">
				
					<div class="container">
	                    <div class="row">
	                        <div class="col">
	                    		<%if("asistente".equals(request.getSession(false).getAttribute("rol"))) {%>
	                           		 <h2 class="fs-1 fw-bold">Registros</h2>
	                           	<%} else{ %>
	                            	<h2 class="fs-1 fw-bold">Mis Ediciones</h2>
	                            	<%} %>
	                        </div>
	                        
	                    </div>
	                </div>
					
					<%
						
						String rol = (String)request.getSession(false).getAttribute("rol");
						Map<String,DtEdicion>	TodasEdiciones = (Map<String,DtEdicion>) request.getAttribute("TodasEdiciones");
						Map<Integer,DtTipoRegistro> tiposRegistro = (Map<Integer,DtTipoRegistro>) request.getAttribute("tiposRegistro");
						if(rol.equals("asistente")) {
					  		Map<String, List<DtRegistro>> regsporasistente = (Map<String,List<DtRegistro>>)request.getAttribute("registrosPorAsistente");
							List<DtRegistro> registrosAsistente = regsporasistente.get(request.getSession(false).getAttribute("nickname"));
				
							if(registrosAsistente != null && !registrosAsistente.isEmpty()) {
								for(DtRegistro registro:registrosAsistente){
									String nombreed = registro.getNombreEdicion();
									DtEdicion dted = TodasEdiciones.get(nombreed);
									DtTipoRegistro tiporeg = tiposRegistro.get(registro.getIdTipoRegistro());
	                        		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	                        								
					%>
					
					
					<!--  SI EL USUARIO ES ASISTENTE -->
						<!-- POR CADA REGISTRO DEL ASISTENTE -->
						<div class="card mb-3" style="min-height: 150px;">
		                    <div class="row g-0">
		                        <div class="col-md-4">
			                         <div class="d-flex -h-100 justify-content-center align-items-center" ">
						               <%
										String edImg = dted.getImg();
										String edSrc = (edImg != null && !edImg.isEmpty())
										             ? (edImg.startsWith("data:image") ? edImg : "data:image/jpeg;base64," + edImg)
										             : (request.getContextPath() + "/media/noimage.png");
										%>
										<img src="<%= edSrc %>" class="img-fluid img-thumbnail" loading="lazy" alt="Imagen de edición">
			                         </div>
		                        </div>
		                        <div class="col-md-8">
		                            <div class="card-body ">
		                                
		                                    <h6 class="card-title"> <%=nombreed%></h6>
		                                
		                                
		                                <p class="card-text">
		                                   
		                                    <small class="text-body-secondary">País: <%= dted.getPais()%> </small><br>
		                                    <small class="text-body-secondary">Ciudad: <%=dted.getCiudad() %></small>
		                                </p>
		                                <p class="card-text"></p>
		                                <p class="d-inline-flex gap-1">
		                                	<%
   												String collapseId = "detallesDeRegistro_" + registro.getId();
											%>
		                                    <a class="btn btn-secondary btn-sm" data-bs-toggle="collapse" href="#<%= collapseId %>" role="button" aria-expanded="false" aria-controls="<%= collapseId %>">
		                                        Ver detalles del registro
		                                    </a>
		                                </p>
		                            </div>
		                        </div>
		                        <!-- PARA EL DATATYPE DEL REGISTRO -->
		                        <div class="collapse" id="<%= collapseId %>">
		                            <div class="container mb-3">
		                                <div class="row g-2">
		                                
		                                    <div class="row row-cols-3">
		                                        <div class="col"><p><strong>Tipo de registro:</strong> <%= tiporeg.getNombre() %></p></div>
		                                        <div class="col"><p><strong>Cupos: </strong> <%= tiporeg.getCupo() %></p></div>
		                                        <div class="col"><p><strong>Fecha de registro:</strong> <%= LocalDateTime.parse(registro.getFecha()).format(formatter) %></p></div>
		                                        <div class="col"><p><strong>Costo del registro:</strong><%= registro.getCosto() %></p></div>
		                                        <div class="col"><p><strong>Patrocinio:</strong> <%= (registro.getIdPatrocinio() == -1 ? "NO" : "SI") %></p></div>
		                                        <div class="col"><p><strong>Asistencia:</strong> <%= (registro.isAsistencia()  ? "SI" : "NO") %></p></div>
		                             
												<% if (registro.isAsistencia()) { %> 
												  <div class="col-12 mt-2">
												    <a class="btn btn-primary btn-sm"
												       href="<%= request.getContextPath() %>/usuarios?action=certificado&idRegistro=<%= registro.getId() %>">
												      Descargar certificado (PDF)
												    </a>
												  </div>
												<% } %>
		                                        
		                                    </div>
		                                    
		                                </div>
		                            </div>
		                        </div>
		                        <!-- FIN DE COLLAPSE REGISTRO -->
		                    </div>
               		 	</div>
						<!-- FIN -->
						
						<%   }
							}else {
								%>
							    <div class="card mb-3 text-center border-secondary">
							        <div class="card-body">
							            <h5 class="card-title text-muted">No hay registros para mostrar</h5>
							            <p> Registrate en una edición!</p>
							            <a href="<%= request.getContextPath() %>/home" class="btn btn-primary btn-sm">Página Principal</a>
							        </div>
							    </div>
							<%
							}
							
							}else{ 
								Map<String,List<DtEdicionExtendido>> edicionesPorOrganizador = (Map<String,List<DtEdicionExtendido>>) request.getAttribute("edicionesPorOrganizador");
								List<DtEdicionExtendido> ediciones = edicionesPorOrganizador.get(request.getSession(false).getAttribute("nickname"));
								if(ediciones != null && !ediciones.isEmpty()) {
									for(DtEdicionExtendido edicion : ediciones) {
										List<DtRegistro> registrosDeLaEdicion = (List<DtRegistro>) edicion.getRegistros();
										
						%>
				
					
					<!-- PARA CADA EDICION QUE ORGANICE EL USUARIO -->
					
					<div class="card mb-3 " >
	                    <div class="row g-0 align-items-center">
	                         <div class="d-flex justify-content-center align-items-center h-100 col-md-4">
	                            <%
								String edx = edicion.getImg();
								String edxSrc = (edx != null && !edx.isEmpty())
								              ? (edx.startsWith("data:image") ? edx : "data:image/jpeg;base64," + edx)
								              : (request.getContextPath() + "/media/noimage.png");
								%>
								<img src="<%= edxSrc %>" class="img-fluid img-thumbnail" loading="lazy" alt="Imagen de edición">
	                        </div>
	                        
	                        <div class="col-md-8">
	                            <div class="card-body ">
	                                
	                                    <h6 class="card-title "><%= edicion.getNombre() %> <small class="text-success"> <%= edicion.getEstado() %></small></h6>
	                                
	                                
	                                <p class="card-text">
	                                   
	                                    <small class="text-body-secondary">País: <%= edicion.getPais() %></small><br>
	                                    <small class="text-body-secondary">Ciudad: <%= edicion.getCiudad() %> </small>
	                                </p>
	                                <p class="card-text"></p>
	                                <p class="d-inline-flex gap-1">
	                                	<%
	                                		String collapseIdE = "registros_" + edicion.getNombre().replaceAll("[^a-zA-Z0-9_-]", "_");
										%>
	                                    <a class="btn btn-secondary btn-sm" data-bs-toggle="collapse" href="#<%= collapseIdE %>" role="button" aria-expanded="false" aria-controls="<%= collapseIdE %>">
	                                        Ver registros
	                                    </a>
	                                    
	                                    <%
										    String collapseIdA = "asistencias_" + edicion.getNombre().replaceAll("[^a-zA-Z0-9_-]", "_");
										%>
										<a class="btn btn-secondary btn-sm" data-bs-toggle="collapse" href="#<%= collapseIdA %>" role="button" aria-expanded="false" aria-controls="<%= collapseIdA %>">
										    Ver asistencias
										</a>                        
	                                </p>
	                            </div>
	                        </div>
	                        <div class="collapse" id="<%= collapseIdE %>">
	                            <div class="container mb-3">
	                                <div class="row g-2">
	                                    <div class="col">
	                                        <%
	                                        	if(registrosDeLaEdicion != null && !registrosDeLaEdicion.isEmpty()) {
		                                        	Map<String,DtUsuario> users = (Map<String,DtUsuario>)request.getAttribute("usuarios");
		                                        	for(DtRegistro reg: registrosDeLaEdicion) {
		                                        		String nameedicion = edicion.getNombre().replaceAll("[^a-zA-Z0-9_-]", "_");
		                                        		String accordionId = "accordionUsuarios_" + nameedicion + "_" + reg.getId();
		                                        		String headingId   = "heading_" + nameedicion + "_" + reg.getId();
		                                        		String collapseId  = "user_" + nameedicion + "_" + reg.getId();;
		                                        		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		                                        		DtUsuario asis = users.get(reg.getNicknameAsistente());
		                                        		tiposRegistro = (Map<Integer, DtTipoRegistro>) request.getAttribute("tiposRegistro");
	                                        %>
	                                        <div class="accordion accordion-flush" id="<%= accordionId %>">
		                                        <div class="accordion-item">
		                                            <h2 class="accordion-header" id="<%= headingId %>">
			                                            <button class="accordion-button collapsed" type="button"
			                                                    data-bs-toggle="collapse" data-bs-target="#<%= collapseId %>"
			                                                    aria-expanded="false" aria-controls="<%= collapseId %>">
			                                                <%= reg.getNicknameAsistente() %>
			                                            </button>
		                                            </h2>
		                                            <div id="<%= collapseId %>" class="accordion-collapse collapse"
		                                                aria-labelledby="<%= headingId %>" data-bs-parent="#<%= accordionId %>">
			                                            <div class="accordion-body">
															<!-- PARA EL DATATYPE DE REGISTRO DE ESE USUARIO -->
			                                                <div class="row row-cols-3">
			                                                    <div class="col"><p><strong>Nombre:</strong><%= asis.getNombre() %></p></div>
			                                                    <div class="col"><p><strong>Tipo de registro:</strong> <%= tiposRegistro.get(reg.getIdTipoRegistro()).getNombre() %></p></div>
			                                                    <div class="col"><p><strong>Fecha de registro:</strong> <%= LocalDateTime.parse(reg.getFecha()).format(formatter) %></p></div>
			                                                    <div class="col"><p><strong>Costo del registro:</strong> <%= reg.getCosto() %></p></div>
																<div class="col"><p><strong>Patrocinio:</strong> <%= (reg.getIdPatrocinio() == -1 ? "NO" : "SI") %></p></div>
			                                                </div>
			                                            </div>
		                                            </div>
		                                        </div>
	                                         </div>
	                                         <%
	                                        	}
	                                        	}else {
	    											%>
	    											<!-- Mensaje cuando no hay patrocinios -->
	    											<div class="accordion-item">
	    												<h2 class="accordion-header">
	    													<button class="accordion-button text-secondary bg-light"
	    														type="button" disabled>
	    														<i class="bi bi-emoji-frown me-2"></i> Esta edición
	    														aún no tiene registrados.
	    													</button>
	    												</h2>
	    											</div>
	    											<%
	                                        	}
	                                         %>
	
	                                    </div>
	                                </div>
	                            </div>
	                        </div>
	  
	                        <%
							    // solo registros con asistencia en SI
							    List<DtRegistro> asistidos = (registrosDeLaEdicion == null)
							        ? java.util.Collections.emptyList()
							        : registrosDeLaEdicion.stream()
							            .filter(DtRegistro::isAsistencia)
							            .collect(Collectors.toList());
							%>
							
							<div class="collapse" id="<%= collapseIdA %>">
							    <div class="container mb-3">
							        <div class="row g-2">
							            <div class="col">
							                <%
							                    if (asistidos != null && !asistidos.isEmpty()) {
							                        Map<String,DtUsuario> users = (Map<String,DtUsuario>)request.getAttribute("usuarios");
							                        Map<Integer,DtTipoRegistro> tiposRegistroA = (Map<Integer, DtTipoRegistro>) request.getAttribute("tiposRegistro");
							                        for (DtRegistro reg : asistidos) {
							                            String nameedicionA = edicion.getNombre().replaceAll("[^a-zA-Z0-9_-]", "_");
							                            String accordionIdA = "accordionAsist_" + nameedicionA + "_" + reg.getId();
							                            String headingIdA   = "headingAsist_" + nameedicionA + "_" + reg.getId();
							                            String collapseUserA= "userAsist_"  + nameedicionA + "_" + reg.getId();
							                            DateTimeFormatter formatterA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
							                            DtUsuario asis = users.get(reg.getNicknameAsistente());
							                %>
							                <div class="accordion accordion-flush" id="<%= accordionIdA %>">
							                    <div class="accordion-item">
							                        <h2 class="accordion-header" id="<%= headingIdA %>">
							                            <button class="accordion-button collapsed" type="button"
							                                    data-bs-toggle="collapse" data-bs-target="#<%= collapseUserA %>"
							                                    aria-expanded="false" aria-controls="<%= collapseUserA %>">
							                                <%= reg.getNicknameAsistente() %>
							                            </button>
							                        </h2>
							                        <div id="<%= collapseUserA %>" class="accordion-collapse collapse"
							                             aria-labelledby="<%= headingIdA %>" data-bs-parent="#<%= accordionIdA %>">
							                            <div class="accordion-body">
							                                <div class="row row-cols-3">
							                                    <div class="col"><p><strong>Nombre:</strong> <%= asis.getNombre() %></p></div>
							                                    <div class="col"><p><strong>Tipo de registro:</strong> <%= tiposRegistroA.get(reg.getIdTipoRegistro()).getNombre() %></p></div>
							                                    <div class="col"><p><strong>Fecha de registro:</strong> <%= LocalDateTime.parse(reg.getFecha()).format(formatterA) %></p></div>
							                                    <div class="col"><p><strong>Costo del registro:</strong> <%= reg.getCosto() %></p></div>
							                                    <div class="col"><p><strong>Patrocinio:</strong> <%= (reg.getIdPatrocinio() == -1 ? "NO" : "SI") %></p></div>
							                                    <div class="col"><p><strong>Asistencia:</strong> SI</p></div>
							                                </div>
							                            </div>
							                        </div>
							                    </div>
							                </div>
							                <%
							                        }
							                    } else {
							                %>
							                <!-- Mensaje cuando no hay asistencias -->
							                <div class="accordion-item">
							                    <h2 class="accordion-header">
							                        <button class="accordion-button text-secondary bg-light" type="button" disabled>
							                            <i class="bi bi-emoji-frown me-2"></i> Esta edición aún no tiene asistencias registradas.
							                        </button>
							                    </h2>
							                </div>
							                <%
							                    }
							                %>
							            </div>
							        </div>
							    </div>
							</div>		                        
	                    </div>
                	</div>
                	<!-- FIN DEL PARA TODA EDICION -->
					
					
					
					<!-- FIN DE USUARIO ORGANIZADOR -->
					<%      }
						  } else {
								%>
							    <div class="card mb-3 text-center border-secondary">
							        <div class="card-body">
							            <h5 class="card-title text-muted">No hay ediciones para mostrar</h5>
							            <p>Organizá una edición ahora!</p>
							            <a href="<%= request.getContextPath() %>/home" class="btn btn-primary btn-sm">Página Principal</a>
							        </div>
							    </div>
							<%
							}
							   
						}
					%>
					
				</div>
	
				<div class="col-3">
				<!--CONTENIDO DE LA COLUMNA DERECHA VA ACÁ-->
				</div>
			</div>
		</div>
		<!-- contenido de los modals aca -->
	</body>
</html>
    