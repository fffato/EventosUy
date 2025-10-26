package com.eventosuy.controllers;

import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import datatypes.DTAsistente;
import datatypes.DTEdicion;
import datatypes.DTEdicionExtendido;
import datatypes.DTInstitucion;
import datatypes.DTOrganizador;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;
import datatypes.DTUsuario;
import datatypes.EstadoEdicion;
import excepciones.MailExistenteExcepcion;
import excepciones.UsuarioExistenteExcepcion;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import logica.ControladorEvento;
import logica.ControladorPatrocinioInstitucion;
import logica.ControladorUsuario;
import logica.Factory;

@WebServlet("/usuarios")
@MultipartConfig
public class UsuariosServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private Factory factory = Factory.getInstance();
    private ControladorUsuario controladorUsuario = factory.getControladorUsuario();
    private ControladorEvento ce = factory.getControladorEventoImpl();
    private ControladorPatrocinioInstitucion ctrlPatInst = factory.getControladorPatrocinioInstitucion();

    public UsuariosServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	List<String> categorias = ce.getCategorias();
		request.setAttribute("categorias", categorias);
        String loggedUserNickname = (String) request.getSession(false).getAttribute("nickname");
        
        switch (request.getParameter("action")) {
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
    				controladorUsuario.getUsuario(loggedUserNickname)
    			);
        		return;
        	case "consultaUsuarios":
        		obtenerDetallesUsuarios(request, loggedUserNickname);
        		List<DTInstitucion>instituciones = ctrlPatInst.obtenerInstituciones();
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
		Map<String, DTUsuario> usuarios = controladorUsuario.listar();

        Map<Integer, DTTipoRegistro> tiposRegistro = ce.getTodosTipoRegistro();
        Map<String, List<DTRegistro>> registrosPorAsistente = new HashMap<>();
        Map<String, List<DTEdicionExtendido>> edicionesPorOrganizador = new HashMap<>();
        Map<String, DTEdicion> todasEdiciones = ce.getTodosEdiciones();
        Map<String,Set<String>>seguidoresPorUsuario=new HashMap<>();
        Map<String,Set<String>>seguidosPorUsuario=new HashMap<>();
        for (DTUsuario usuario : usuarios.values()) {
        	seguidoresPorUsuario.put(usuario.getNickname(), controladorUsuario.listarSeguidoresNicknames(usuario.getNickname()));
        	seguidosPorUsuario.put(usuario.getNickname(), controladorUsuario.listarSeguidosNicknames(usuario.getNickname()));
            if (usuario instanceof DTAsistente asistente) {
                registrosPorAsistente.put(asistente.getNickname(), controladorUsuario.getRegistrosAsistente(asistente.getNickname()));
            } else if (usuario instanceof DTOrganizador org) {
                List<DTEdicionExtendido> ediciones = new ArrayList<>();
                for (String nombreEd : org.getEdiciones()) {
                    DTEdicionExtendido ed = controladorUsuario.obtenerDTExtendidoEdicion(nombreEd);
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

	private void handleEditar(HttpServletRequest request, HttpServletResponse response, DTUsuario usuario)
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
		List<DTInstitucion> instituciones = ctrlPatInst.obtenerInstituciones();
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
    			DTUsuario loggedUserDetails = (DTUsuario) request.getSession().getAttribute("dtUsuario");
    			if (loggedUserDetails == null) {
    				System.out.println("no hice nada usuarioEditar es null");
    	            response.sendRedirect(request.getContextPath() + "/eventos");
    	            return;
    			}	
    			handleModificarPost(request,  response,  loggedUserDetails);
    			return;
    		case "seguirUsuario":
    			String userSeguir = request.getParameter("nicknameSeguir");
    			controladorUsuario.seguirUsuario((String)request.getSession(false).getAttribute("nickname"), userSeguir);
    			response.sendRedirect(request.getContextPath() + "/usuarios?action="+"consultaUsuarios");
    			
    			return;
    		case "dejarDeSeguirUsuario":
    				String userDejarDeSeguir = request.getParameter("nicknameDejarDeSeguir");
    				controladorUsuario.dejarDeSeguirUsuario((String)request.getSession(false).getAttribute("nickname"), userDejarDeSeguir);
    				response.sendRedirect(request.getContextPath() + "/usuarios?action="+"consultaUsuarios");
    				return;
    		case "dejarDeSeguirUsuarioperfil":
    			String userDejarDeSeguirperfil = request.getParameter("nicknameDejarDeSeguir");
				controladorUsuario.dejarDeSeguirUsuario((String)request.getSession(false).getAttribute("nickname"), userDejarDeSeguirperfil);
				response.sendRedirect(request.getContextPath() + "/usuarios?action="+"editar");
    			
    			}

    }

	private void handleModificarPost(HttpServletRequest request, HttpServletResponse response, DTUsuario loggedUserDetails)
			throws IOException, ServletException {
		String nombre = request.getParameter("nombre");
		if (nombre == null || nombre.isBlank()) 
			nombre = loggedUserDetails.getNombre();

		String password = request.getParameter("password");
		if (password == null || password.isBlank()) 
			password = loggedUserDetails.getPassword();

		String img = loggedUserDetails.getImg();
		Part imgPart = request.getPart("img");
		if (imgPart != null && imgPart.getSize() > 0)
		    img = handleImagePost(loggedUserDetails.getNickname(), imgPart);

		if (loggedUserDetails instanceof DTAsistente asistente) {
		    handleModificarAsistentePost(request, nombre, password, img, asistente);
		} else if (loggedUserDetails instanceof DTOrganizador org) {
		    handleModificarOrganizadorPost(request, nombre, password, img, org);
		}

		loggedUserDetails = controladorUsuario.getUsuario(loggedUserDetails.getNickname());
		request.getSession().setAttribute("usuarioLogueado", loggedUserDetails);
		request.getSession(false).setAttribute("img", img);
		response.sendRedirect(request.getContextPath() + "/home");
	}

	private void handleModificarOrganizadorPost(HttpServletRequest request, String nombre, String password, String img,
			DTOrganizador org) {
		String descripcion = request.getParameter("descripcion");
		if (descripcion == null || descripcion.isBlank()) descripcion = org.getDescripcion();

		String webSite = request.getParameter("webSite") != null ? request.getParameter("webSite") : "";

		controladorUsuario.modificarOrganizador(org.getNickname(), nombre, password, descripcion, webSite, img);
	}

	private void handleModificarAsistentePost(HttpServletRequest request, String nombre, String password, String img,
			DTAsistente asistente) {
		String apellido = request.getParameter("apellido");
		if (apellido == null || apellido.isBlank()) 
			apellido = asistente.getApellido();

		String fechaNacStr = request.getParameter("fechaNac");
		LocalDate fechaNac = asistente.getFechaNac();
		
		if (fechaNacStr == null || fechaNacStr.isEmpty())
			return;
		
		try {
			fechaNac = LocalDate.parse(fechaNacStr);
		} catch (DateTimeParseException e) {
			fechaNac = asistente.getFechaNac();
		}

		controladorUsuario.modificarAsistente(asistente.getNickname(), nombre, password, apellido, fechaNac, img);
	}

	private void handleAltaPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Map<String, String> errores = validarAltaPost(request);
		Map<String, String[]> formData = request.getParameterMap();
		request.setAttribute("formData", formData);
		String nickname = request.getParameter("nickname");
		
		try {
		    Part imgPart = request.getPart("img");
		    String img = "noimage.png"; // imagen por defecto
		    if (imgPart != null && imgPart.getSize() > 0)
		        img = handleImagePost(nickname, imgPart);

		    switch (request.getParameter("rol")) {
				case "asistente":
					handleAltaAsistentePost(
						request, 
						errores, 
						nickname, 
						request.getParameter("nombre"), 
						request.getParameter("mail"), 
						request.getParameter("password"), 
						img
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
						img
					);
					break;
			}
		    request.getSession(false).setAttribute("img", img);
		} catch (UsuarioExistenteExcepcion e) {
		    errores.put("nickname", "El nombre de usuario ya está en uso.");
		} catch (MailExistenteExcepcion e) {
		    errores.put("mail", "El correo electrónico ya está registrado.");
		}

		if (!errores.isEmpty()) {
		    mostrarErrores(request, response, errores);
		    return;
		}

		DTUsuario nuevoUsuario = controladorUsuario.getUsuario(nickname);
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
		request.setAttribute("instituciones", ctrlPatInst.obtenerInstituciones());
		request.getRequestDispatcher("/WEB-INF/usuarios/altaUsuario.jsp").forward(request, response);
	}

	private void setSession(DTUsuario nuevoUsuario, HttpSession sesion) {
		if(nuevoUsuario instanceof DTAsistente)
			sesion.setAttribute("rol", "asistente");
		else 
			sesion.setAttribute("rol", "organizador");
		
		sesion.setAttribute("nickname",nuevoUsuario.getNickname());
		sesion.setAttribute("email",nuevoUsuario.getNickname());
	}

	private void handleAltaOrganizadorPost(HttpServletRequest request, Map<String, String> errores, String nickname,
			String nombre, String mail, String password, String img)
			throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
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
			
	    controladorUsuario.altaDeOrganizador(nickname, nombre, mail, password, descripcion, webSite, img);
	}

	private void handleAltaAsistentePost(HttpServletRequest request, Map<String, String> errores, String nickname,
			String nombre, String mail, String password, String img)
			throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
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
			boolean existe = ctrlPatInst.obtenerInstituciones().stream().anyMatch(i -> i.getNombre().equals(institucionNombre));
			if (!existe)
				errores.put("institucion", "La institución seleccionada no existe.");
		}
		

		if (!errores.isEmpty())
			return;
		
		controladorUsuario.altaDeAsistente(
			nickname, 
			nombre, 
			mail, 
			password, 
			apellido, 
			fechaNac,
			institucionNombre, 
			img
		);
	}

	private String handleImagePost(String nickname, Part imgPart) throws IOException {
		String fileName = Paths.get(imgPart.getSubmittedFileName()).getFileName().toString();
		String fileExtension = fileName.substring(fileName.lastIndexOf("."));
		String newFileName = nickname + fileExtension; // nombre único
		String uploadDir = getServletContext().getRealPath("/media/");
		File uploadFolder = new File(uploadDir);
		
		if (!uploadFolder.exists()) 
			uploadFolder.mkdirs();
		
		imgPart.write(uploadDir + newFileName);
		return newFileName;
	}

	private void handleLoginPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		DTUsuario usuario = null;
		switch (request.getParameter("identificador")) {
			case "mail":
				usuario = controladorUsuario.getUsuarioPorMail(request.getParameter("valorIdentificador"));
				if(usuario == null) {
					setErrorEnSession(request, response, "No existe un usuario con mail " + request.getParameter("valorIdentificador"));
					return;
				}
				break;
			case "nickname":
				usuario = controladorUsuario.getUsuario(request.getParameter("valorIdentificador"));
				if(usuario == null) {
					setErrorEnSession(request, response, "No existe un usuario con nickname " + request.getParameter("valorIdentificador"));
					return;
				}
				break;
			default:
				setErrorEnSession(request, response, "Error en el identificador");
				return;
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

	private void authenticateUser(HttpServletRequest request, HttpServletResponse response, DTUsuario usuario) throws IOException {
		if (!usuario.getPassword().equals(request.getParameter("contraseña"))) {
			response.sendRedirect(request.getContextPath() + "/eventos?err=" + URLEncoder.encode("Contraseña incorrecta", "UTF-8"));
			return;
		}
		
		HttpSession sesion = request.getSession(false);
		
		if(usuario instanceof DTOrganizador)
			sesion.setAttribute("rol", "organizador");
		
		if(usuario instanceof DTAsistente)
			sesion.setAttribute("rol", "asistente"); 
		
		sesion.setAttribute("nickname", usuario.getNickname());
		sesion.setAttribute("email", usuario.getMail());
		sesion.setAttribute("img", usuario.getImg());
		
		response.sendRedirect(request.getContextPath() + "/home");
	}
	
}
