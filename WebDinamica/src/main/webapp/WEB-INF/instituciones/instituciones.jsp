<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ page import="logica.ControladorPatrocinioInstitucion" %>>
<%@ page import="logica.Factory" %>>


<t:WrapperLayout>
  <jsp:attribute name="centerColumn">
    <div class="container">
      <div class="row">
        <div class="col">
          <h1 class="fs-1 fw-bold">Instituciones</h1>
        </div>
        <div class="col d-flex justify-content-end align-self-center">
          <button type="button" class="btn btn-outline-secondary fw-semibold" data-bs-toggle="modal" data-bs-target="#modalAltaInstitucion">
            + Institución
          </button>
        </div>
      </div>

      <c:forEach var="institucion" items="${instituciones}">
       	<div class="card mb-3">
        	<div class="row g-0 align-items-center">
                     <%--   <div class="d-flex justify-content-center align-items-center h-100 col-md-4">
                            <img src="./img/noimage.png" class="img-thumbnail w-25">
                        </div> --%>
                        
                        <div class="col-md-8">
                            <div class="card-body">
                                <a href="">
                                    <h5 class="card-title">${institucion.nombre}</h5>
                                </a>
                                <p class="card-text">${institucion.descripcion}</p>
                                <p class="card-text">
                                    <small class="text-body-secondary">Sitio: <a href="">${ institucion.website}</a></small><br>
                                   
                                </p>
                                <p class="card-text"></p>
                                <p class="d-inline-flex gap-1">
                                    <a class="btn btn-primary" data-bs-toggle="collapse" href="#patrociniosInstitucion" role="button" aria-expanded="false" aria-controls="collapseExample">
                                        Ver Patrocinios
                                    </a>
                                   
                                </p>
                            </div>
                        </div>
                        <div class="collapse" id="patrociniosInstitucion">
                        
                        
                    
                            <div class="container mb-3">
                                <div class="row g-2">
                                    <div class="accordion accordion-flush" id="accordionUsuarios">
                                        <div class="accordion-item">
	                                            <h2 class="accordion-header" id="heading1">
		                                            <button class="accordion-button collapsed" type="button"
		                                                    data-bs-toggle="collapse" data-bs-target="#user1"
		                                                    aria-expanded="false" aria-controls="user1">
		                                                <img src="./img/medalla-de-oro.png" alt="nivel oro" width="32" height="32" class="me-2">
		                                                Tecnologia punta del este 2026
		                                            </button>
	                                            </h2>
	                                            <div id="user1" class="accordion-collapse collapse" aria-labelledby="heading1" data-bs-parent="#accordionUsuarios">
	                                                <div class="accordion-body">
	                                                    <div class="row row-cols-2">
	                                                        <div class="col"><p><strong>Fecha de registro:</strong><br> 21-08-2025</p></div>
	                                                        <div class="col"><p><strong>Aporte:</strong> $2000</p></div>
	                                                        <div class="col"><p><strong>Codigo de patrocinio:</strong> TECHUDELAR</p></div>
	                                                        <div class="col"><p><strong>Entradas regaladas:</strong>4</p></div>
	                                                    </div>
	                                                    
	                                                </div>
	                                            </div>
                                       </div>

                                        
                                    </div>
                                    

                                    

                                </div>
                            </div>
                         
                            
                            
                            
                        </div>

                    </div>
                </div>
       
       
       
       
       
       
       
       
        <h3>${institucion.nombre}</h3>
      </c:forEach>
      
      
    </div>
  </jsp:attribute>
</t:WrapperLayout>
	




