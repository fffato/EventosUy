<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:WrapperLayout>
  <jsp:attribute name="centerColumn">
    <div class="py-4">
      <div class="row g-4 align-items-start">
        <!-- Imagen, falta esto -->
        <div class="col-md-4">
          <img src="${pageContext.request.contextPath}/img/IMG-EDEV03.jpeg"
               class="card-img-top img-thumbnail" alt="Imagen de la edición">
        </div>

        <!-- Texto y datos funcionan menos fecha alta-->
        <div class="col-md-8">
          <h2 class="mb-3">${nombre}</h2>

          <dl class="row mb-0">
            <dt class="col-sm-3">Ciudad</dt>
            <dd class="col-sm-9">${ciudad}</dd>

            <dt class="col-sm-3">País</dt>
            <dd class="col-sm-9">${pais}</dd>

            <dt class="col-sm-3">Sigla</dt>
            <dd class="col-sm-9">${sigla}</dd>

            <dt class="col-sm-3">Fecha inicio</dt>
            <dd class="col-sm-9">${inicio}</dd>

            <dt class="col-sm-3">Fecha fin</dt>
            <dd class="col-sm-9">${fin}</dd>

<!-- Resolver fecha alta -->
            <dt class="col-sm-3">Fecha alta</dt>
            <dd class="col-sm-9">21/04/2024</dd>
          </dl>

<!-- Resolver  -->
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

<<<<<<< HEAD
      <!-- evento funciona -->
=======
      <!-- evento -->
>>>>>>> e2f8d1c (fix)
      <div class="mb-3">
        <div class="fw-bold small text-uppercase text-muted">Evento</div>
        <div class="d-flex align-items-center mt-2">
          <img src="${pageContext.request.contextPath}/img/IMG-EDEV04.jpeg"
               alt="Evento" class="rounded me-2" width="48" height="48">
          <div>${evento}</div>
        </div>
      </div>

<<<<<<< HEAD
      <!-- organizador funciona -->
=======
      <!-- organizador -->
>>>>>>> e2f8d1c (fix)
      <div class="mb-3">
        <div class="fw-bold small text-uppercase text-muted">Organizador</div>
        <div class="d-flex align-items-center mt-2">
          <img src="${pageContext.request.contextPath}/img/IMG-US04.jpeg"
               alt="Organizador" class="rounded me-2" width="48" height="48">
          <div>${organizador}</div>
        </div>
      </div>

      <hr class="my-3">

<<<<<<< HEAD
      <!-- tipos de registro  -->
=======
      <!-- tipos de registro -->
>>>>>>> e2f8d1c (fix)
      <h6 class="mb-2">Tipos de registro</h6>
      <div class="list-group mb-3">
        <!-- corredor 21K -->
        <a class="list-group-item list-group-item-action"
           data-bs-toggle="collapse"
           href="#tr-general"
           role="button"
           aria-expanded="false"
           aria-controls="tr-general">
          Corredor 21K
        </a>
        <div class="collapse mt-2" id="tr-general">
          <div class="card shadow-sm">
            <div class="card-body">
              <h4 class="card-title mb-1">Corredor 21K</h4>
              <h6 class="card-subtitle text-body-secondary mb-3">
                Inscripción a la media maratón
              </h6>

              <div class="row g-3">
                <div class="col-sm-6">
                  <span class="fw-semibold">Costo</span>
                  <span> $500</span>
                </div>
                <div class="col-sm-6">
                  <span class="fw-semibold">Cupo:</span>
                  <span>500</span>
                </div>
              </div>

              <div class="mt-3">
                <img src="${pageContext.request.contextPath}/htmlhardcode/img/tr_general.jpg"
                     class="d-block w-100 rounded" alt="General">
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- patrocinios -->
      <h6 class="mb-2">Patrocinios</h6>
      <!-- logica para obtener patrocinios -->

    </aside>
  </jsp:attribute>

  <jsp:attribute name="modals">
    <!-- modales -->
  </jsp:attribute>
</t:WrapperLayout>


