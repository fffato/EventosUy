package com.eventosuy.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import logica.Factory;
import persistencia.CargadorDatosPrueba;
import logica.ControladorEventoImpl;
import datatypes.*;

/**
 * Servlet implementation class EdicionesServlet
 */
@WebServlet("/ediciones")
public class EdicionesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EdicionesServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub

		
		CargadorDatosPrueba datos = new CargadorDatosPrueba("2025", true);
		datos.cargarTareaUnoEntregaTres();
		
		String nomEdicion = request.getParameter("ed"); 
		nomEdicion = "Web Summit 2026"; //prueba
	    if (nomEdicion == null || nomEdicion.isBlank()) {
	      response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta el parámetro 'ed'");
	      return;
	    }

	    try {
	        DTEdicionExtendido edx = Factory.getInstance().getControladorEventoImpl().ObtenerDTExtendidoEdicion(nomEdicion);
	        String eve = Factory.getInstance().getControladorEventoImpl().obtenerNombreEventoDeEdicion(nomEdicion);
	        if (edx == null) {
	          response.sendError(HttpServletResponse.SC_NOT_FOUND, "Edición no encontrada");
	          return;
	        }

	        request.setAttribute("nombre", edx.getNombre());          // DTEdicion
	        request.setAttribute("sigla", edx.getSigla());  
	        request.setAttribute("inicio", edx.getInicio());  
	        request.setAttribute("fin", edx.getFin());  
	        request.setAttribute("ciudad", edx.getCiudad());  
	        request.setAttribute("pais", edx.getPais());  
	        request.setAttribute("organizador", edx.getOrganizador()); 
	        request.setAttribute("estado", edx.getEstado());  
	        
	        request.setAttribute("evento", eve);
	        
	        request.setAttribute("tipos", edx.getTiposRegistro());      // List<DTTipoRegistro>
	        request.setAttribute("registros", edx.getRegistros());      // List<DTRegistro>
	        request.setAttribute("patrocinios", edx.getPatrocinios());  // List<DTPatrocinio>

	        //  forward a la vista
	        request.getRequestDispatcher("/WEB-INF/ediciones/ediciones.jsp").forward(request, response);

	    } catch (Exception ex) {
	        log("Error en EdicionesServlet", ex);   // esto imprime stacktrace en el log del server
	        response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error consultando la edición");
	    }

	    }


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
