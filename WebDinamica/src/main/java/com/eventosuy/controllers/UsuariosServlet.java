package com.eventosuy.controllers;

import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import publisher.DtAsistente;
import publisher.DtEdicion;
import publisher.DtEdicionExtendido;
import publisher.DtInstitucion;
import publisher.DtOrganizador;
import publisher.DtRegistro;
import publisher.DtTipoRegistro;
import publisher.DtUsuario;
import publisher.EstadoEdicion;
import publisher.EventoPublisher;
import publisher.EventoPublisherService;
import publisher.MailExistenteExcepcion_Exception;
import publisher.PatrocinioInstitucionPublisher;
import publisher.PatrocinioInstitucionPublisherService;
import publisher.UsuarioExistenteExcepcion_Exception;
import publisher.UsuarioPublisher;
import publisher.UsuarioPublisherService;

import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;



@WebServlet("/usuarios")
@MultipartConfig
public class UsuariosServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UsuarioPublisher usuarioPublisher;
    private EventoPublisher eventoPublisher;
    private PatrocinioInstitucionPublisher patInstPublisher;

    private static final String DEFAULT_IMG_B64 =
        "iVBORw0KGgoAAAANSUhEUgAAAI AAAACACAIAAADTED8xAAAAGXRFWHRTb2Z0d2FyZQB3d3cuaW5rc2NhcGUub3Jnm+48GgAAAFpJREFUeJztwTEBAAAAwqD1T20ND6AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD4BJppAAG/jGjNAAAAAElFTkSuQmCC"
            .replace(" ", "");

    private String toBase64OrDefault(Part imgPart) throws IOException {
        if (imgPart != null && imgPart.getSize() > 0) {
            byte[] bytes = imgPart.getInputStream().readAllBytes();
            return java.util.Base64.getEncoder().encodeToString(bytes);
        }
        return DEFAULT_IMG_B64;
    }

    public UsuariosServlet() {
        super();
        
        EventoPublisherService eventoPublisherService = new EventoPublisherService();
		this.eventoPublisher = eventoPublisherService.getEventoPublisherPort();
		
		PatrocinioInstitucionPublisherService patInstPublisherService = new PatrocinioInstitucionPublisherService();
		this.patInstPublisher = patInstPublisherService.getPatrocinioInstitucionPublisherPort();
		
		UsuarioPublisherService usuarioPublisherService = new UsuarioPublisherService();
		this.usuarioPublisher = usuarioPublisherService.getUsuarioPublisherPort();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	List<String> categorias = eventoPublisher.getCategorias().getItem();
		request.setAttribute("categorias", categorias);
        String loggedUserNickname = (String) request.getSession(false).getAttribute("nickname");
        
        switch (request.getParameter("action")) {
        	case "certificado":
        		generarCertificado(request, response);
        		return;
        	case "alta":
        		handleAltaUsuario(request, response);
        		return;
        	case "logout":
        		handleLogout(request, response);
        		return;
        	case "editar":
        		obtenerDetallesUsuarios(request, loggedUserNickname);
        		handleEditar(
    				request, 
    				response,
    				usuarioPublisher.getUsuario(loggedUserNickname)
    			);
        		return;
        	case "consultaUsuarios":
        		obtenerDetallesUsuarios(request, loggedUserNickname);
        		List<DtInstitucion>instituciones = patInstPublisher.obtenerInstituciones().getItem();
        		request.setAttribute("instituciones", instituciones);
        		request.getRequestDispatcher("/WEB-INF/usuarios/usuarios.jsp").forward(request, response);
        		return;
        	case "registros":
        		obtenerDetallesUsuarios(request, loggedUserNickname);
        		request.getRequestDispatcher("/WEB-INF/usuarios/consultaRegistros.jsp").forward(request, response);
        		return;
        }
        
    }

	private void obtenerDetallesUsuarios(HttpServletRequest request, String loggedUserNickname) {
		Map<String, DtUsuario> usuarios = 
				usuarioPublisher.listar()
				                .getItem()
				                .stream()
				                .collect(Collectors.toMap(DtUsuario::getNickname, Function.identity()));

        Map<Integer, DtTipoRegistro> tiposRegistro = 
        		eventoPublisher.getTodosTipoRegistro()
        		               .getItem()
        		               .stream()
        		               .collect(Collectors.toMap(DtTipoRegistro::getId, Function.identity()));
        
        Map<String, DtEdicion> todasEdiciones = 
        		eventoPublisher.getTodosEdiciones()
        		.getItem()
        		.stream()
        		.collect(Collectors.toMap(DtEdicion::getNombre, Function.identity()));
        
        Map<String, List<DtRegistro>> registrosPorAsistente = new HashMap<>();
        Map<String, List<DtEdicionExtendido>> edicionesPorOrganizador = new HashMap<>();
        
        Map<String,Set<String>> seguidoresPorUsuario = new HashMap<>();
        Map<String,Set<String>> seguidosPorUsuario = new HashMap<>();
        
        for (DtUsuario usuario : usuarios.values()) {
        	seguidoresPorUsuario.put(
        			usuario.getNickname(), 
        			usuarioPublisher.listarSeguidoresNicknames(usuario.getNickname())
        			                .getItem()
        			                .stream()
        			                .collect(Collectors.toSet())
        	);
        	
        	seguidosPorUsuario.put(
        			usuario.getNickname(), 
        			usuarioPublisher.listarSeguidosNicknames(usuario.getNickname())
        			                .getItem()
        			                .stream()
        			                .collect(Collectors.toSet())
        	);
        	
            if (usuario instanceof DtAsistente asistente) {
                registrosPorAsistente.put(
                		asistente.getNickname(), 
                		usuarioPublisher.getRegistrosAsistente(asistente.getNickname())
                		                .getItem()
                		                .stream()
                		                .collect(Collectors.toList())
                );
            } else if (usuario instanceof DtOrganizador org) {
                List<DtEdicionExtendido> ediciones = new ArrayList<>();
                
                for (String nombreEd : org.getNombreEdiciones()) {
                    DtEdicionExtendido ed = usuarioPublisher.obtenerDTExtendidoEdicion(nombreEd);
                    if ((ed.getEstado() == EstadoEdicion.ACEPTADA ||
                            (loggedUserNickname != null && loggedUserNickname.equals(org.getNickname())))) {
                        ediciones.add(ed);
                    }
                }
                edicionesPorOrganizador.put(org.getNickname(), ediciones);
            }
        }
        
        request.setAttribute("usuarios", usuarios);
        request.setAttribute("registrosPorAsistente", registrosPorAsistente);
        request.setAttribute("tiposRegistro", tiposRegistro);
        request.setAttribute("edicionesPorOrganizador", edicionesPorOrganizador);
        request.setAttribute("TodasEdiciones", todasEdiciones);
        request.setAttribute("seguidoresPorUser", seguidoresPorUsuario);
        request.setAttribute("seguidosPorUser", seguidosPorUsuario);
        
	}

	private void handleEditar(HttpServletRequest request, HttpServletResponse response, DtUsuario usuario)
			throws ServletException, IOException {
		request.getSession(false).setAttribute("dtUsuario", usuario);
		request.setAttribute("usuarioEditar", usuario);
		request.getRequestDispatcher("/WEB-INF/usuarios/editarPerfil.jsp").forward(request, response);
	}

	private void handleLogout(HttpServletRequest request, HttpServletResponse response) throws IOException {
		HttpSession sesion = request.getSession(false);
		if (sesion != null) {
		    sesion.invalidate();
		}

		// Redirige al HomeServlet,y le crea sesion de visitante nuevamente
		response.sendRedirect(request.getContextPath() + "/home");
	}

	private void handleAltaUsuario(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		List<DtInstitucion> instituciones = patInstPublisher.obtenerInstituciones().getItem();
		request.setAttribute("instituciones", instituciones);

		request.getRequestDispatcher("/WEB-INF/usuarios/altaUsuario.jsp").forward(request, response);
	}

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	String accion = request.getParameter("accion");

    	switch (accion) { 
    		case "login":
    			handleLoginPost(request, response);
    			return;
    		case "alta":
    			handleAltaPost(request, response);
    			return;
    		case "modificar":
    			DtUsuario loggedUserDetails = (DtUsuario) request.getSession().getAttribute("dtUsuario");
    			if (loggedUserDetails == null) {
    				System.out.println("no hice nada usuarioEditar es null");
    	            response.sendRedirect(request.getContextPath() + "/eventos");
    	            return;
    			}	
    			handleModificarPost(request,  response,  loggedUserDetails);
    			return;
    		case "seguirUsuario":
    			String userSeguir = request.getParameter("nicknameSeguir");
    			usuarioPublisher.seguirUsuario((String)request.getSession(false).getAttribute("nickname"), userSeguir);
    			response.sendRedirect(request.getContextPath() + "/usuarios?action="+"consultaUsuarios");
    			
    			return;
    		case "dejarDeSeguirUsuario":
    				String userDejarDeSeguir = request.getParameter("nicknameDejarDeSeguir");
    				usuarioPublisher.dejarDeSeguirUsuario((String)request.getSession(false).getAttribute("nickname"), userDejarDeSeguir);
    				response.sendRedirect(request.getContextPath() + "/usuarios?action="+"consultaUsuarios");
    				return;
    		case "dejarDeSeguirUsuarioperfil":
    			String userDejarDeSeguirperfil = request.getParameter("nicknameDejarDeSeguir");
				usuarioPublisher.dejarDeSeguirUsuario((String)request.getSession(false).getAttribute("nickname"), userDejarDeSeguirperfil);
				response.sendRedirect(request.getContextPath() + "/usuarios?action="+"editar");
    			
    			}

    }

    private void handleModificarPost(HttpServletRequest request, HttpServletResponse response, DtUsuario loggedUserDetails)
            throws IOException, ServletException {
        String nombre = request.getParameter("nombre");
        if (nombre == null || nombre.isBlank())
            nombre = loggedUserDetails.getNombre();

        String password = request.getParameter("password");
        if (password == null || password.isBlank())
            password = loggedUserDetails.getPassword();
        
        Part imgPart = request.getPart("img");
        String imgToSend;
        if (imgPart != null && imgPart.getSize() > 0) {
            imgToSend = toBase64OrDefault(imgPart); 
        } else {
            imgToSend = loggedUserDetails.getImg(); 
        }

        if (loggedUserDetails instanceof DtAsistente asistente) {
            handleModificarAsistentePost(request, nombre, password, imgToSend, asistente);
        } else if (loggedUserDetails instanceof DtOrganizador org) {
            handleModificarOrganizadorPost(request, nombre, password, imgToSend, org);
        }

        DtUsuario actualizado = usuarioPublisher.getUsuario(loggedUserDetails.getNickname());
        HttpSession ses = request.getSession(false);
        ses.setAttribute("usuarioLogueado", actualizado);
        ses.setAttribute("img", actualizado.getImg());

        response.sendRedirect(request.getContextPath() + "/home");
    }


	private void handleModificarOrganizadorPost(HttpServletRequest request, String nombre, String password, String img,
			DtOrganizador org) {
		String descripcion = request.getParameter("descripcion");
		if (descripcion == null || descripcion.isBlank()) descripcion = org.getDescripcion();

		String webSite = request.getParameter("webSite") != null ? request.getParameter("webSite") : "";

		usuarioPublisher.modificarOrganizador(org.getNickname(), nombre, password, descripcion, webSite, img);
	}

	private void handleModificarAsistentePost(HttpServletRequest request, String nombre, String password, String img,
			DtAsistente asistente) {
		String apellido = request.getParameter("apellido");
		if (apellido == null || apellido.isBlank()) 
			apellido = asistente.getApellido();

		String fechaNacStr = request.getParameter("fechaNac");
		LocalDate fechaNac;
		
		if (fechaNacStr == null || fechaNacStr.isEmpty())
			return;
		
		try {
			fechaNac = LocalDate.parse(fechaNacStr);
		} catch (DateTimeParseException e) {
			fechaNac = LocalDate.parse(asistente.getFechaNac().toString());
		}

		usuarioPublisher.modificarAsistente(
				asistente.getNickname(), 
				nombre, 
				password, 
				apellido, 
				fechaNac.toString(), 
				img
		);
	}

	private void handleAltaPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Map<String, String> errores = validarAltaPost(request);
		Map<String, String[]> formData = request.getParameterMap();
		request.setAttribute("formData", formData);
		String nickname = request.getParameter("nickname");
		
		try {
			Part imgPart = request.getPart("img");
			String imgB64 = toBase64OrDefault(imgPart);

		    switch (request.getParameter("rol")) {
				case "asistente":
					handleAltaAsistentePost(
						request, 
						errores, 
						nickname, 
						request.getParameter("nombre"), 
						request.getParameter("mail"), 
						request.getParameter("password"), 
						imgB64
					);
					break;
				case "organizador":
					handleAltaOrganizadorPost(
						request, 
						errores, 
						nickname, 
						request.getParameter("nombre"), 
						request.getParameter("mail"), 
						request.getParameter("password"), 
						imgB64
					);
					break;
			}
		    request.getSession(false).setAttribute("img", imgB64);
		} catch (UsuarioExistenteExcepcion_Exception e) {
		    errores.put("nickname", "El nombre de usuario ya está en uso.");
		} catch (MailExistenteExcepcion_Exception e) {
		    errores.put("mail", "El correo electrónico ya está registrado.");
		}

		if (!errores.isEmpty()) {
		    mostrarErrores(request, response, errores);
		    return;
		}

		DtUsuario nuevoUsuario = usuarioPublisher.getUsuario(nickname);
		HttpSession sesion = request.getSession(false);
		setSession(nuevoUsuario, sesion);
		
		response.sendRedirect(request.getContextPath() + "/eventos?succ=" 
			    + URLEncoder.encode("Usuario creado con éxito.", "UTF-8"));


	}

	private Map<String, String> validarAltaPost(HttpServletRequest request) {
		Map<String, String> errores = new HashMap<>();

		if (request.getParameter("nickname").isBlank())
			errores.put("nickname", "Debe ingresar un nickname.");
		if (request.getParameter("nombre").isBlank())
			errores.put("nombre", "Debe ingresar un nombre.");
		if (request.getParameter("mail").isBlank())
			errores.put("mail", "Debe ingresar un correo electrónico.");
		if (request.getParameter("password").isBlank())
			errores.put("password", "Debe ingresar una contraseña.");
		if (!Objects.equals(request.getParameter("password"), request.getParameter("passwordConfirm")))
			errores.put("passwordConfirm", "Las contraseñas no coinciden.");
		if (request.getParameter("rol").isEmpty())
			errores.put("rol", "Debe seleccionar un tipo de usuario.");
		
		return errores;
	}

	private void mostrarErrores(HttpServletRequest request, HttpServletResponse response, Map<String, String> errores)
			throws ServletException, IOException {
		StringBuilder alertHtml = new StringBuilder();
		alertHtml.append("<div class='alert alert-danger'><ul>");
		for (String msg : errores.values()) {
		    alertHtml.append("<li>").append(msg).append("</li>");
		}
		alertHtml.append("</ul></div>");
		request.setAttribute("alertaError", alertHtml.toString());

		request.setAttribute("errores", errores);
		request.setAttribute("instituciones", patInstPublisher.obtenerInstituciones().getItem());
		request.getRequestDispatcher("/WEB-INF/usuarios/altaUsuario.jsp").forward(request, response);
	}

	private void setSession(DtUsuario nuevoUsuario, HttpSession sesion) {
		if(nuevoUsuario instanceof DtAsistente)
			sesion.setAttribute("rol", "asistente");
		else 
			sesion.setAttribute("rol", "organizador");
		
		sesion.setAttribute("nickname",nuevoUsuario.getNickname());
		sesion.setAttribute("email",nuevoUsuario.getNickname());
	}

	private void handleAltaOrganizadorPost(HttpServletRequest request, Map<String, String> errores, String nickname,
			String nombre, String mail, String password, String img)
			throws MailExistenteExcepcion_Exception, UsuarioExistenteExcepcion_Exception {
		String descripcion = request.getParameter("descripcion");
		String webSite = request.getParameter("webSite");
		if (webSite != null && !webSite.isBlank()) {
		    // Regex correcta para Java
		    if (!webSite.matches("^(https?://)?(www\\.)?[a-zA-Z0-9\\-]+(\\.[a-zA-Z]{2,63})+(/.*)?$")) {
		        errores.put("webSite", "Debe ingresar un sitio web válido (ej: https://example.com, http://example.com, www.example.com o example.com).");
		    }
		}
		
		if (!errores.isEmpty())
			return;
			
	    usuarioPublisher.altaDeOrganizador(nickname, nombre, mail, password, descripcion, webSite, img);
	}

	private void handleAltaAsistentePost(HttpServletRequest request, Map<String, String> errores, String nickname,
			String nombre, String mail, String password, String img)
			throws MailExistenteExcepcion_Exception, UsuarioExistenteExcepcion_Exception {
		String apellido = request.getParameter("apellido");
		String fechaNacStr = request.getParameter("fechaNac");
		LocalDate fechaNac = null;
		try {
		    fechaNac = LocalDate.parse(fechaNacStr);
		} catch (DateTimeParseException e) {
		    errores.put("fechaNac", "Fecha inválida.");
		}

		String institucionNombre = request.getParameter("institucion");
		if (institucionNombre != null && !institucionNombre.isBlank()) {
			boolean existe = patInstPublisher.obtenerInstituciones()
					                         .getItem()
					                         .stream()
					                         .anyMatch(i -> i.getNombre().equals(institucionNombre));
			if (!existe)
				errores.put("institucion", "La institución seleccionada no existe.");
		}
		

		if (!errores.isEmpty())
			return;
		
		usuarioPublisher.altaDeAsistente(
			nickname, 
			nombre, 
			mail, 
			password, 
			apellido, 
			fechaNac.toString(),
			institucionNombre, 
			img
		);
	}

	/*private String handleImagePost(String nickname, Part imgPart) throws IOException {
		String fileName = Paths.get(imgPart.getSubmittedFileName()).getFileName().toString();
		String fileExtension = fileName.substring(fileName.lastIndexOf("."));
		String newFileName = nickname + fileExtension; // nombre único
		String uploadDir = getServletContext().getRealPath("/media/");
		File uploadFolder = new File(uploadDir);
		
		if (!uploadFolder.exists()) 
			uploadFolder.mkdirs();
		
		imgPart.write(uploadDir + newFileName);
		return newFileName;
	} */

	private void handleLoginPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		DtUsuario usuario = null;
		String parametrologin = request.getParameter("nickmail");
		usuario = usuarioPublisher.getUsuarioPorMail(parametrologin);
		if (usuario.getNickname().equals("")) {
			usuario = usuarioPublisher.getUsuario(parametrologin);
			if (usuario.getNickname().equals("") ) {
				setErrorEnSession(request, response, "No existe un usuario con mail/nickname " + parametrologin);
				return;
			}
		}

		authenticateUser(
			request,
			response,
			usuario
		);
	}
	
	private void setErrorEnSession(HttpServletRequest request, HttpServletResponse response, String msgError) throws IOException, ServletException {
		String msgErrorEncoded = URLEncoder.encode(msgError, "UTF-8");
		response.sendRedirect(request.getContextPath() + "/eventos?err=" + msgErrorEncoded);
	}

	private void authenticateUser(HttpServletRequest request, HttpServletResponse response, DtUsuario usuario) throws IOException {
		if (!usuario.getPassword().equals(request.getParameter("contraseña"))) {
			response.sendRedirect(request.getContextPath() + "/eventos?err=" + URLEncoder.encode("Contraseña incorrecta", "UTF-8"));
			return;
		}
		
		HttpSession sesion = request.getSession(false);
		
		if(usuario instanceof DtOrganizador)
			sesion.setAttribute("rol", "organizador");
		
		if(usuario instanceof DtAsistente)
			sesion.setAttribute("rol", "asistente"); 
		
		sesion.setAttribute("nickname", usuario.getNickname());
		sesion.setAttribute("email", usuario.getMail());
		sesion.setAttribute("img", usuario.getImg());
		
		response.sendRedirect(request.getContextPath() + "/home");
	}
	
	private void generarCertificado(HttpServletRequest request, HttpServletResponse response) throws IOException {
		//usuario 
	    HttpSession ses = request.getSession(false);
	    if (ses == null || ses.getAttribute("nickname") == null) {
	        response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
	        return;
	    }
	    String nickLogueado = (String) ses.getAttribute("nickname");

	    // registro id
	    String idStr = request.getParameter("idRegistro");
	    if (idStr == null) { response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta idRegistro"); return; }

	    int idRegistro;
	    try { idRegistro = Integer.parseInt(idStr); }
	    catch (NumberFormatException ex) { response.sendError(HttpServletResponse.SC_BAD_REQUEST, "idRegistro inválido"); return; }

	    // buscar el DTRegistro del asistente logueado
	    DtRegistro reg = usuarioPublisher.getRegistrosAsistente(nickLogueado)
	            .getItem()
	            .stream()
	            .filter(r -> r.getId() == idRegistro)
	            .findFirst()
	            .orElse(null);

	    if (reg == null) { response.sendError(HttpServletResponse.SC_NOT_FOUND, "Registro no encontrado"); return; }
	    if (!reg.isAsistencia()) { response.sendError(HttpServletResponse.SC_FORBIDDEN, "Aún no tiene asistencia marcada"); return; } //SI QUIEREN PROBARLO SIN MARCAR ASISTENCIA (O SEA CON ASISTENCIA QUE DIGA NO) SAQUEN EL ! ACA Y EN EL JSP (SI NO HAY QUE ENTRAR AL MOVIL PARA MARCAR ALGUNA ASISTENCIA Y RECIEN AHI PODES PROBARLO)

	    // datos del usuario 
	    DtUsuario u = usuarioPublisher.getUsuario(nickLogueado);
	    String nombrePersona = u.getNombre();
	    if (u instanceof DtAsistente a) {
	        nombrePersona = (u.getNombre() != null ? u.getNombre() : "") + " " + (a.getApellido() != null ? a.getApellido() : "");
	        nombrePersona = nombrePersona.trim();
	    }

	    // datos de edicion + evento
	    String nombreEd = reg.getNombreEdicion();
	    DtEdicion dted = eventoPublisher.getTodosEdiciones()
	            .getItem()
	            .stream()
	            .filter(e -> e.getNombre().equals(nombreEd))
	            .findFirst()
	            .orElse(null);

	    if (dted == null) { response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Edición no encontrada"); return; }

	    String edicion = dted.getNombre();
	    String evento  = eventoPublisher.obtenerNombreEventoDeEdicion(edicion);
	    String ciudad  = dted.getCiudad();
	    String pais    = dted.getPais();
	    
	    String organizadorNombre = dted.getNombreOrganizador();

	    String fecha;
	    try {
	        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        fecha = LocalDateTime.parse(dted.getInicio()).format(fmt);
	    } catch (Exception e) {
	        fecha = dted.getInicio(); 
	    }
	    
	    String fechaFin;
	    try {
	        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        fechaFin = LocalDateTime.parse(dted.getFin()).format(fmt);
	    } catch (Exception e) {
	        fechaFin = dted.getFin(); 
	    }

	    // headers del PDF
	    String file = "certificado.pdf";
	    response.setContentType("application/pdf");
	    response.setHeader("Content-Disposition", "attachment; filename=\"" + file + "\"");

	    //  pdf con itext
	    try (PdfWriter w = new PdfWriter(response.getOutputStream());
	         PdfDocument pdf = new PdfDocument(w);
	         Document doc = new Document(pdf)) {

	    	var normal = PdfFontFactory.createFont(StandardFonts.HELVETICA);
	    	var bold   = PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);


	    	var titulo = new Paragraph("Certificado de Asistencia")
	    	        .setFont(bold).setFontSize(18)
	    	        .setTextAlignment(TextAlignment.CENTER);
	    	doc.add(titulo);
	    	doc.add(new Paragraph("\n"));


	        doc.add(new Paragraph("Se deja constancia de que:"));
	        doc.add(new Paragraph(nombrePersona).setFont(bold).setFontSize(15));
	        doc.add(new Paragraph("ha asistido a la siguiente edición de evento:"));
	        doc.add(new Paragraph("\n"));

	        float[] cols = {120f, 350f};
	        var t = new Table(cols);
	        t.addCell(celda("Evento", bold));
	        t.addCell(celda(evento, normal));
	        t.addCell(celda("Edición", bold));
	        t.addCell(celda(edicion, normal));
	        t.addCell(celda("Ciudad", bold));
	        t.addCell(celda(ciudad + (pais != null ? ", " + pais : ""), normal));
	        t.addCell(celda("Fecha", bold));
	        t.addCell(celda(fecha + " - " + fechaFin, normal));
	        doc.add(t);

	        //la letra repite dos veces asistente asi que supongo que capaz hay que poner el organizador?
	        doc.add(new Paragraph("\nOrganizador responsable: " + organizadorNombre));
	        doc.add(new Paragraph("\nEste documento fue generado automaticamente por Eventos UY")
	                .setFontSize(9)
	                .setTextAlignment(TextAlignment.RIGHT));
	    }
	}

	private Cell celda(String txt, PdfFont f) {
	    return new Cell()
	        .add(new Paragraph(txt).setFont(f))
	        .setPadding(6f);
	}

	
}
