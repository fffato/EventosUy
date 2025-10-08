package com.eventosuy.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import datatypes.DTEvento;
import logica.ControladorEvento;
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
		ControladorEvento controladorEvento = Factory.getInstance().getControladorEventoImpl();
		
		List<String> categorias = controladorEvento.GetCategorias();
		Map<String, DTEvento> eventos = controladorEvento.ObtenerEventos();
		
		request.setAttribute("categorias", categorias);
		request.setAttribute("eventos", eventos);
		request.setAttribute("ediciones", controladorEvento.ObtenerEdiciones());
		request.setAttribute("rol", "rol_aqui");
		
		request.getRequestDispatcher("/WEB-INF/eventos/eventos.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("RECIBI UN POST");
		String accion = (String) request.getParameter("accion");
		if (accion == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta el parámetro 'accion'");
            return;
        }

		switch (accion) {
			case "altaEvento":
				
				break;
			default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Acción desconocida: " + accion);
		}
		doGet(request, response);
	}

}
