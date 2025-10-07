package com.eventosuy.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import datatypes.DTInstitucion;
import logica.Factory;
import logica.ControladorEvento;
import logica.ControladorPatrocinioInstitucion;
import logica.ControladorPatrocinioInstitucionImpl;
import persistencia.CargadorDatosPrueba;


@WebServlet("/PatrociniosServlet")
public class PatrociniosServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public PatrociniosServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Factory factory = Factory.getInstance();
		CargadorDatosPrueba cargador = new CargadorDatosPrueba("datos-prueba-tarea2p2-csv-v1_0/2025",true);
		cargador.cargarTareaUnoEntregaTres();
		ControladorEvento cont = factory.getControladorEventoImpl();
		List<String> categorias = cont.GetCategorias();
		request.setAttribute("categorias", categorias);
		
		ControladorPatrocinioInstitucion controladorP = factory.getControladorPatrocinioInstitucion();
		//if(request.getAttribute("action") == "consultarEdiciones") {
		List<DTInstitucion> instituciones = controladorP.obtenerInstituciones();
		request.setAttribute("instituciones",instituciones);
		request.getRequestDispatcher("/WEB-INF/instituciones/instituciones.jsp").forward(request, response);
		//}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
