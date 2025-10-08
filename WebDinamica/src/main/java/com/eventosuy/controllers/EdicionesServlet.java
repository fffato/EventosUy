package com.eventosuy.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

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
        CargadorDatosPrueba datos = new CargadorDatosPrueba("2025", true);
		datos.cargarTareaUnoEntregaTres();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub

		
		//CargadorDatosPrueba datos = new CargadorDatosPrueba("2025", true);
		//datos.cargarTareaUnoEntregaTres();
		
		String nomEdicion = request.getParameter("ed"); 
		nomEdicion = "Web Summit 2026"; //prueba
	    if (nomEdicion == null || nomEdicion.isBlank()) {
	      response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta el parámetro 'ed'");
	      return;
	    }
	    
	 // session 
	    HttpSession session = request.getSession();
	    if (session.getAttribute("rol") == null) {
	      // cambiar aca para las pruebas
	      session.setAttribute("rol",   "asistente"); // organizador | asistente | visitante
	      session.setAttribute("nickname", "andrearod");        // nickname del usuario logueado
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
	        
	        Set<DTTipoRegistro> setTipos = edx.getTiposRegistro(); // viene como Set
	        List<DTTipoRegistro> listaTipos = new ArrayList<>();
	        if (setTipos != null) listaTipos.addAll(setTipos);  
	        request.setAttribute("tipos", listaTipos);// List<DTTipoRegistro>
	        request.setAttribute("patrocinios", edx.getPatrocinios());  // List<DTPatrocinio>

	        
	        String rol   = String.valueOf(session.getAttribute("rol"));
	        String nickname = String.valueOf(session.getAttribute("nickname"));

	        //flags para saber que tipo de usuario usuario tenemos
	        boolean esOrganizador  = "organizador".equalsIgnoreCase(rol);
	        boolean esAsistente    = "asistente".equalsIgnoreCase(rol);
	        boolean esVisitante    = "visitante".equalsIgnoreCase(rol);

	        //organizador de la edicion?
	        boolean listarRegistros = esOrganizador && nickname != null && nickname.equalsIgnoreCase(edx.getOrganizador());

	        //asistente registrado en la edicion?
	        DTRegistro miRegistro = null;
	        if (esAsistente && edx.getRegistros() != null) {
	          for (DTRegistro r : edx.getRegistros()) {
	            String nick = r.getNicknameAsistente(); 
	            if (nickname != null && nickname.equalsIgnoreCase(nick)) {
	              miRegistro = r;
	              break;
	            }
	          }
	        }
	        
	        
	        request.setAttribute("listarRegistros", listarRegistros);
	        Set<DTRegistro> registrosSet = edx.getRegistros(); 
	        List<DTRegistro> registros =
	            (registrosSet == null) ? java.util.Collections.emptyList() : new java.util.ArrayList<>(registrosSet);
	        request.setAttribute("registros", registros);

	        

	        request.setAttribute("detallarRegistro", miRegistro != null);
	        request.setAttribute("miRegistro", miRegistro);
	      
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
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {

	  request.setCharacterEncoding("UTF-8");

	  String action = request.getParameter("action");
	  if (action == null || action.isBlank()) {
	    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta 'action'");
	    return;
	  }

	  try {
	    switch (action) {
	      case "altaTipoRegistro": {
	        darDeAltaTipoRegistro(request, response);
	        return;
	      }

	      default: {
	        response.sendError(HttpServletResponse.SC_NOT_FOUND,
	            "Acción POST no soportada: " + action);
	        return;
	      }
	    }
	  } catch (Exception ex) {
	    log("Error en doPost(action=" + action + ")", ex);
	    response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error procesando la acción");
	  }
	}

	private void darDeAltaTipoRegistro(HttpServletRequest request, HttpServletResponse response)
	    throws Exception {

	  String nombreEdicion = request.getParameter("nombreEdicion");
	  String nombre        = request.getParameter("nombre");
	  String descripcion   = request.getParameter("descripcion");
	  String costoStr      = request.getParameter("costo");
	  String cupoStr       = request.getParameter("cupo");

	  if (isBlank(nombreEdicion, nombre, descripcion, costoStr, cupoStr)) {
	    redirectError(request, response, nombreEdicion, "Todos los campos son obligatorios");
	    return;
	  }

	  java.math.BigDecimal costo;
	  int cupo;
	  try {
	    costo = new java.math.BigDecimal(costoStr.replace(",", "."));
	    cupo  = Integer.parseInt(cupoStr);
	  } catch (NumberFormatException nfe) {
	    redirectError(request, response, nombreEdicion, "Formato de número inválido en costo o cupo");
	    return;
	  }

	  var ctrl = Factory.getInstance().getControladorEventoImpl();
	  try {
	    ctrl.AltaDeTipoDeRegistro(nombre, descripcion, costo, cupo, nombreEdicion);
	  } catch (excepciones.NombreTipoDeRegistroParaEdicionExistenteException e) {
	    redirectError(request, response, nombreEdicion,
	        "Ya existe un tipo de registro con ese nombre para la edición");
	    return;
	  }

	  redirectOk(request, response, nombreEdicion, null);
	}

	private boolean isBlank(String... xs) {
	  for (String s : xs) if (s == null || s.isBlank()) return true;
	  return false;
	}

	private void redirectOk(HttpServletRequest req, HttpServletResponse resp,
	                        String nombreEdicion, String msg) throws IOException {
	  String ed = (nombreEdicion == null) ? "" : encode(nombreEdicion);
	  String qs = (msg == null || msg.isBlank()) ? "ok=1" : "ok=1&msg=" + encode(msg);
	  resp.sendRedirect(req.getContextPath() + "/ediciones?ed=" + ed + "&" + qs);
	}

	private void redirectError(HttpServletRequest req, HttpServletResponse resp,
	                           String nombreEdicion, String msg) throws IOException {
	  String ed = (nombreEdicion == null) ? "" : encode(nombreEdicion);
	  String em = (msg == null) ? "" : encode(msg);
	  // openModal=1 sirve para reabrir el modal y mostrar validaciones
	  resp.sendRedirect(req.getContextPath() + "/ediciones?ed=" + ed + "&err=" + em + "&openModal=1");
	}

	private String encode(String s) {
	  return java.net.URLEncoder.encode(s, java.nio.charset.StandardCharsets.UTF_8);
	}

}

