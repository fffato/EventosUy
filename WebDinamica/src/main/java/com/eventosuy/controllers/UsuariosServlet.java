package com.eventosuy.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

import datatypes.DTUsuario;
import logica.Factory;
import persistencia.CargadorDatosPrueba;
import logica.ControladorUsuario;

/**
 * Servlet implementation class UsuariosServlet
 */
@WebServlet("/usuarios")
public class UsuariosServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Factory factory = Factory.getInstance();
	ControladorUsuario cu = factory.getControladorUsuario();

	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UsuariosServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		CargadorDatosPrueba datos = new CargadorDatosPrueba("2025",true);
		datos.cargarTareaUnoEntregaTres();
		Map<String,DTUsuario> usuarios = cu.Listar();
		request.setAttribute("usuarios", usuarios);
		request.getRequestDispatcher("/WEB-INF/usuarios/usuarios.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
