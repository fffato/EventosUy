package com.eventosuy.controllers;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLDecoder;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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
		// TODO Auto-generated method stub
		
		EventoPublisherService service = new EventoPublisherService();
	    EventoPublisher eventoPublisher = service.getEventoPublisherPort();
	    UsuarioPublisherService serviceU= new UsuarioPublisherService();
	    UsuarioPublisher usuarioPublisher =  serviceU.getUsuarioPublisherPort();
	    PatrocinioInstitucionPublisherService serviceP = new PatrocinioInstitucionPublisherService();
	    PatrocinioInstitucionPublisher patrocinioInstiPublisher = serviceP.getPatrocinioInstitucionPublisherPort();
	    
	    
		String nomEdicion = URLDecoder.decode(request.getParameter("ed"), "UTF-8");
//		nomEdicion = "Tecnología Punta del Este 2026"; // prueba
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

			// Fechas y cambie formato a 09/10/2025 00:00
			DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

			String fechaAlta = "";
			if (base != null && base.getFechaCreacion() != null) {
				fechaAlta = base.getFechaCreacion().format(formato);
			}
			request.setAttribute("fechaAlta", fechaAlta);

			String fechaInicio = "";
			if (edx != null && edx.getInicio() != null) {
				fechaInicio = edx.getInicio().format(formato);
			}
			request.setAttribute("inicio", fechaInicio);

			String fechaFin = "";
			if (edx != null && edx.getFin() != null) {
				fechaFin = edx.getFin().format(formato);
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

			
			DtParEventoArray events = eventoPublisher.obtenerEventos();
			List<DtParEvento> lista = events.getItem();
			Map<String, DtEvento> eventos = new HashMap<>();
			for (DtParEvento p : lista) {
			    eventos.put(p.getKey(), p.getEvento());  
			}
			
			DtEvento eventoReal = eventos.get(eve);
			request.setAttribute("imgEvento", eventoReal.getImg());

			Set<DtTipoRegistro> setTipos = (Set<DtTipoRegistro>) edx.getTiposRegistro(); 
			List<DtTipoRegistro> listaTipos = new ArrayList<>();
			if (setTipos != null)
				listaTipos.addAll(setTipos);
			request.setAttribute("tipos", listaTipos);// List<DTTipoRegistro>
			
			Set<DtPatrocinio> setPatrocinios = new HashSet<>(edx.getPatrocinios());
			List<DtPatrocinio> listaPatrocinios = new ArrayList<>();
			if (setPatrocinios != null)
				listaPatrocinios.addAll(setPatrocinios);

			request.setAttribute("patrocinios", listaPatrocinios); // List<DTPatrocinio>
			DtParTipoRegistroArray tiposreg = eventoPublisher.getTodosTipoRegistro();
			List<DtParTipoRegistro> listaregs = tiposreg.getItem();
			Map<Integer, DtTipoRegistro> tiposRegistro = new HashMap<>();
			for (DtParTipoRegistro p : listaregs) {
			    tiposRegistro.put(p.getKey(), p.getTipoRegistro());  
			}
			request.setAttribute("tiposRegistro", tiposRegistro);

			// aca tuve que obtener las instituciones ya que sino al querer dar de alta a un
			// patrocinio no tenia
			// posibles instituciones para seleccionar y por ende al darle de alta no se si
			// es que no se daba de alta
			// y por ende no me aparecia al re llamar a la pagina
			// uso el controlador de instituciones (y patrocinios) para pedir las
			// instituciones posibles que patrocinen
			
			DtInstitucionArray inst = patrocinioInstiPublisher.obtenerInstituciones();
			List<DtInstitucion> instituciones = inst.getItem();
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
			boolean edicionFinalizada = (edx.getFin() != null) && edx.getFin().isBefore(hoy);
			request.setAttribute("edicionFinalizada", edicionFinalizada);
			
			boolean mostrarRegistrar = esAsistente && miRegistro == null && !edicionFinalizada;
			request.setAttribute("mostrarRegistrar", mostrarRegistrar);
			
			List<String>categorias = (List<String>) eventoPublisher.getCategorias(); //chequear
			
			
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
				response.sendError(HttpServletResponse.SC_NOT_FOUND, "Acción POST no soportada: " + action);
				return;
			}
			}
		} catch (Exception ex) {
			log("Error en doPost(action=" + action + ")", ex);
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error procesando la acción");
		}
	}

	private void registrarAsistente(HttpServletRequest request, HttpServletResponse response) throws Exception {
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
		
		// agregado despues de la defensa para evitar registro si ya finalizo la edicion
	    ControladorEvento controladorEvento = Factory.getInstance().getControladorEventoImpl();
	    
	    DTEdicion edBase = controladorEvento.obtenerDTEdicion(nombreEdicion);
	    if (edBase == null) {
	        redirectError(request, response, nombreEdicion, "Edición inexistente.");
	        return;
	    }
	    java.time.LocalDateTime hoy = java.time.LocalDateTime.now();
	    if (edBase.getFin() != null && edBase.getFin().isBefore(hoy)) {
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

		ControladorEvento ctrl = Factory.getInstance().getControladorEventoImpl();
		ControladorPatrocinioInstitucion ctrlPatInst = Factory.getInstance().getControladorPatrocinioInstitucion();

		LocalDateTime fechaRegistro = LocalDateTime.now();

		try {
			if (codigoPatro != null && !codigoPatro.isBlank()) {
				String code = codigoPatro.trim().toUpperCase(Locale.ROOT);

				int idPatrocinio;
				try {
				    idPatrocinio = ctrlPatInst.obtenerIdPatrocinioPorCodigoPromocional(code);

				} catch (IllegalArgumentException iae) {
					// que no de error si ingresan codigo de patrocinio falso
					redirectError(request, response, nombreEdicion,
							"Código de patrocinio inválido: " + iae.getMessage());
					return;
				}

				// ver que codigo sea de esta edicion
				DTPatrocinio patrocinio = ctrlPatInst.obtenerPatrocinioPorId(idPatrocinio);
				if (patrocinio == null || patrocinio.getNombreEdicion() == null
						|| !patrocinio.getNombreEdicion().equalsIgnoreCase(nombreEdicion)) {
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
				var ctrlEv = Factory.getInstance().getControladorEventoImpl();
				DTEdicionExtendido edDatos = ctrlEv.obtenerDTExtendidoEdicion(nombreEdicion);

				int usados = 0;
				if (edDatos != null && edDatos.getRegistros() != null) {
				    for (DTRegistro r : edDatos.getRegistros()) {
				        if (r != null && r.getIdPatrocinio() == patrocinio.getId()) {
				            usados++;
				        }
				    }
				}
				int max = patrocinio.getMaxEntradasPatrocinadas(); // campo del DTO que marca el máximo

				if (usados >= max) {
				    redirectError(request, response, nombreEdicion,
				        "El patrocinio " + patrocinio.getCodigoPromocional() + " no tiene cupos disponibles.");
				    return;
				}
				
				if (!usuarioTrabajaEnInstitucionDelPatrocinio(nickname, patrocinio)) {
					redirectError(request, response, nombreEdicion, nickname  + " no esta asociado a la institucion patrocinadora");
					return;
				}

				ctrl.altaRegistroAEventoPatrocinado(nickname, nombreEdicion, idTipoRegistro, fechaRegistro, idPatrocinio);

			} else {
			    BigDecimal costo = ctrl.obtenerCostoTipoRegistro(idTipoRegistro);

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

			    ctrl.altaRegistroAEvento(nickname, nombreEdicion, idTipoRegistro, fechaRegistro, costo);
			}

			
		} catch (excepciones.NoHayCuposTipoRegistroException | excepciones.AsistenteYaEstaRegistradoException e) {
			redirectError(request, response, nombreEdicion, e.getMessage());
			return;
		}

		// redirigimos al GET porque ahora miRegistro != null y mostramos Detalles
		// Registro
		redirectOk(request, response, nombreEdicion, "Registro creado con éxito.");
	}

	private boolean usuarioTrabajaEnInstitucionDelPatrocinio(String nickname, DTPatrocinio patrocinio) {
		return ((DTAsistente) Factory.getInstance().getControladorUsuario().getUsuario(nickname))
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

		String nombreEdicion = request.getParameter("nombreEdicion");
		String nombre = request.getParameter("nombre");
		String descripcion = request.getParameter("descripcion");
		String costoStr = request.getParameter("costo");
		String cupoStr = request.getParameter("cupo");

		if (isBlank(nombreEdicion, nombre, descripcion, costoStr, cupoStr)) {
			redirectErrorTipo(request, response, nombreEdicion, "Todos los campos son obligatorios");
			return;
		}

		java.math.BigDecimal costo;
		int cupo;
		try {
			costo = new java.math.BigDecimal(costoStr.replace(",", "."));
			cupo = Integer.parseInt(cupoStr);
		} catch (NumberFormatException nfe) {
			redirectErrorTipo(request, response, nombreEdicion, "Formato de número inválido en costo o cupo");
			return;
		}

		var ctrl = Factory.getInstance().getControladorEventoImpl();
		try {
			ctrl.altaDeTipoDeRegistro(nombre, descripcion, costo, cupo, nombreEdicion);
		} catch (excepciones.NombreTipoDeRegistroParaEdicionExistenteException e) {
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

		// llamo aca al controlador para dps poder darle de alta
		var ctrlPat = Factory.getInstance().getControladorPatrocinioInstitucion();

		String nombreInstitucion = null;
		List<DTInstitucion> instituciones = ctrlPat.obtenerInstituciones();
		if (instituciones != null) {
			for (DTInstitucion i : instituciones) {
				if (i != null && i.getId() == idInst) {
					nombreInstitucion = i.getNombre();
					break;
				}
			}
		}
		if (nombreInstitucion == null) {
			redirectErrorPat(req, resp, nombreEdicion, "Institución inexistente");
			return;
		}

		BigDecimal costoTipo = null;
		List<DTTipoRegistro> tiposEd = ctrlPat.obtenerTiposRegistroPorEdicion(nombreEdicion);
		if (tiposEd != null) {
			for (DTTipoRegistro tr : tiposEd) {
				if (tr != null && tr.getId() == idTipo) {
					costoTipo = tr.getCosto();
					break;
				}
			}
		}
		
		if (costoTipo == null) {
			redirectErrorPat(req, resp, nombreEdicion, "Tipo de registro inexistente");
			return;
		}
		BigDecimal totalGratis = costoTipo.multiply(new BigDecimal(gratis));
		BigDecimal maxGratis = aporte.multiply(new BigDecimal("0.20"));
		if (totalGratis.compareTo(maxGratis) > 0) {
			redirectErrorPat(req, resp, nombreEdicion, "El valor de los cupos gratuitos (" + totalGratis
					+ ") supera el 20% del aporte (" + maxGratis + ").");
			return;
		}

		try {
			ctrlPat.altaPatrocinio(nombreEdicion, idInst, nivel, aporte, idTipo, java.time.LocalDate.now(), gratis,
					codigo, nombreInstitucion);
		} catch (excepciones.PatrocinioYaExiste e) {
			redirectErrorPat(req, resp, nombreEdicion,
					"Ya existe un patrocinio de esa institucion para la edicion del evento.");
			return;
		} catch (excepciones.CostoExcedidoException e) {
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

	private static String trim(String s) {
		return (s == null) ? null : s.trim();
	}

}
