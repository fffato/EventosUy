<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!-- Modal para alta de Institución -->
<div class="modal fade" id="modalAltaInstitucion"
     data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1"
     aria-labelledby="modalAltaInstitucionLabel" aria-hidden="true">

    <div class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
        <div class="modal-content">

            <!-- Formulario dentro del modal -->
            <form action="PatrociniosServlet" method="post" id="altaInstitucionForm" enctype="multipart/form-data">
                <input type="hidden" name="accion" value="altaInstitucion">
                <!-- Header del modal -->
                <div class="modal-header">
                    <h5 class="modal-title" id="modalAltaInstitucionLabel">Nueva Institución</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
                </div>

                <!-- Body del modal -->
                <div class="modal-body">

                    <!-- Nombre (único) -->
                    <div class="mb-3">
                        <label for="nombre" class="form-label">Nombre de la Institución <span class="text-danger">(único)</span></label>
                        <input type="text" class="form-control" id="nombre" name="nombre" required minlength="2" placeholder="Ingrese nombre">
                        <div class="invalid-feedback">Debe ingresar un nombre válido.</div>
                    </div>

                    <!-- Sitio web -->
                    <div class="mb-3">
                        <label for="sitio" class="form-label">Sitio Web</label>
                        <input type="url" class="form-control" id="sitio" name="sitio" placeholder="https://" maxlength="200">
                        <div class="invalid-feedback">Debe ingresar una URL válida.</div>
                    </div>

                    <!-- Descripción -->
                    <div class="mb-3">
                        <label for="descripcion" class="form-label">Descripción</label>
                        <textarea class="form-control" id="descripcion" name="descripcion" rows="4" required placeholder="Descripción..."></textarea>
                        <div class="invalid-feedback">La descripción es obligatoria.</div>
                    </div>

                    <!-- Imagen opcional -->
                    <div class="mb-3">
                        <label for="imagen" class="form-label">Imagen (opcional)</label>
                        <input type="file" class="form-control" id="imagen" name="imagen" accept="image/*">
                        <div class="form-text">Formatos admitidos: JPG/PNG. Máx: 1MB.</div>
                        <div class="mt-2">
                            <img id="preview" class="img-preview d-none rounded border" alt="Vista previa de la imagen">
                        </div>
                    </div>

	                <!-- Footer del modal -->
	                <div class="modal-footer">
	                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
	                    <button type="submit" class="btn btn-primary">Aceptar</button>
	                </div>
                </div>
            </form>
        </div>
    </div>
</div>
