<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags"%>

<t:WrapperLayout>
	<jsp:attribute name="centerColumn">
	
		<div class="container">
	        <div class="row">
	            <div class="col">
	                <h1 class="fs-1 fw-bold">Eventos</h1>
	            </div>
	            <div class="col d-flex justify-content-end align-self-center">
	                <button type="button" class="btn btn-outline-secondary fw-semibold" data-bs-toggle="modal" data-bs-target="#modalAltaEvento">
	                    + Evento
	                </button>
	            </div>
	        </div>
		</div>
		
	
      <div class="card mb-3">
        <div class="row g-0 align-items-center">
            <div class="d-flex justify-content-center align-items-center h-100 col-md-4">
                <img src="./img/noimage.png" class="img-thumbnail w-25">
            </div>
            <div class="col-md-8">
                <div class="card-body">
                    <a href="">
                        <h5 class="card-title">Conferencia de tecnologia (CONFTEC)</h5>
                    </a>
                    <p class="card-text">Evento sobre innovación tecnológica</p>
                    <p class="card-text">
                        <small class="text-body-secondary">Tecnología, Innovación</small><br>
                        <small class="text-body-secondary">Creado el 10-01-2025</small>
                    </p>
                    <p class="card-text"></p>
                    <p class="d-inline-flex gap-1">
                        <a class="btn btn-primary"
								data-bs-toggle="collapse" href="#edicionesMontevideoRock"
								role="button" aria-expanded="false"
								aria-controls="collapseExample">
                            Ver ediciones
                        </a>
                        <button
								class="btn btn-outline-secondary fw-semibold"
								data-bs-toggle="modal" data-bs-target="#modalEdicion"
								data-event-id="MONROCK" data-event-nombre="Montevideo Rock">
                            + Edición
                        </button>
                    </p>
                </div>
            </div>
	</jsp:attribute>

	<jsp:attribute name="rightColumn">
		<h2>Hola2</h2>
	</jsp:attribute>

	<jsp:attribute name="modals">
		<p>Modals aqui</p>
	</jsp:attribute>
</t:WrapperLayout>
