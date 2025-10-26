package com.eventosuy.controllers;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import datatypes.DTEdicion;
import datatypes.DTEvento;
import datatypes.EstadoEdicion;
import excepciones.NombreEdicionYaExiste;
import excepciones.NombreEventoExistenteException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import logica.ControladorEvento;
import logica.Factory;
import persistencia.CargadorDatosPrueba;

/**
 * Servlet implementation class EventosServlet
 */
@MultipartConfig
@WebServlet("/eventos")
public class EventosServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public EventosServlet() {
		super();
		CargadorDatosPrueba datos = new CargadorDatosPrueba("datos-prueba-tarea2p2-csv-v1_1/2025", true);
		datos.cargarTareaUnoEntregaTres();
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    ControladorEvento controladorEvento = Factory.getInstance().getControladorEventoImpl();

	    String accion = request.getParameter("accion");
	    if ("obtenerEdicionesParaArchivar".equals(accion)) {
	        manejarAjaxEdicionesParaArchivar(request, response, controladorEvento);
	        return;
	    }

	    //  Flujo normal del JSP
	    List<String> categorias = controladorEvento.getCategorias();
	    Map<String, DTEvento> eventos = controladorEvento.obtenerEventos();

	    HttpSession sesion = request.getSession(false);
	    String nicknameSesion = sesion != null ? (String) sesion.getAttribute("nickname") : null;
	    
	    Map<String, List<DTEdicion>> edicionesParaArchivar = new HashMap<>();

	    for (DTEvento evento : eventos.values()) {
	        List<DTEdicion> disponibles = controladorEvento.obtenerEdiciones().stream()
	            .filter(e -> {
	                String nombreEventoDeEdicion = controladorEvento.obtenerNombreEventoDeEdicion(e.getNombre());
	                boolean perteneceAlEvento = evento.getNombre().equals(nombreEventoDeEdicion);
	                boolean esDelOrganizador = nicknameSesion != null && nicknameSesion.equals(e.getNombreOrganizador());
	                boolean finalizo = e.getFin().isBefore(LocalDateTime.now());
	                return perteneceAlEvento && esDelOrganizador && finalizo;
	            })
	            .toList();
	        edicionesParaArchivar.put(evento.getNombre(), disponibles);
	    }

	    request.setAttribute("categorias", categorias);
	    request.setAttribute("eventos", eventos);
	    request.setAttribute("edicionesParaArchivar", edicionesParaArchivar);
	    request.setAttribute("ediciones", controladorEvento.obtenerEdiciones());

	    request.getRequestDispatcher("/WEB-INF/eventos/eventos.jsp").forward(request, response);
	}


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
			ControladorEvento controladorEvento = Factory.getInstance().getControladorEventoImpl();
			String accion = (String) request.getParameter("accion");
	
			if (accion == null) {
				request.setAttribute("toastMessage", "Error: falta el parámetro 'accion'.");
				request.setAttribute("toastType", "error");
				request.getRequestDispatcher("/WEB-INF/eventos/eventos.jsp").forward(request, response);
				return;
			}
	
			switch (accion) {
			case "altaEvento":
				altaEvento(request, response, controladorEvento);
				break;
			case "altaEdicion":
				altaEdicion(request, response, controladorEvento);
				break;
			case "consultarEdicion":
				String edicion = request.getParameter("edicion");
				if (edicion == null || "".equals(edicion)) {
					enviarToastConError(request, response, "Error consultando edicion");
		            response.sendRedirect(request.getContextPath() + "/eventos");
		            return;
				} else {
					response.sendRedirect(request.getContextPath() + "/ediciones?ed="+URLEncoder.encode(edicion, "UTF-8"));
					return;
				}
	        case "archivarEdicion":
	            String edicionAArchivar = request.getParameter("edicionNombre");
	            if (edicionAArchivar != null && !edicionAArchivar.isEmpty()) {
	                try {
	                    controladorEvento.archivarEdicion(edicionAArchivar);
	                    String mensaje = "Edición archivada correctamente";
	                    response.sendRedirect(request.getContextPath() + "/eventos?succ=" + URLEncoder.encode(mensaje, StandardCharsets.UTF_8));
	                } catch (IllegalArgumentException e) {
	                    enviarToastConError(request, response, e.getMessage());
	                }
	            } else {
	                enviarToastConError(request, response, "No se seleccionó ninguna edición para archivar");
	            }
	            break;
			default:
				request.setAttribute("toastMessage", "Acción desconocida: " + accion);
				request.setAttribute("toastType", "warning");
				response.sendRedirect(request.getContextPath() + "/eventos");
			}
	}

	private void altaEdicion(HttpServletRequest request, HttpServletResponse response,
			ControladorEvento controladorEvento) throws ServletException, IOException {
		if (!validarAltaEdicion(request, response))
			return;

		HttpSession sesion = request.getSession(false);
		if (sesion == null || sesion.getAttribute("nickname") == null || sesion.getAttribute("rol") == null
				|| !"organizador".equals((String) sesion.getAttribute("rol")))
			enviarToastConError(request, response, "Usted no tiene permiso de realizar esta operacion.");

		LocalDateTime inicio = LocalDate.parse(request.getParameter("inicio")).atStartOfDay();
		LocalDateTime fin = LocalDate.parse(request.getParameter("fin")).atStartOfDay();

		try {
			String img = "noimage.png";
			if (recibiImg(request)) {
				if (!esValidaImagen(request.getPart("imagen"), request, response)) {
					enviarToastConError(request, response, "La imagen no es valida");
					return;
				}
				
				img = manejarImagen(request, response);
			}
			String urlVideo = request.getParameter("urlVideo");
	        if (urlVideo != null && !urlVideo.isBlank()) {
	            try {
	                URI uri = new URI(urlVideo);
	                uri.toURL(); // convierte a URL valida, lanza una excepcion si no es válida
	            } catch (URISyntaxException | MalformedURLException e) {
	                enviarToastConError(request, response, "La URL del video no es valida.");
	                return;
	            }
	        }
			
			controladorEvento.altaDeEdicion(request.getParameter("eventoNombre"),
					(String) sesion.getAttribute("nickname"), request.getParameter("nombreEdicion"),
					request.getParameter("sigla"), request.getParameter("ciudad"), request.getParameter("pais"), inicio,
					fin, LocalDateTime.now(), img, urlVideo);
			response.sendRedirect(request.getContextPath() + "/eventos?succ=" + "Edicion exitosamente creada");
		} catch (NombreEdicionYaExiste e) {
			enviarToastConError(request, response, "Ya existe una edicion con ese nombre.");
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			enviarToastConError(request, response, e.getMessage());
			e.printStackTrace();
		}

	}

	private boolean validarAltaEdicion(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String[] params = { "eventoNombre", "nombreEdicion", "sigla", "inicio", "fin", "ciudad", "pais" };
		return validate(request, response, params);
	}

	private boolean esVacio(HttpServletRequest request, HttpServletResponse response, String nombreCampoForm)
			throws ServletException, IOException {
		return request.getParameter(nombreCampoForm) == null || "".equals(request.getParameter(nombreCampoForm));
	}
 
	private void altaEvento(HttpServletRequest request, HttpServletResponse response,
			ControladorEvento controladorEvento) throws ServletException, IOException {
		if (!validarAltaEvento(request, response))
			return;

		Set<String> categorias = new HashSet<String>();
		if (request.getParameter("categorias") != null)
			for (String categoriaElegida : request.getParameterValues("categorias"))
				categorias.add(categoriaElegida);

		try {
			String img = "noimage.png";
			if (recibiImg(request)) {
				if (!esValidaImagen(request.getPart("imagen"), request, response)) {
					enviarToastConError(request, response, "La imgen no es valida");
					return;
				}
				
				img = manejarImagen(request, response);
			}
			
			controladorEvento.altaDeEvento(request.getParameter("nombre"), request.getParameter("descripcion"),
					request.getParameter("sigla"), LocalDate.now(), categorias, img);
			response.sendRedirect(request.getContextPath() + "/eventos?succ="+"Evento creado exitosamente.");
		} catch (NombreEventoExistenteException e) {
			enviarToastConError(request, response, e.getMessage());
			e.printStackTrace();
		}
	}

	private boolean recibiImg(HttpServletRequest request) throws IOException, ServletException {
		return (request.getPart("imagen") != null) && !(request.getPart("imagen").getSize() == 0);
	}

	private boolean validarAltaEvento(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String[] params = { "nombre", "descripcion", "sigla", "categorias" };
		return validate(request, response, params);
	}

	private boolean validate(HttpServletRequest request, HttpServletResponse response, String[] params)
			throws ServletException, IOException {
		for (String param : params)
			if (esVacio(request, response, param)) {
				enviarToastConError(request, response, "El campo " + param + " no puede ser vacio.");
				return false;
			}
		return true;
	}

	private String manejarImagen(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {
		Part imgPart = request.getPart("imagen");
        String fileName = Paths.get(imgPart.getSubmittedFileName()).getFileName().toString();
        String fileExtension = fileName.substring(fileName.lastIndexOf("."));
        String newFileName = UUID.randomUUID().toString() + fileExtension;
        String uploadDir = getServletContext().getRealPath("/media/");
        File uploadFolder = new File(uploadDir);
        
        if (!uploadFolder.exists()) 
        	uploadFolder.mkdirs();
        
        imgPart.write(uploadDir + newFileName);

        System.out.println("Escribi imagen " + uploadDir + newFileName);
		return newFileName;
	}

	private void enviarToastConError(HttpServletRequest request, HttpServletResponse response, String errorMsg)
			throws ServletException, IOException {
		response.sendRedirect(request.getContextPath() + "/eventos?err="+errorMsg);
	}
	
	private boolean esValidaImagen(Part img, HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		if (img.getSize() > 1024 * 1024) {
			enviarToastConError(request, response, "La imagen supera 1MB");
			return false;
		}

		String contentType = img.getContentType();
		if (!contentType.equals("image/jpeg") && !contentType.equals("image/png")) {
			enviarToastConError(request, response, "Solo se permiten JPG o PNG");
			return false;
		}
		
		return true;
	}
	private void manejarAjaxEdicionesParaArchivar(HttpServletRequest request, HttpServletResponse response,
            												ControladorEvento controladorEvento)
            throws IOException {

		String nombreEvento = request.getParameter("eventoNombre");
		
		HttpSession sesion = request.getSession(false);
		String nicknameSesion = sesion != null ? (String) sesion.getAttribute("nickname") : null;
		
		List<DTEdicion> disponibles = controladorEvento.obtenerEdiciones().stream()
		.filter(e -> {
		String nombreEventoDeEdicion = controladorEvento.obtenerNombreEventoDeEdicion(e.getNombre());
		boolean perteneceAlEvento = nombreEvento.equals(nombreEventoDeEdicion);
		boolean esDelOrganizador = nicknameSesion != null && nicknameSesion.equals(e.getNombreOrganizador());
		boolean finalizo = e.getFin().isBefore(LocalDateTime.now());
		return perteneceAlEvento && esDelOrganizador && finalizo;
		})
		.toList();
		
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		
		StringBuilder json = new StringBuilder("[");
		for (int i = 0; i < disponibles.size(); i++) {
		DTEdicion e = disponibles.get(i);
		json.append("{")
		.append("\"nombre\":\"").append(e.getNombre()).append("\",")
		.append("\"sigla\":\"").append(e.getSigla()).append("\",")
		.append("\"fin\":\"").append(e.getFin().toLocalDate()).append("\"")
		.append("}");
		if (i < disponibles.size() - 1) json.append(",");
		}
		json.append("]");
		
		response.getWriter().write(json.toString());
		}


}
