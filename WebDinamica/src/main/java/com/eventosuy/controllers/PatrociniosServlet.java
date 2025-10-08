package com.eventosuy.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import datatypes.DTInstitucion;
import datatypes.DTPatrocinio;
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
        CargadorDatosPrueba cargador = new CargadorDatosPrueba("datos-prueba-tarea2p2-csv-v1_0/2025",true);
        cargador.cargarTareaUnoEntregaTres();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String accion = request.getParameter("accion");
		if("altaInstitucion".equals(accion))
		{
			System.out.println("volvi al servlet con la accion");
		}else {
		Factory factory = Factory.getInstance();
	
		ControladorEvento cont = factory.getControladorEventoImpl();
		List<String> categorias = cont.GetCategorias();
		request.setAttribute("categorias", categorias);
		
		ControladorPatrocinioInstitucion controladorP = factory.getControladorPatrocinioInstitucion();
		
		//if(request.getAttribute("action") == "consultarEdiciones") {
		List<DTInstitucion> instituciones = controladorP.obtenerInstituciones();
		Map<Integer,List<DTPatrocinio>> mapInstitucionesPatrocinios = new HashMap<Integer,List<DTPatrocinio>>();
		for(DTInstitucion dtinstitucion: instituciones) {
			int id = dtinstitucion.getId();
			List<DTPatrocinio> patrocinios = controladorP.obtenerPatrociniosIdInstitucion(id);
			mapInstitucionesPatrocinios.put(id, patrocinios);
		}
		request.setAttribute("mapPatrocinios",mapInstitucionesPatrocinios);
		request.setAttribute("instituciones",instituciones);
		request.getRequestDispatcher("/WEB-INF/instituciones/instituciones.jsp").forward(request, response);
		//}
		}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
