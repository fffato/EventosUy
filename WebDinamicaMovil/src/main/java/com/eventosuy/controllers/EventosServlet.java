package com.eventosuy.controllers;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import publisher.DtEdicion;
import publisher.DtEvento;
import publisher.EventoPublisher;
import publisher.EventoPublisherService;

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
		
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		EventoPublisherService service = new EventoPublisherService();
		EventoPublisher eventoPublisher = service.getEventoPublisherPort();
		
		List<String> categorias = eventoPublisher.getCategorias().getItem();
		List<DtEvento> eventoslist = eventoPublisher.obtenerEventos().getItem();
		Map<String,DtEvento>eventos = new HashMap<>(); 
		for(DtEvento e :eventoslist) {
			eventos.put(e.getNombre(), e);
			
		}
		List<DtEdicion> ediciones = eventoPublisher.getEdiciones().getItem();

		request.setAttribute("categorias", categorias);
		request.setAttribute("eventos", eventos);
		request.setAttribute("ediciones", ediciones);

		request.getRequestDispatcher("/WEB-INF/eventos/eventos.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
			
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
