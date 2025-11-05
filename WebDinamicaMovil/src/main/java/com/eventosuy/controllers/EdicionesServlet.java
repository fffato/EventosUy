package com.eventosuy.controllers;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLDecoder;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import publisher.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


/**
 * Servlet implementation class EdicionesServlet
 */
@WebServlet("/ediciones")
public class EdicionesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private EventoPublisherService service = new EventoPublisherService();
    private EventoPublisher eventoPublisher = service.getEventoPublisherPort();
    private UsuarioPublisherService serviceU= new UsuarioPublisherService();
    private UsuarioPublisher usuarioPublisher =  serviceU.getUsuarioPublisherPort();
    private PatrocinioInstitucionPublisherService serviceP = new PatrocinioInstitucionPublisherService();
    private PatrocinioInstitucionPublisher patrocinioInstiPublisher = serviceP.getPatrocinioInstitucionPublisherPort();
	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public EdicionesServlet() {
		super();
		
	    
		// TODO Auto-generated constructor stub
//		
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	@SuppressWarnings("unchecked")
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		EventoPublisherService service = new EventoPublisherService();
	    EventoPublisher eventoPublisher = service.getEventoPublisherPort();
	    UsuarioPublisherService serviceU= new UsuarioPublisherService();
	    UsuarioPublisher usuarioPublisher =  serviceU.getUsuarioPublisherPort();
	    PatrocinioInstitucionPublisherService serviceP = new PatrocinioInstitucionPublisherService();
	    PatrocinioInstitucionPublisher patrocinioInstiPublisher = serviceP.getPatrocinioInstitucionPublisherPort();
	    
		String nomEdicion = URLDecoder.decode(request.getParameter("ed"), "UTF-8");
		if (nomEdicion == null || nomEdicion.isBlank()) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta el parámetro 'ed'");
			return;
		}

		HttpSession session = request.getSession();

		try {
			DtEdicionExtendido edx = eventoPublisher.obtenerDTExtendidoEdicion(nomEdicion);

			DtEdicion base = eventoPublisher.obtenerDTEdicion(nomEdicion);
			String eve = eventoPublisher.obtenerNombreEventoDeEdicion(nomEdicion);

			if (edx == null) {
				response.sendError(HttpServletResponse.SC_NOT_FOUND, "Edición no encontrada");
				return;
			}
		

			String fechaAlta = "";
			if (base != null && base.getFechaCreacion() != null) {
				fechaAlta = base.getFechaCreacion().toString();
			}
			request.setAttribute("fechaAlta", fechaAlta);

			String fechaInicio = "";
			if (edx != null && edx.getInicio() != null) {
				fechaInicio = edx.getInicio().toString();
			}
			request.setAttribute("inicio", fechaInicio);

			String fechaFin = "";
			if (edx != null && edx.getFin() != null) {
				fechaFin = edx.getFin().toString();
			}
			request.setAttribute("fin", fechaFin);

			// atributos del DTEdicion, DTEdicionExtentido y DTEvento directos
			request.setAttribute("nombre", edx.getNombre());
			request.setAttribute("sigla", edx.getSigla());
			request.setAttribute("ciudad", edx.getCiudad());
			request.setAttribute("pais", edx.getPais());
			request.setAttribute("estado", edx.getEstado());
			request.setAttribute("organizador", edx.getNomorganizador());
			request.setAttribute("imgEdicion", base.getImg());
			request.setAttribute("evento", eve);
			request.setAttribute("urlVideo",base.getUrlVideo());

			// imagen del organizador
			String nombreOrganizador = edx.getNomorganizador();
			
			DtUsuario organizador = usuarioPublisher.leer(nombreOrganizador);
			
			request.setAttribute("imgOrganizador", organizador.getImg());
			
			List<DtEvento> lista = eventoPublisher.obtenerEventos().getItem();
			Map<String, DtEvento> eventos = new HashMap<>();
			for (DtEvento p : lista) 
			    eventos.put(p.getNombre(), p);  
			DtEvento eventoReal = eventos.get(eve);
			request.setAttribute("imgEvento", eventoReal.getImg());
			 
			List<DtTipoRegistro> listaTipos = edx.getTiposRegistro(); 
			
			request.setAttribute("tipos", listaTipos);// List<DTTipoRegistro>
			
			List<DtPatrocinio> listaPatrocinios = edx.getPatrocinios();
			
			request.setAttribute("patrocinios", listaPatrocinios); // List<DTPatrocinio>
			
			
			List<DtTipoRegistro> listaregs = eventoPublisher.getTodosTipoRegistro().getItem();
			Map<Integer, DtTipoRegistro> tiposRegistro = new HashMap<>();
			
			for (DtTipoRegistro p : listaregs) 
			    tiposRegistro.put(p.getId(), p);  

			request.setAttribute("tiposRegistro", tiposRegistro);

			// aca tuve que obtener las instituciones ya que sino al querer dar de alta a un
			// patrocinio no tenia
			// posibles instituciones para seleccionar y por ende al darle de alta no se si
			// es que no se daba de alta
			// y por ende no me aparecia al re llamar a la pagina
			// uso el controlador de instituciones (y patrocinios) para pedir las
			// instituciones posibles que patrocinen
		
			List<DtInstitucion> instituciones = patrocinioInstiPublisher.obtenerInstituciones().getItem();

			request.setAttribute("instituciones", instituciones);

			String rol = String.valueOf(session.getAttribute("rol"));
			String nickname = String.valueOf(session.getAttribute("nickname"));

			// flags para saber que tipo de usuario usuario tenemos
			boolean esOrganizador = "organizador".equalsIgnoreCase(rol);
			boolean esAsistente = "asistente".equalsIgnoreCase(rol);
			boolean esVisitante = "visitante".equalsIgnoreCase(rol);

			// organizador de la edicion?
			boolean listarRegistros = esOrganizador && nickname != null
					&& nickname.equalsIgnoreCase(edx.getNomorganizador());
			boolean listarPatrocinios = esOrganizador;
			request.setAttribute("listarPatrocinios", listarPatrocinios);

			// asistente registrado en la edicion?
			DtRegistro miRegistro = null;
			if (esAsistente && edx.getRegistros() != null) {
				for (DtRegistro r : edx.getRegistros()) {
					String nick = r.getNicknameAsistente();
					if (nickname != null && nickname.equalsIgnoreCase(nick)) {
						miRegistro = r;
						break;
					}
				}
			}

			request.setAttribute("listarRegistros", listarRegistros);
			
			List<DtRegistro> registros = edx.getRegistros();
			
			request.setAttribute("registros", registros);

			request.setAttribute("detallarRegistro", miRegistro != null);
			request.setAttribute("miRegistro", miRegistro);

			//arreglos despues de la defensa: no permitir registros si la edicion finalizo
			LocalDateTime hoy = LocalDateTime.now();
			LocalDateTime fined = null;
			try {
				 fined = LocalDateTime.parse(edx.getFin());
			} catch (DateTimeParseException exe) {
				response.sendError(HttpServletResponse.SC_NOT_FOUND, "La fecha no tiene el formato adecuado");
				return;
			}
			boolean edicionFinalizada = (edx.getFin() != null) && fined.isBefore(hoy);
			request.setAttribute("edicionFinalizada", edicionFinalizada);
			
			boolean mostrarRegistrar = esAsistente && miRegistro == null && !edicionFinalizada;
			request.setAttribute("mostrarRegistrar", mostrarRegistrar);

			request.getRequestDispatcher("/WEB-INF/ediciones/ediciones.jsp").forward(request, response);

		} catch (Exception ex) {
			log("Error en EdicionesServlet", ex);
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error consultando la edición");
		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		

	}


	
}
