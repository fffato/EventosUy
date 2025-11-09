package com.eventosuy.controllers;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import net.java.dev.jaxb.array.StringArray;
import publisher.DtEvento;
import publisher.EventoPublisher;
import publisher.EventoPublisherService;
import publisher.NombreEdicionYaExiste_Exception;
import publisher.NombreEventoExistenteException_Exception;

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
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
		final int CANTIDAD_EVENTOS_HOT = 3;

	    EventoPublisherService service = new EventoPublisherService();
	    EventoPublisher eventoPublisher = service.getEventoPublisherPort();
	    
	    List<String> categorias = eventoPublisher.getCategorias().getItem();
	    List<DtEvento> eventos = eventoPublisher.obtenerEventos().getItem();

	    request.setAttribute("categorias", categorias);
	    request.setAttribute("eventos", eventos);
	    request.setAttribute("ediciones", eventoPublisher.obtenerEdiciones().getItem());
        request.setAttribute("eventosHot", eventoPublisher.obtenerEventosMasVisitados(CANTIDAD_EVENTOS_HOT));
        
        String query = request.getParameter("q");
		if (query != null && !"".equals(query)) {
		    request.getRequestDispatcher("/WEB-INF/eventos/queried_eventos.jsp").forward(request, response);
		    return;
		}

	    request.getRequestDispatcher("/WEB-INF/eventos/eventos.jsp").forward(request, response);
	}


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
			EventoPublisherService service = new EventoPublisherService();
		    EventoPublisher eventoPublisher = service.getEventoPublisherPort();
			String accion = (String) request.getParameter("accion");
	
			if (accion == null) {
				request.setAttribute("toastMessage", "Error: falta el parámetro 'accion'.");
				request.setAttribute("toastType", "error");
				request.getRequestDispatcher("/WEB-INF/eventos/eventos.jsp").forward(request, response);
				return;
			}
	
			switch (accion) {
			case "altaEvento":
				altaEvento(request, response, eventoPublisher);
				break;
			case "altaEdicion":
				altaEdicion(request, response, eventoPublisher);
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
			case "finalizarEvento":
				String nombreEvento = request.getParameter("nombreEvento");
				try {
					eventoPublisher.finalizarEvento(nombreEvento);
					response.sendRedirect(request.getContextPath() + "/eventos");
					return;
				
				}catch(IllegalArgumentException e) {
					return;
				}
			default:
				request.setAttribute("toastMessage", "Acción desconocida: " + accion);
				request.setAttribute("toastType", "warning");
				response.sendRedirect(request.getContextPath() + "/eventos");
			}
	}

	private void altaEdicion(HttpServletRequest request, HttpServletResponse response,
			EventoPublisher eventoPublisher) throws ServletException, IOException {
		if (!validarAltaEdicion(request, response))
			return;

		HttpSession sesion = request.getSession(false);
		if (sesion == null || sesion.getAttribute("nickname") == null || sesion.getAttribute("rol") == null
				|| !"organizador".equals((String) sesion.getAttribute("rol")))
			enviarToastConError(request, response, "Usted no tiene permiso de realizar esta operacion.");

		String inicio = LocalDate.parse(request.getParameter("inicio")).atStartOfDay().toString();
		String fin = LocalDate.parse(request.getParameter("fin")).atStartOfDay().toString();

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
			
			eventoPublisher.altaDeEdicion(
					request.getParameter("eventoNombre"),
					(String) sesion.getAttribute("nickname"),
					request.getParameter("nombreEdicion"),
					request.getParameter("sigla"), 
					request.getParameter("ciudad"), 
					request.getParameter("pais"), 
					inicio,
					fin, 
					LocalDateTime.now().toString(), 
					img, 
					urlVideo
				);
			response.sendRedirect(request.getContextPath() + "/eventos?succ=" + "Edicion exitosamente creada");
		} catch (NombreEdicionYaExiste_Exception e) {
			enviarToastConError(request, response, "Ya existe una edicion con ese nombre.");
			e.printStackTrace();
			return;
		} catch (IllegalArgumentException e) {
			enviarToastConError(request, response, e.getMessage());
			e.printStackTrace();
			return;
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
			EventoPublisher eventoPublisher) throws ServletException, IOException {
		if (!validarAltaEvento(request, response))
			return;
		
		StringArray categorias = new StringArray();
		for (String categoria : request.getParameterValues("categorias"))
			categorias.getItem().add(categoria);

		try {
			String img = "";
			if (recibiImg(request)) {
				if (!esValidaImagen(request.getPart("imagen"), request, response)) {
					enviarToastConError(request, response, "La imgen no es valida");
					return;
				}
				
				img = manejarImagen(request, response);
			}
			
			eventoPublisher.altaDeEvento(
					request.getParameter("nombre"), 
					request.getParameter("descripcion"),
					request.getParameter("sigla"), 
					LocalDate.now().toString(),
					categorias, 
					img
				);
			response.sendRedirect(request.getContextPath() + "/eventos?succ="+"Evento creado exitosamente.");
		} catch (NombreEventoExistenteException_Exception e) {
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
	    if (imgPart != null && imgPart.getSize() > 0) {
	        byte[] bytes = imgPart.getInputStream().readAllBytes();
	        return Base64.getEncoder().encodeToString(bytes);
	    }
	    return "";
		
		
		/*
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
		return newFileName;*/
	}

	private void enviarToastConError(HttpServletRequest request, HttpServletResponse response, String errorMsg)
			throws ServletException, IOException {
		response.sendRedirect(request.getContextPath() + "/eventos?err="+errorMsg);
	}
	
	private boolean esValidaImagen(Part img, HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		if (img.getSize() > 1024 * 1024) {
			return false;
		}

		String contentType = img.getContentType();
		if (!contentType.equals("image/jpeg") && !contentType.equals("image/png")) {
			return false;
		}
		
		return true;
	}
}
