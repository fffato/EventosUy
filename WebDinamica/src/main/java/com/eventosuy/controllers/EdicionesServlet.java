package com.eventosuy.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
<<<<<<< HEAD
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
||||||| parent of 26ee0b8 (Registro a edicion de evento)
=======
import java.math.BigDecimal;
import java.time.LocalDateTime;
>>>>>>> 26ee0b8 (Registro a edicion de evento)
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import logica.Factory;
import persistencia.CargadorDatosPrueba;
import logica.ControladorEvento;
import logica.ControladorEventoImpl;
import logica.ControladorPatrocinioInstitucion;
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
        CargadorDatosPrueba datos = new CargadorDatosPrueba("datos-prueba-tarea2p2-csv-v1_0/2025", true);
        datos.cargarTareaUnoEntregaTres();  
        
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
<<<<<<< HEAD
		CargadorDatosPrueba datos = new CargadorDatosPrueba("2025", true);
		datos.cargarTareaUnoEntregaTres();
||||||| parent of 26ee0b8 (Registro a edicion de evento)
		
		//CargadorDatosPrueba datos = new CargadorDatosPrueba("2025", true);
		//datos.cargarTareaUnoEntregaTres();
=======
		//CargadorDatosPrueba datos = new CargadorDatosPrueba("2025", true);
		//datos.cargarTareaUnoEntregaTres();
>>>>>>> 26ee0b8 (Registro a edicion de evento)
		
		String nomEdicion = request.getParameter("ed"); 
		nomEdicion = "Tecnología Punta del Este 2026"; //prueba
	    if (nomEdicion == null || nomEdicion.isBlank()) {
	      response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta el parámetro 'ed'");
	      return;
	    }
	    
	 // session 
	    HttpSession session = request.getSession();
	    if (session.getAttribute("rol") == null) {
	      // cambiar aca para las pruebas
	      session.setAttribute("rol",   "asistente"); // organizador | asistente | visitante
	      session.setAttribute("nickname", "noexiste2");        // nickname del usuario logueado
	    }
	

	    try {
	        DTEdicionExtendido edx = Factory.getInstance().getControladorEventoImpl().ObtenerDTExtendidoEdicion(nomEdicion);
	        
	        
	        DTEdicion base = Factory.getInstance().getControladorEventoImpl().obtenerDTEdicion(nomEdicion);

		     // cambie formato a 09/10/2025 00:00
		     DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
	
		     String fechaAlta = "";
		     if (base != null && base.getFechaCreacion() != null) {
		         fechaAlta = base.getFechaCreacion().format(formato);
		     }
		     request.setAttribute("fechaAlta", fechaAlta);
	        
	        
	        String eve = Factory.getInstance().getControladorEventoImpl().obtenerNombreEventoDeEdicion(nomEdicion);
	        
	        if (edx == null) {
	          response.sendError(HttpServletResponse.SC_NOT_FOUND, "Edición no encontrada");
	          return;
	        }

	        String fechaInicio = "";
		     if (edx != null && edx.getInicio() != null) {
		         fechaInicio = edx.getInicio().format(formato);
		     }
		     request.setAttribute("inicio", fechaInicio);
	        
		     String fechaFin = "";
		     if (edx != null && edx.getInicio() != null) {
		         fechaFin = edx.getFin().format(formato);
		     }
		     request.setAttribute("fin", fechaFin);
	        
	        
	        request.setAttribute("nombre", edx.getNombre());          // DTEdicion
	        request.setAttribute("sigla", edx.getSigla());  
	        //request.setAttribute("inicio", edx.getInicio());  
	        //request.setAttribute("fin", edx.getFin());  
	        request.setAttribute("ciudad", edx.getCiudad());  
	        request.setAttribute("pais", edx.getPais());  
	        request.setAttribute("estado", edx.getEstado());  
	        request.setAttribute("organizador", edx.getOrganizador()); 
	        request.setAttribute("imgEdicion", base.getImg());  
	        
	        String nombreOrganizador = edx.getOrganizador();
	        DTUsuario organizador = Factory.getInstance().getControladorUsuario().Leer(nombreOrganizador);
	        request.setAttribute("imgOrganizador", organizador.getImg());
	        
	        request.setAttribute("evento", eve);
	        request.setAttribute("imgEvento", eve.getImg());
	        
	        Set<DTTipoRegistro> setTipos = edx.getTiposRegistro(); // viene como Set
	        List<DTTipoRegistro> listaTipos = new ArrayList<>();
	        if (setTipos != null) listaTipos.addAll(setTipos);  
	        request.setAttribute("tipos", listaTipos);// List<DTTipoRegistro>
	        Set<DTPatrocinio> setPatrocinios = edx.getPatrocinios();  // viene como Set
	        List<DTPatrocinio> listaPatrocinios = new ArrayList<>();
	        if (setPatrocinios != null) listaPatrocinios.addAll(setPatrocinios);

	        request.setAttribute("patrocinios", listaPatrocinios);  // List<DTPatrocinio>
	        //aca tuve que obtener las instituciones ya que sino al querer dar de alta a un patrocinio no tenia 
	        //posibles instituciones para seleccionar y por ende al darle de alta no se si es que no se daba de alta 
	        //y por ende no me aparecia al re llamar a la pagina
	        //uso el controlador de instituciones (y patrocinios) para pedir las instituciones posibles que patrocinen
	        var ctrlPat = Factory.getInstance().getControladorPatrocinioInstitucion();
	        request.setAttribute("instituciones", ctrlPat.obtenerInstituciones());

	        
	        String rol   = String.valueOf(session.getAttribute("rol"));
	        String nickname = String.valueOf(session.getAttribute("nickname"));

	        //flags para saber que tipo de usuario usuario tenemos
	        boolean esOrganizador  = "organizador".equalsIgnoreCase(rol);
	        boolean esAsistente    = "asistente".equalsIgnoreCase(rol);
	        boolean esVisitante    = "visitante".equalsIgnoreCase(rol);

	        //organizador de la edicion?
	        boolean listarRegistros = esOrganizador && nickname != null && nickname.equalsIgnoreCase(edx.getOrganizador());
	        boolean listarPatrocinios = esOrganizador ;
	        request.setAttribute("listarPatrocinios", listarPatrocinios);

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
	        
	        boolean mostrarRegistrar = esAsistente && miRegistro == null;
	        request.setAttribute("mostrarRegistrar", mostrarRegistrar);
	      
	        //  forward a la vista
	        request.getRequestDispatcher("/WEB-INF/ediciones/ediciones.jsp").forward(request, response);

	    } catch (Exception ex) {
	        log("Error en EdicionesServlet", ex);   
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
	      case "altaPatrocinio": {                           
	          darDeAltaPatrocinio(request, response);          
	          return;
	        }
	      case "registrarseEdicion": { 
	          registrarAsistente(request, response);    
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

	private void registrarAsistente(HttpServletRequest request, HttpServletResponse response)
		    throws Exception {

		  HttpSession session = request.getSession(false);
		  String nickname = (session == null) ? null : (String) session.getAttribute("nickname");

		  // vienen del modal
		  String nombreEdicion = request.getParameter("nombreEdicion");
		  String idTipoRegStr  = request.getParameter("idTipoRegistro");
		  String codigoPatro   = request.getParameter("codigoPatrocinio"); 

		  if (nickname == null || nickname.isBlank() || nombreEdicion == null || nombreEdicion.isBlank() || idTipoRegStr == null || idTipoRegStr.isBlank()) {
		    redirectError(request, response, nombreEdicion, "Datos incompletos para registrar");
		    return;
		  }

		  int idTipoRegistro;
		  try {
		    idTipoRegistro = Integer.parseInt(idTipoRegStr);
		  } catch (NumberFormatException nfe) {
		    redirectError(request, response, nombreEdicion, "El tipo de registro es inválido");
		    return;
		  }

		  ControladorEvento ctrl = Factory.getInstance().getControladorEventoImpl();
		  ControladorPatrocinioInstitucion ctrlPat = Factory.getInstance().getControladorPatrocinioInstitucion();

		  LocalDateTime fechaRegistro = LocalDateTime.now();

		  try {
		    if (codigoPatro != null && !codigoPatro.isBlank()) {
		      String code = codigoPatro.trim();

		      int idPatrocinio;
		      try {
		        idPatrocinio = ctrlPat.obtenerIdPatrocinioPorCodigoPromocional(code);
		      } catch (IllegalArgumentException iae) {
		        // que no de error si ingresan codigo de patrocinio falso
		        redirectError(request, response, nombreEdicion,
		            "Código de patrocinio inválido: " + iae.getMessage());
		        return;
		      }

		      //ver que codigo sea de esta edicion
		      DTPatrocinio dto = ctrlPat.ObtenerPatrocinioPorId(idPatrocinio);
		      if (dto == null || dto.getNombreEdicion() == null|| !dto.getNombreEdicion().equalsIgnoreCase(nombreEdicion)) {
		        redirectError(request, response, nombreEdicion,
		            "El código de patrocinio no corresponde a esta edición.");
		        return;
		      }

		      ctrl.AltaRegistroAEventoPatrocinado(
		          nickname, nombreEdicion, idTipoRegistro, fechaRegistro, java.math.BigDecimal.ZERO, idPatrocinio);

		    } else {
		      java.math.BigDecimal costo = ctrl.obtenerCostoTipoRegistro(idTipoRegistro);
		      ctrl.AltaRegistroAEvento(nickname, nombreEdicion, idTipoRegistro, fechaRegistro, costo);
		    }
		  } catch (excepciones.NoHayCuposTipoRegistroException |
		           excepciones.AsistenteYaEstaRegistradoException e) {
		    redirectError(request, response, nombreEdicion, e.getMessage());
		    return;
		  }

		  //redirigimos al GET porque ahora miRegistro != null y mostramos Detalles Registro
		  redirectOk(request, response, nombreEdicion, "Registro creado");
		}

	
	private void redirectError(HttpServletRequest req, HttpServletResponse resp, String nombreEdicion, String msg) throws IOException {
		String ed = (nombreEdicion == null) ? "" : encode(nombreEdicion);
		String em = (msg == null) ? "" : encode(msg);
		// openModal=1 para reabrir el modal al volver al GET
		resp.sendRedirect(req.getContextPath() + "/ediciones?ed=" + ed + "&err=" + em + "&openModal=1");
	}


	private void darDeAltaTipoRegistro(HttpServletRequest request, HttpServletResponse response)
	    throws Exception {

	  String nombreEdicion = request.getParameter("nombreEdicion");
	  String nombre        = request.getParameter("nombre");
	  String descripcion   = request.getParameter("descripcion");
	  String costoStr      = request.getParameter("costo");
	  String cupoStr       = request.getParameter("cupo");

	  if (isBlank(nombreEdicion, nombre, descripcion, costoStr, cupoStr)) {
	    redirectErrorTipo(request, response, nombreEdicion, "Todos los campos son obligatorios");
	    return;
	  }

	  java.math.BigDecimal costo;
	  int cupo;
	  try {
	    costo = new java.math.BigDecimal(costoStr.replace(",", "."));
	    cupo  = Integer.parseInt(cupoStr);
	  } catch (NumberFormatException nfe) {
	    redirectErrorTipo(request, response, nombreEdicion, "Formato de número inválido en costo o cupo");
	    return;
	  }

	  var ctrl = Factory.getInstance().getControladorEventoImpl();
	  try {
	    ctrl.AltaDeTipoDeRegistro(nombre, descripcion, costo, cupo, nombreEdicion);
	  } catch (excepciones.NombreTipoDeRegistroParaEdicionExistenteException e) {
	    redirectErrorTipo(request, response, nombreEdicion,
	        "Ya existe un tipo de registro con ese nombre para la edición");
	    return;
	  }

	  redirectOk(request, response, nombreEdicion, null);
	}
	
	private void darDeAltaPatrocinio(HttpServletRequest req, HttpServletResponse resp) throws Exception {
		  String nombreEdicion  = req.getParameter("nombreEdicion");
		  String institucionId  = req.getParameter("institucionId");
		  String idTipoRegistro = req.getParameter("idTipoRegistro");
		  String nivelStr       = req.getParameter("nivel");
		  String aporteStr      = req.getParameter("aporte");
		  String gratisStr      = req.getParameter("entradasGratis");
		  String codigo         = req.getParameter("codigo");

		 
		  if (isBlank(nombreEdicion, institucionId, idTipoRegistro, nivelStr, aporteStr, gratisStr, codigo)) {
		    redirectErrorPat(req, resp, nombreEdicion, "Todos los campos son obligatorios");
		    return;
		  }

		  java.math.BigDecimal aporte;
		  int idInst, idTipo, gratis;
		  try {
		    idInst  = Integer.parseInt(institucionId);
		    idTipo  = Integer.parseInt(idTipoRegistro); 
		    aporte  = new java.math.BigDecimal(aporteStr.replace(",", "."));
		    gratis  = Integer.parseInt(gratisStr);
		  } catch (NumberFormatException nfe) {
		    redirectErrorPat(req, resp, nombreEdicion, "Formato de número inválido");
		    return;
		  }

		  
		  NivelPatrocinio nivel;
		  try {
		    nivel = NivelPatrocinio.valueOf(nivelStr.toUpperCase(java.util.Locale.ROOT));
		  } catch (IllegalArgumentException iae) {
		    redirectErrorPat(req, resp, nombreEdicion, "Nivel de patrocinio inválido");
		    return;
		  }

		  // llamo aca al controlador para dps poder darle de alta
		  var ctrlPat = Factory.getInstance().getControladorPatrocinioInstitucion();

		  String nombreInstitucion = null;
		  java.util.List<DTInstitucion> instituciones = ctrlPat.obtenerInstituciones();
		  if (instituciones != null) {
		    for (DTInstitucion i : instituciones) {
		      if (i != null && i.getId() == idInst) { nombreInstitucion = i.getNombre(); break; }
		    }
		  }
		  if (nombreInstitucion == null) {
		    redirectErrorPat(req, resp, nombreEdicion, "Institución inexistente");
		    return;
		  }

		 
		  java.math.BigDecimal costoTipo = null;
		  java.util.List<DTTipoRegistro> tiposEd = ctrlPat.obtenerTiposRegistroPorEdicion(nombreEdicion);
		  if (tiposEd != null) {
		    for (DTTipoRegistro tr : tiposEd) {
		      if (tr != null && tr.getId() == idTipo) { costoTipo = tr.getCosto(); break; }
		    }
		  }
		  if (costoTipo == null) {
		    redirectErrorPat(req, resp, nombreEdicion, "Tipo de registro inexistente");
		    return;
		  }
		  java.math.BigDecimal totalGratis = costoTipo.multiply(new java.math.BigDecimal(gratis));
		  java.math.BigDecimal maxGratis   = aporte.multiply(new java.math.BigDecimal("0.20"));
		  if (totalGratis.compareTo(maxGratis) > 0) {
		    redirectErrorPat(req, resp, nombreEdicion,
		      "El valor de los cupos gratuitos (" + totalGratis + ") supera el 20% del aporte (" + maxGratis + ").");
		    return;
		  }
		  

		  try {
		    ctrlPat.AltaPatrocinio(nombreEdicion,idInst,nivel,aporte,idTipo, java.time.LocalDate.now(),gratis,codigo,nombreInstitucion);
		  } catch (excepciones.PatrocinioYaExiste e) {
		    redirectErrorPat(req, resp, nombreEdicion, "Ya existe un patrocinio de esa institucion para la edicion del evento.");
		    return;
		  } catch (excepciones.CostoExcedidoException e) {
		    redirectErrorPat(req, resp, nombreEdicion, "Costo excedido: " + e.getMessage());
		    return;
		  }
		  redirectOk(req, resp, nombreEdicion, null);
		}
//ESTAS SON FUNCIONES GENERALES QUE SUPER USE PARA REDIRECCIONAR A LAS PAGINAS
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
	
	//uso dos funciones separadas para redireccionar el error del tipo y del pat asi es facil diferenciar a 
	//que modal nos debe redireccionar
	private void redirectErrorTipo(HttpServletRequest req, HttpServletResponse resp,
            String nombreEdicion, String msg) throws IOException {
String ed = (nombreEdicion == null) ? "" : encode(nombreEdicion);
String em = (msg == null) ? "" : encode(msg);
resp.sendRedirect(req.getContextPath() + "/ediciones?ed=" + ed + "&errTR=" + em + "&openModalTR=1");
}

private void redirectErrorPat(HttpServletRequest req, HttpServletResponse resp,
           String nombreEdicion, String msg) throws IOException {
String ed = (nombreEdicion == null) ? "" : encode(nombreEdicion);
String em = (msg == null) ? "" : encode(msg);
resp.sendRedirect(req.getContextPath() + "/ediciones?ed=" + ed + "&errPat=" + em + "&openModalPat=1");
}

	private String encode(String s) {
	  return java.net.URLEncoder.encode(s, java.nio.charset.StandardCharsets.UTF_8);
	}
	
	private static String trim(String s) {
	    return (s == null) ? null : s.trim();
	}

}

