<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<t:WrapperLayout>
  <jsp:attribute name="centerColumn">
    <div class="py-4">
      <div class="row g-4 align-items-start">
        <!-- Imagen -->
        <div class="col-md-4">
          <img src="${pageContext.request.contextPath}/img/IMG-EDEV03.jpeg"
               class="card-img-top img-thumbnail" alt="Imagen de la edición">
        </div>

        <!-- Texto y datos -->
        <div class="col-md-8">
          <h2 class="mb-3">Maratón de Montevideo 2024</h2>

          <dl class="row mb-0">
            <dt class="col-sm-3">Ciudad</dt>
            <dd class="col-sm-9">Montevideo</dd>

            <dt class="col-sm-3">País</dt>
            <dd class="col-sm-9">Uruguay</dd>

            <dt class="col-sm-3">Sigla</dt>
            <dd class="col-sm-9">MARATON24</dd>

            <dt class="col-sm-3">Fecha inicio</dt>
            <dd class="col-sm-9">14/09/2024</dd>

            <dt class="col-sm-3">Fecha fin</dt>
            <dd class="col-sm-9">14/09/2024</dd>

            <dt class="col-sm-3">Fecha alta</dt>
            <dd class="col-sm-9">21/04/2024</dd>
          </dl>

          <button class="btn btn-secondary fw-semibold ms-2 mt-4"
                  type="button"
                  data-bs-toggle="collapse"
                  data-bs-target="#detallesDeRegistro"
                  aria-expanded="false"
                  aria-controls="detallesDeRegistro">
            Ver detalles del registro
          </button>

          <div class="collapse mt-3" id="detallesDeRegistro">
            <div class="p-3 border rounded bg-light">
              <p class="mb-2"><strong>Fecha de registro:</strong> 30/07/2024</p>
              <p class="mb-2">
                <strong>Tipo de registro:</strong> Corredor 21K<br>
                <small class="text-body-secondary">Inscripción a la media maratón</small>
              </p>
              <p class="mb-2"><strong>Costo:</strong> $500</p>
              <p class="mb-0"><strong>Cupos:</strong> 500</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  </jsp:attribute>


  <jsp:attribute name="rightColumn">
    <aside class="p-3 border rounded bg-light h-100">

      <!-- evento -->
      <div class="mb-3">
        <div class="fw-bold small text-uppercase text-muted">Evento</div>
        <div class="d-flex align-items-center mt-2">
          <img src="${pageContext.request.contextPath}/img/IMG-EDEV04.jpeg"
               alt="Evento" class="rounded me-2" width="48" height="48">
          <div>Maratón de Montevideo</div>
        </div>
      </div>

      <!-- organizador -->
      <div class="mb-3">
        <div class="fw-bold small text-uppercase text-muted">Organizador</div>
        <div class="d-flex align-items-center mt-2">
          <img src="${pageContext.request.contextPath}/img/IMG-US04.jpeg"
               alt="Organizador" class="rounded me-2" width="48" height="48">
          <div>US04</div>
        </div>
      </div>

      <hr class="my-3">
      
       <!-- Botón para abrir el modal de alta -->
      <button type="button" class="btn btn-primary mb-3" data-bs-toggle="modal" data-bs-target="#modalAltaTipoRegistro">
        Agregar nuevo tipo de Registro
      </button>

      <!-- tipos de registro -->
      <h6 class="mb-2">Tipos de registro</h6>

<div class="list-group mb-3">
  <c:choose>
    <c:when test="${empty tipos}">
      <div class="text-body-secondary small">
        No hay tipos de registro para esta edición.
      </div>
    </c:when>

    <c:otherwise>
      <c:forEach var="t" items="${tipos}" varStatus="st">
        <!-- Link que abre/cierra el collapse -->
        <a class="list-group-item list-group-item-action"
           data-bs-toggle="collapse"
           href="#tr-${st.index}"
           aria-expanded="false">
          ${t.nombre}
        </a>

        <!-- Panel colapsable con detalles -->
        <div class="collapse mt-2" id="tr-${st.index}">
          <div class="card shadow-sm">
            <div class="card-body">
              <h4 class="card-title mb-1">${t.nombre}</h4>
              <h6 class="card-subtitle text-body-secondary mb-3">
                ${t.descripcion}
              </h6>

              <div class="row g-3">
                <div class="col-sm-6">
                  <span class="fw-semibold">Costo</span>
                  <span>
                    $<fmt:formatNumber value="${t.costo}" type="number"/>
                  </span>
                </div>
                <div class="col-sm-6">
                  <span class="fw-semibold">Cupo:</span>
                  <span>${t.cupo}</span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </c:forEach>
    </c:otherwise>
  </c:choose>
</div>

      <!-- patrocinios -->
      <h6 class="mb-2">Patrocinios</h6>
      <!-- logica para obtener patrocinios -->

    </aside>

 </jsp:attribute><jsp:attribute name="modals">
  <jsp:include page="/WEB-INF/templates/modals/AltaTipoRegistro.jsp">
    <jsp:param name="postAction" value="${pageContext.request.contextPath}/ediciones/${sigla}/tipos" />
    <jsp:param name="sigla"      value="${sigla}" />
    <jsp:param name="nombre"     value="${nombre}" />
  </jsp:include>
</jsp:attribute><jsp:body/></t:WrapperLayout>


