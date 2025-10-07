package com.eventosuy.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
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
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<String> categorias = null;
		CargadorDatosPrueba datos = new CargadorDatosPrueba("2025", true);
		datos.cargarTareaUnoEntregaTres();
		
		categorias = Factory.getInstance().getControladorEventoImpl().GetCategorias();
		request.setAttribute("categorias", categorias);
		request.getRequestDispatcher("/WEB-INF/eventos/eventos.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
