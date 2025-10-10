package com.eventosuy.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import datatypes.DTEvento;
import excepciones.NombreEdicionYaExiste;
import excepciones.NombreEventoExistenteException;
import logica.ControladorEvento;
import logica.Factory;
import persistencia.CargadorDatosPrueba;
import java.util.List;

import logica.Factory;
import persistencia.CargadorDatosPrueba;

/**
 * Servlet implementation class EventosServlet
 */
@WebServlet("/eventos")
public class EventosServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EventosServlet() {
        super();
        CargadorDatosPrueba datos = new CargadorDatosPrueba("datos-prueba-tarea2p2-csv-v1_0/2025", true);
		datos.cargarTareaUnoEntregaTres();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nickname_org_prueba = "miseventos";
		ControladorEvento controladorEvento = Factory.getInstance().getControladorEventoImpl();
		
		HttpSession sesion = request.getSession(true);
		sesion.setAttribute("rol", "organizador");
		sesion.setAttribute("nickname", nickname_org_prueba);
		
		List<String> categorias = controladorEvento.GetCategorias();
		Map<String, DTEvento> eventos = controladorEvento.ObtenerEventos();
		
		request.setAttribute("categorias", categorias);
		request.setAttribute("eventos", eventos);
		request.setAttribute("ediciones", controladorEvento.ObtenerEdiciones());
		request.setAttribute("rol", "organizador");
		
		request.getRequestDispatcher("/WEB-INF/eventos/eventos.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ControladorEvento controladorEvento = Factory.getInstance().getControladorEventoImpl();
		String accion = (String) request.getParameter("accion");				
		
		if (accion == null) {
	        request.setAttribute("toastMessage", "Error: falta el parámetro 'accion'.");
	        request.setAttribute("toastType", "error");
	        request.getRequestDispatcher("/WEB-INF/eventos/eventos.jsp").forward(request, response);
	        return;
	    }

		switch (accion) {
			case "altaEvento":
				altaEvento(request, response, controladorEvento);
				break;
			case "altaEdicion":
				altaEdicion(request, response, controladorEvento);
				break;
			case "consultarEdicion":
				if (request.getParameter("edicion") == null || "".equals(request.getParameter("edicion")))
					enviarToastConError(request, response, "Error consultando edicion");
				request.setAttribute("ed", request.getParameter("edicion"));
				request.getRequestDispatcher("/ediciones").forward(request, response);
				break;
			default:
	            request.setAttribute("toastMessage", "⚠️ Acción desconocida: " + accion);
	            request.setAttribute("toastType", "warning");
	    }
		response.sendRedirect(request.getContextPath() + "/eventos");
	}

	private void altaEdicion(HttpServletRequest request, HttpServletResponse response,
			ControladorEvento controladorEvento) throws ServletException, IOException {
		if (!validarAltaEdicion(request, response))
			return;
		
		HttpSession sesion = request.getSession(false);
		if (sesion == null || 
				sesion.getAttribute("nickname") == null || 
				sesion.getAttribute("rol") == null || 
				!"organizador".equals((String) sesion.getAttribute("rol")))
			enviarToastConError(request, response, "Usted no tiene permiso de realizar esta operacion.");
		
		LocalDateTime inicio = LocalDate.parse(request.getParameter("inicio")).atStartOfDay();
		LocalDateTime fin = LocalDate.parse(request.getParameter("fin")).atStartOfDay();
		
		try {
			controladorEvento.AltaDeEdicion(
				request.getParameter("eventoNombre"),
				(String) sesion.getAttribute("nickname"),
				request.getParameter("nombreEdicion"),
				request.getParameter("sigla"),
				request.getParameter("ciudad"),
				request.getParameter("pais"),
				inicio,
				fin,
				LocalDateTime.now(),
				"noimage.png"
			);
			establecerToastExitoso(request);
		} catch (NombreEdicionYaExiste e) {
			enviarToastConError(request, response, "❌ Ya existe una edicion con ese nombre.");
		    e.printStackTrace();
		} catch (IllegalArgumentException e) {
			enviarToastConError(request, response, e.getMessage());
			e.printStackTrace();
		}
		
	}

	private boolean validarAltaEdicion(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String[] params = {"eventoNombre","nombreEdicion","sigla","inicio","fin","ciudad","pais"};
		return validate(request, response, params);
	}

	private boolean esVacio(HttpServletRequest request, HttpServletResponse response, String nombreCampoForm)
			throws ServletException, IOException {
		return request.getParameter(nombreCampoForm) == null || "".equals(request.getParameter(nombreCampoForm));
	}

	private void altaEvento(HttpServletRequest request, HttpServletResponse response,
			ControladorEvento controladorEvento) throws ServletException, IOException {
		if (!validarAltaEvento(request, response))
			return;
		
		Set<String> categorias = new HashSet<String>();
		if (request.getParameter("categorias") != null)
			for (String categoriaElegida : request.getParameterValues("categorias"))
				categorias.add(categoriaElegida);
		
		try {
			controladorEvento.AltaDeEvento(
				request.getParameter("nombre"),
				request.getParameter("descripcion"), 
				request.getParameter("sigla"), 
				LocalDate.now(), 
				categorias,
				"noimage.png"
			);
//					manejarImagen(request, response);
			establecerToastExitoso(request);
		} catch (NombreEventoExistenteException e) {
			enviarToastConError(request, response, e.getMessage());
			e.printStackTrace();
		}
	}

	private void establecerToastExitoso(HttpServletRequest request) {
		HttpSession sesion = request.getSession(false);
		sesion.setAttribute("toastMessage", "✅ Evento creado exitosamente.");
		sesion.setAttribute("toastType", "success");
	}

	private boolean validarAltaEvento(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String[] params = {"nombre", "descripcion", "sigla", "categorias"};
		return validate(request, response, params);
	}
	
	private boolean validate(HttpServletRequest request, HttpServletResponse response, String[] params) throws ServletException, IOException {
		for (String param : params)
			if (esVacio(request, response, param)) {
				enviarToastConError(request, response, "El campo " + param + " no puede ser vacio.");
				return false;
			}
		return true;
	}
	
	private void manejarImagen(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	    Part filePart = request.getPart("imagen");
	    
	    if (filePart == null || filePart.getSize() == 0) {
	        System.out.println(request.getParameter("nombre") + " no subio una imagen");
	    	return;
	    }

        if (filePart.getSize() > 1024 * 1024) {
        	enviarToastConError(request, response, "La imagen supera 1MB");
            return;
        }

        String contentType = filePart.getContentType();
        if (!contentType.equals("image/jpeg") && !contentType.equals("image/png")) {
        	enviarToastConError(request, response, "Solo se permiten JPG o PNG");
            return;
        }

        String extension = contentType.equals("image/jpeg") ? ".jpg" : ".png";
        String fileName = java.util.UUID.randomUUID().toString() + extension;

        String uploadPath = getServletContext().getRealPath("") + File.separator + "img";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        filePart.write(uploadPath + File.separator + fileName);

        System.out.println("Imagen guardada como: " + fileName);
	}
	
	private void enviarToastConError(HttpServletRequest request, HttpServletResponse response, String errorMsg) throws ServletException, IOException {
        HttpSession sesion = request.getSession(false);
		sesion.setAttribute("toastMessage", errorMsg);
		sesion.setAttribute("toastType", "error");
	}

}
