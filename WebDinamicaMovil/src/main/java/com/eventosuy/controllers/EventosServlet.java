package com.eventosuy.controllers;

import java.io.File;
import java.io.IOException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import datatypes.DTEvento;
import excepciones.NombreEdicionYaExiste;
import excepciones.NombreEventoExistenteException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import logica.ControladorEvento;
import logica.Factory;
import persistencia.CargadorDatosPrueba;

/**
 * Servlet implementation class EventosServlet
 */
@MultipartConfig
@WebServlet("/eventos")
public class EventosServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public EventosServlet() {
		super();
		CargadorDatosPrueba datos = new CargadorDatosPrueba("datos-prueba-tarea2p2-csv-v1_1/2025", true);
		datos.cargarTareaUnoEntregaTres();
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		ControladorEvento controladorEvento = Factory.getInstance().getControladorEventoImpl();

		List<String> categorias = controladorEvento.getCategorias();
		Map<String, DTEvento> eventos = controladorEvento.obtenerEventos();

		request.setAttribute("categorias", categorias);
		request.setAttribute("eventos", eventos);
		request.setAttribute("ediciones", controladorEvento.obtenerEdiciones());

		request.getRequestDispatcher("/WEB-INF/eventos/eventos.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
			ControladorEvento controladorEvento = Factory.getInstance().getControladorEventoImpl();
			String accion = (String) request.getParameter("accion");
	
			if (accion == null) {
				request.setAttribute("toastMessage", "Error: falta el parámetro 'accion'.");
				request.setAttribute("toastType", "error");
				request.getRequestDispatcher("/WEB-INF/eventos/eventos.jsp").forward(request, response);
				return;
			}
	
			switch (accion) {
			case "consultarEdicion":
				String edicion = request.getParameter("edicion");
				if (edicion == null || "".equals(edicion)) {
					enviarToastConError(request, response, "Error consultando edicion");
		            response.sendRedirect(request.getContextPath() + "/eventos");
		            return;
				} else {
					response.sendRedirect(request.getContextPath() + "/ediciones?ed="+URLEncoder.encode(edicion, "UTF-8"));
					return;
				}
			default:
				request.setAttribute("toastMessage", "Acción desconocida: " + accion);
				request.setAttribute("toastType", "warning");
				response.sendRedirect(request.getContextPath() + "/eventos");
			}
	}

	
	private void enviarToastConError(HttpServletRequest request, HttpServletResponse response, String errorMsg)
			throws ServletException, IOException {
		response.sendRedirect(request.getContextPath() + "/eventos?err="+errorMsg);
	}
	
	
}
