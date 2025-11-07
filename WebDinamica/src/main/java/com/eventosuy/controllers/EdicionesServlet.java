package com.eventosuy.controllers;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.stream.Collectors;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.WebServiceException;
import publisher.AsistenteYaEstaRegistradoException_Exception;
import publisher.CostoExcedidoException_Exception;
import publisher.DtEdicion;
import publisher.DtEdicionExtendido;
import publisher.DtEvento;
import publisher.DtInstitucion;
import publisher.DtPatrocinio;
import publisher.DtRegistro;
import publisher.DtTipoRegistro;
import publisher.DtUsuario;
import publisher.EventoPublisher;
import publisher.EventoPublisherService;
import publisher.NivelPatrocinio;
import publisher.NoHayCuposTipoRegistroException_Exception;
import publisher.NombreTipoDeRegistroParaEdicionExistenteException_Exception;
import publisher.PatrocinioInstitucionPublisher;
import publisher.PatrocinioInstitucionPublisherService;
import publisher.PatrocinioYaExiste_Exception;
import publisher.UsuarioPublisher;
import publisher.UsuarioPublisherService;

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
//		CargadorDatosPrueba datos = new CargadorDatosPrueba("datos-prueba-tarea2p2-csv-v1_1/2025", true);
//		datos.cargarTareaUnoEntregaTres();
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String nomEdicion = URLDecoder.decode(request.getParameter("ed"), "UTF-8");
		if (nomEdicion == null || nomEdicion.isBlank()) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta el parámetro 'ed'");
			return;
		}
		

		HttpSession session = request.getSession();

		try {
		    EventoPublisherService service = new EventoPublisherService();
		    EventoPublisher eventoPublisher = service.getEventoPublisherPort();

			DtEdicionExtendido edicionExtendido = eventoPublisher
					.obtenerDTExtendidoEdicion(nomEdicion);

			DtEdicion edicion = eventoPublisher.obtenerDTEdicion(nomEdicion);
			String nombreEvento = eventoPublisher.obtenerNombreEventoDeEdicion(nomEdicion);

			if (edicionExtendido == null) {
				response.sendError(HttpServletResponse.SC_NOT_FOUND, "Edición no encontrada");
				return;
			}

			// Fechas y cambie formato a 09/10/2025 00:00
			DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

			String fechaAlta = "";
			if (edicion != null && edicion.getFechaCreacion() != null) {
				LocalDateTime fechaCreacion = LocalDateTime.parse(edicion.getFechaCreacion());
				fechaAlta = fechaCreacion.format(formato);
			}
			request.setAttribute("fechaAlta", fechaAlta);

			String fechaInicio = "";
			if (edicionExtendido != null && edicionExtendido.getInicio() != null) {
				LocalDateTime inicio = LocalDateTime.parse(edicionExtendido.getInicio());
				fechaInicio = inicio.format(formato);
			}
			request.setAttribute("inicio", fechaInicio);

			String fechaFin = "";
			if (edicionExtendido != null && edicionExtendido.getFin() != null) {
				LocalDateTime fin = LocalDateTime.parse(edicionExtendido.getFin());
				fechaFin = fin.format(formato);
			}
			request.setAttribute("fin", fechaFin);

			// atributos del DTEdicion, DTEdicionExtentido y DTEvento directos
			request.setAttribute("nombre", edicionExtendido.getNombre());
			request.setAttribute("sigla", edicionExtendido.getSigla());
			request.setAttribute("ciudad", edicionExtendido.getCiudad());
			request.setAttribute("pais", edicionExtendido.getPais());
			request.setAttribute("estado", edicionExtendido.getEstado());
			request.setAttribute("organizador", edicionExtendido.getNomorganizador());
			request.setAttribute("imgEdicion", edicion.getImg());
			request.setAttribute("evento", nombreEvento);
			request.setAttribute("urlVideo", edicion.getUrlVideo());
			
			UsuarioPublisherService usuarioService = new UsuarioPublisherService();
			UsuarioPublisher usuarioPublisher = usuarioService.getUsuarioPublisherPort();

			// imagen del organizador
			String nombreOrganizador = edicionExtendido.getNomorganizador();
			DtUsuario organizador = usuarioPublisher.getUsuario(nombreOrganizador);
			request.setAttribute("imgOrganizador", organizador.getImg());

			List<DtEvento> eventos = eventoPublisher.obtenerEventos().getItem();
			DtEvento eventoReal = eventos.stream()
					                     .filter(e -> e.getNombre().equals(nombreEvento))
					                     .findFirst()
					                     .get();
			
			eventoPublisher.agregarVisita(nombreEvento);
			request.setAttribute("imgEvento", eventoReal.getImg());

			List<DtTipoRegistro> tiposRegistro = edicionExtendido.getTiposRegistro();
			request.setAttribute("tipos", tiposRegistro);
			
			List<DtPatrocinio> patrocinios = edicionExtendido.getPatrocinios();
			request.setAttribute("patrocinios", patrocinios);

			List<DtTipoRegistro> todosTiposRegistros = eventoPublisher.getTodosTipoRegistro().getItem();
			Map<Integer, DtTipoRegistro> mapTiposRegistro = 
					todosTiposRegistros.stream()
                                  .collect(Collectors.toMap(
                                		  	DtTipoRegistro::getId, 
                                		  	Function.identity())
                                		  );
			
			request.setAttribute("tiposRegistro", mapTiposRegistro);

			// aca tuve que obtener las instituciones ya que sino al querer dar de alta a un
			// patrocinio no tenia
			// posibles instituciones para seleccionar y por ende al darle de alta no se si
			// es que no se daba de alta
			// y por ende no me aparecia al re llamar a la pagina
			// uso el controlador de instituciones (y patrocinios) para pedir las
			// instituciones posibles que patrocinen
			PatrocinioInstitucionPublisherService patInstService = new PatrocinioInstitucionPublisherService();
			PatrocinioInstitucionPublisher patInstPublisher = patInstService.getPatrocinioInstitucionPublisherPort();
			request.setAttribute("instituciones", patInstPublisher.obtenerInstituciones());

			String rol = String.valueOf(session.getAttribute("rol"));
			String nickname = String.valueOf(session.getAttribute("nickname"));

			// flags para saber que tipo de usuario usuario tenemos
			boolean esOrganizador = "organizador".equalsIgnoreCase(rol);
			boolean esAsistente = "asistente".equalsIgnoreCase(rol);

			// organizador de la edicion?
			boolean listarRegistros = esOrganizador && nickname != null
					&& nickname.equalsIgnoreCase(edicionExtendido.getNomorganizador());
			boolean listarPatrocinios = esOrganizador;
			request.setAttribute("listarPatrocinios", listarPatrocinios);

			// asistente registrado en la edicion?
			DtRegistro miRegistro = null;
			if (esAsistente && edicionExtendido.getRegistros() != null) {
				for (DtRegistro r : edicionExtendido.getRegistros()) {
					String nick = r.getNicknameAsistente();
					if (nickname != null && nickname.equalsIgnoreCase(nick)) {
						miRegistro = r;
						break;
					}
				}
			}

			request.setAttribute("listarRegistros", listarRegistros);
			List<DtRegistro> registros = edicionExtendido.getRegistros();
			request.setAttribute("registros", registros);

			request.setAttribute("detallarRegistro", miRegistro != null);
			request.setAttribute("miRegistro", miRegistro);

			//arreglos despues de la defensa: no permitir registros si la edicion finalizo
			LocalDateTime hoy = LocalDateTime.now();
			LocalDateTime fin2 = LocalDateTime.parse(edicionExtendido.getFin());
			boolean edicionFinalizada = (fin2 != null) && fin2.isBefore(hoy);
			request.setAttribute("edicionFinalizada", edicionFinalizada);
			
			boolean mostrarRegistrar = esAsistente && miRegistro == null && !edicionFinalizada;
			request.setAttribute("mostrarRegistrar", mostrarRegistrar);
			List<String> categorias = eventoPublisher.getCategorias().getItem();
			request.setAttribute("categorias", categorias);
			// forward a la vista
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
		request.setCharacterEncoding("UTF-8");

		String action = request.getParameter("action");
		if (action == null || action.isBlank()) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta 'action'");
			return;
		}
		
		EventoPublisherService eventoPublisherService = new EventoPublisherService();
		EventoPublisher eventoPublisher = eventoPublisherService.getEventoPublisherPort();
		
		PatrocinioInstitucionPublisherService patInstPublisherService = new PatrocinioInstitucionPublisherService();
		PatrocinioInstitucionPublisher patInstPublisher = patInstPublisherService.getPatrocinioInstitucionPublisherPort();
		
		UsuarioPublisherService usuarioPublisherService = new UsuarioPublisherService();
		UsuarioPublisher usuarioPublisher = usuarioPublisherService.getUsuarioPublisherPort();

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
				registrarAsistente(
						request, 
						response, 
						eventoPublisher, 
						patInstPublisher, 
						usuarioPublisher
				);
				return;
			}
			case "archivarEdicion":{
				archivarEdicion(
						request, 
						response, 
						request.getParameter("edicionNombre"), 
						eventoPublisher
				);
				return;
			}
			default: {
				response.sendError(HttpServletResponse.SC_NOT_FOUND, "Acción POST no soportada: " + action);
				return;
			}
			}
		} catch (Exception ex) {
			log("Error en doPost(action=" + action + ")", ex);
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error procesando la acción");
		}
	}

	private void registrarAsistente(
			HttpServletRequest request, 
			HttpServletResponse response,
			EventoPublisher eventoPublisher,
			PatrocinioInstitucionPublisher patInstPublisher,
			UsuarioPublisher usuarioPublisher)
			throws Exception 
	{
		HttpSession session = request.getSession(false);
		String nickname = (session == null) ? null : (String) session.getAttribute("nickname");

		// vienen del modal
		String nombreEdicion = request.getParameter("nombreEdicion");
		String idTipoRegStr = request.getParameter("idTipoRegistro");
		String codigoPatro = request.getParameter("codigoPatrocinio");

		if (!validarRegistrarAsistente(nickname, nombreEdicion, idTipoRegStr)) {
			redirectError(request, response, nombreEdicion, "Datos incompletos para registrar");
			return;
		}
		
	    DtEdicion edicion = eventoPublisher.obtenerDTEdicion(nombreEdicion);
	    
	    if (edicion == null) {
	        redirectError(request, response, nombreEdicion, "Edición inexistente.");
	        return;
	    }
	    
	    LocalDateTime finEdicion = null;
	    try {
	    	finEdicion = LocalDateTime.parse(edicion.getFin());
	    } catch (DateTimeParseException e) {
	    	redirectError(
	    			request, 
	    			response, 
	    			nombreEdicion, 
	    			"Error parseando fecha de fin de la edicion."
	    	);
			return;
	    }
	    
	    if (finEdicion.isBefore(LocalDateTime.now())) {
	        redirectError(request, response, nombreEdicion, "La edición ya finalizó: no se pueden crear registros.");
	        return;
	    }

		int idTipoRegistro;
		try {
			idTipoRegistro = Integer.parseInt(idTipoRegStr);
		} catch (NumberFormatException nfe) {
			redirectError(request, response, nombreEdicion, "El tipo de registro es inválido");
			return;
		}

		LocalDateTime fechaRegistro = LocalDateTime.now();

		try {
			boolean esRegistroPatrocinado = codigoPatro != null && !codigoPatro.isBlank();
			if (esRegistroPatrocinado) {
				String code = codigoPatro.trim().toUpperCase(Locale.ROOT);

				int idPatrocinio;
				try {
				    idPatrocinio = patInstPublisher.obtenerIdPatrocinioPorCodigoPromocional(code);
				} catch (WebServiceException wse) {
				    redirectError(
				        request,
				        response,
				        nombreEdicion,
				        "Código de patrocinio inválido o inexistente."
				    );
				    return;
				
				} catch (IllegalArgumentException iae) {
					redirectError(
							request, 
							response, 
							nombreEdicion,
							"Código de patrocinio inválido: " + 
							    iae.getMessage()
					);
					return;
				}

				// ver que codigo sea de esta edicion
				DtPatrocinio patrocinio = patInstPublisher.obtenerPatrocinioPorId(idPatrocinio);
				
				if (patrocinio == null || 
					patrocinio.getNombreEdicion() == null || 
					!patrocinio.getNombreEdicion()
					           .equalsIgnoreCase(nombreEdicion)) 
				{
					redirectError(request, response, nombreEdicion,
							"El código de patrocinio no corresponde a esta edición.");
					return;
				}
				
				// ver que el patrocinio corresponda al TIPO elegido
				if (patrocinio.getIdTipoRegistro() != idTipoRegistro) {
				    redirectError(request, response, nombreEdicion,
				        "El código de patrocinio no corresponde al tipo de registro seleccionado.");
				    return;
				}
				
				// validar CUPOS del patrocinio en esta edición 
				DtEdicionExtendido edicionExtendido = 
						eventoPublisher.obtenerDTExtendidoEdicion(nombreEdicion);
				
				if (edicionExtendido == null) {
					redirectError(
							request, 
							response, 
							nombreEdicion,
					        "No existe la edicion " + nombreEdicion
					);
					return;
				}

				int usados = (int) 
						edicionExtendido.getRegistros()
					                    .stream()
					                    .filter(r -> r.getIdPatrocinio() == patrocinio.getId())
					                    .count();
			    
				if (usados == patrocinio.getMaxEntradasPatrocinadas()) {
				    redirectError(request, response, nombreEdicion,
				        "El patrocinio " + patrocinio.getCodigoPromocional() + " no tiene cupos disponibles.");
				    return;
				}
				
				if (!usuarioTrabajaEnInstitucionDelPatrocinio(nickname, patrocinio, usuarioPublisher)) {
					redirectError(request, response, nombreEdicion, nickname  + " no esta asociado a la institucion patrocinadora");
					return;
				}

				eventoPublisher.altaRegistroAEventoPatrocinado(
						nickname, 
						nombreEdicion, 
						idTipoRegistro, 
						fechaRegistro.toString(), 
						idPatrocinio
				);
			} else {
			    BigDecimal costo = eventoPublisher.obtenerCostoTipoRegistro(idTipoRegistro);

			    if (costo == null) {
			        redirectError(request, response, nombreEdicion,
			            "No se pudo obtener el costo del tipo de registro.");
			        return;
			    }
			    
			    if (costo.signum() < 0) {
			        redirectError(request, response, nombreEdicion,
			            "El costo del tipo de registro es inválido.");
			        return;
			    }

			    eventoPublisher.altaRegistroAEvento(
			    		nickname, 
			    		nombreEdicion, 
			    		idTipoRegistro, 
			    		fechaRegistro.toString(), 
			    		costo
			    );
			}
		} catch (NoHayCuposTipoRegistroException_Exception | 
				 AsistenteYaEstaRegistradoException_Exception e) 
		{
			redirectError(request, response, nombreEdicion, e.getMessage());
			return;
		}

		// redirigimos al GET porque ahora miRegistro != null y mostramos Detalles
		// Registro
		redirectOk(request, response, nombreEdicion, "Registro creado con éxito.");
	}

	private boolean usuarioTrabajaEnInstitucionDelPatrocinio(
			String nickname, 
			DtPatrocinio patrocinio,
			UsuarioPublisher usuarioPublisher) 
	{
		return usuarioPublisher.getAsistente(nickname)
				               .getIdInstitucion() == patrocinio.getIdInstitucion();
	}

	private boolean validarRegistrarAsistente(String nickname, String nombreEdicion, String idTipoRegStr) {
		return nickname != null && !nickname.isBlank() && nombreEdicion != null && !nombreEdicion.isBlank()
				&& idTipoRegStr != null && !idTipoRegStr.isBlank();
	}

	private void redirectError(HttpServletRequest req, HttpServletResponse resp, String nombreEdicion, String msg)
			throws IOException {
		String ed = (nombreEdicion == null) ? "" : encode(nombreEdicion);
		String em = (msg == null) ? "" : encode(msg);
		// openModal=1 para reabrir el modal al volver al GET
		resp.sendRedirect(req.getContextPath() + "/ediciones?ed=" + ed + "&err=" + em + "&openModal=1");
	}

	private void darDeAltaTipoRegistro(HttpServletRequest request, HttpServletResponse response) throws Exception {
		EventoPublisherService eventoPublisherService = new EventoPublisherService();
		EventoPublisher ctrl = eventoPublisherService.getEventoPublisherPort();
		
		String nombreEdicion = request.getParameter("nombreEdicion");
		String nombre = request.getParameter("nombre");
		String descripcion = request.getParameter("descripcion");
		String costoStr = request.getParameter("costo");
		String cupoStr = request.getParameter("cupo");

		if (isBlank(nombreEdicion, nombre, descripcion, costoStr, cupoStr)) {
			redirectErrorTipo(request, response, nombreEdicion, "Todos los campos son obligatorios");
			return;
		}

		BigDecimal costo;
		int cupo;
		try {
			costo = new BigDecimal(costoStr.replace(",", "."));
			cupo = Integer.parseInt(cupoStr);
		} catch (NumberFormatException nfe) {
			redirectErrorTipo(request, response, nombreEdicion, "Formato de número inválido en costo o cupo");
			return;
		}

		
		try {
			ctrl.altaDeTipoDeRegistro(nombre, descripcion, costo, cupo, nombreEdicion);
		} catch (NombreTipoDeRegistroParaEdicionExistenteException_Exception e) {
			redirectErrorTipo(request, response, nombreEdicion,
					"Ya existe un tipo de registro con ese nombre para la edición");
			return;
		}

		redirectOk(request, response, nombreEdicion, "Tipo de registro creado con éxito.");
	}

	private void darDeAltaPatrocinio(HttpServletRequest req, HttpServletResponse resp) throws Exception {
		String nombreEdicion = req.getParameter("nombreEdicion");
		String institucionId = req.getParameter("institucionId");
		String idTipoRegistro = req.getParameter("idTipoRegistro");
		String nivelStr = req.getParameter("nivel");
		String aporteStr = req.getParameter("aporte");
		String gratisStr = req.getParameter("entradasGratis");
		String codigo = req.getParameter("codigo");

		if (isBlank(nombreEdicion, institucionId, idTipoRegistro, nivelStr, aporteStr, gratisStr, codigo)) {
			redirectErrorPat(req, resp, nombreEdicion, "Todos los campos son obligatorios");
			return;
		}

		BigDecimal aporte;
		int idInst, idTipo, gratis;
		try {
			idInst = Integer.parseInt(institucionId);
			idTipo = Integer.parseInt(idTipoRegistro);
			aporte = new BigDecimal(aporteStr.replace(",", "."));
			gratis = Integer.parseInt(gratisStr);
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

		PatrocinioInstitucionPublisherService patInstPublisherService = 
				new PatrocinioInstitucionPublisherService();
		PatrocinioInstitucionPublisher patInstPublisher = 
				patInstPublisherService.getPatrocinioInstitucionPublisherPort();

		List<DtInstitucion> instituciones = patInstPublisher.obtenerInstituciones().getItem();
		String nombreInstitucion = null;
		try {
			nombreInstitucion = 
					instituciones.stream()
	 				             .filter(i -> i.getId() == idInst)
	 				             .findFirst()
	 				             .get()
	 				             .getNombre();
		} catch (NoSuchElementException e) {
			redirectErrorPat(req, resp, nombreEdicion, "Institución inexistente");
			return;
		}

		List<DtTipoRegistro> tiposEd = 
				patInstPublisher.obtenerTiposRegistroPorEdicion(nombreEdicion)
				                .getItem();
		
		BigDecimal costoTipo = null;
		try {
			costoTipo = 
					tiposEd.stream()
					       .filter(tr -> tr.getId() == idTipo)
					       .findFirst()
					       .get()
					       .getCosto();
		} catch (NoSuchElementException e) {
			redirectErrorPat(req, resp, nombreEdicion, "Tipo de registro inexistente");
			return;
		}
		
		BigDecimal totalGratis = costoTipo.multiply(new BigDecimal(gratis));
		BigDecimal maxGratis = aporte.multiply(new BigDecimal("0.20"));
		if (totalGratis.compareTo(maxGratis) > 0) {
			redirectErrorPat(
					req, 
					resp, 
					nombreEdicion, 
					"El valor de los cupos gratuitos (" + 
							totalGratis + ") supera el 20% del aporte (" + 
							maxGratis + ")."
			);
			return;
		}

		try {
			patInstPublisher.altaPatrocinio(
					nombreEdicion, 
					idInst, 
					nivel, 
					aporte, 
					idTipo, 
					LocalDate.now().toString(), 
					gratis,
					codigo, 
					nombreInstitucion
			);
		} catch (PatrocinioYaExiste_Exception e) {
			redirectErrorPat(req, resp, nombreEdicion,
					"Ya existe un patrocinio de esa institucion para la edicion del evento.");
			return;
		} catch (CostoExcedidoException_Exception e) {
			redirectErrorPat(req, resp, nombreEdicion, "Costo excedido: " + e.getMessage());
			return;
		} catch (IllegalArgumentException e) {
			redirectErrorPat(req, resp, nombreEdicion, e.getMessage());
			return;
		}
		redirectOk(req, resp, nombreEdicion, "Patrocinio creado con éxito.");
	}

//ESTAS SON FUNCIONES GENERALES QUE SUPER USE PARA REDIRECCIONAR A LAS PAGINAS
	private boolean isBlank(String... xs) {
		for (String s : xs)
			if (s == null || s.isBlank())
				return true;
		return false;
	}

	private void redirectOk(HttpServletRequest req, HttpServletResponse resp, String nombreEdicion, String msg)
			throws IOException {
		String ed = (nombreEdicion == null) ? "" : encode(nombreEdicion);
		String qs = (msg == null || msg.isBlank()) ? "ok=1" : "ok=1&msg=" + encode(msg);
		resp.sendRedirect(req.getContextPath() + "/ediciones?ed=" + ed + "&" + qs);
	}

	// uso dos funciones separadas para redireccionar el error del tipo y del pat
	// asi es facil diferenciar a
	// que modal nos debe redireccionar
	private void redirectErrorTipo(HttpServletRequest req, HttpServletResponse resp, String nombreEdicion, String msg)
			throws IOException {
		String ed = (nombreEdicion == null) ? "" : encode(nombreEdicion);
		String em = (msg == null) ? "" : encode(msg);
		resp.sendRedirect(req.getContextPath() + "/ediciones?ed=" + ed + "&errTR=" + em + "&openModalTR=1");
	}

	private void redirectErrorPat(HttpServletRequest req, HttpServletResponse resp, String nombreEdicion, String msg)
			throws IOException {
		String ed = (nombreEdicion == null) ? "" : encode(nombreEdicion);
		String em = (msg == null) ? "" : encode(msg);
		resp.sendRedirect(req.getContextPath() + "/ediciones?ed=" + ed + "&errPat=" + em + "&openModalPat=1");
	}

	private String encode(String s) {
		return java.net.URLEncoder.encode(s, java.nio.charset.StandardCharsets.UTF_8);
	}

	private void archivarEdicion(
			HttpServletRequest request, 
			HttpServletResponse response,
			String nombreEdicion,
			EventoPublisher eventoPublisher) 
			throws IOException 
	{
	    if (nombreEdicion == null || nombreEdicion.isEmpty()) {
	        response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta el parámetro 'edicionNombre'");
	        return;
	    }
	    
	    String mensajeExito = "Edición archivada correctamente";
	    
	    String mensajeExitoEncoded = URLEncoder.encode(
								    		mensajeExito, 
								    		StandardCharsets.UTF_8
								     );
	    
        String nombreEdicionEncoded = URLEncoder.encode(
											nombreEdicion, 
											StandardCharsets.UTF_8
									  );
		try {
        	eventoPublisher.archivarEdicion(nombreEdicion);
			response.sendRedirect(
            		request.getContextPath() + "/ediciones?ed=" + 
    				nombreEdicionEncoded + "&ok=1&msg=" + mensajeExitoEncoded
            );
        } catch (IllegalArgumentException e) {
            response.sendRedirect(
            		request.getContextPath() + "/ediciones?ed=" + 
            		nombreEdicionEncoded + "&err=" + 
            		URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8)
            );
        }
	}
}
