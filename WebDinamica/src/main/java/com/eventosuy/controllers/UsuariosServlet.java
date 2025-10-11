package com.eventosuy.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;


import java.io.IOException;
import java.util.Map;
import java.util.Objects;

import datatypes.DTUsuario;
import datatypes.EstadoEdicion;
import logica.Factory;
import persistencia.CargadorDatosPrueba;
import logica.ControladorUsuario;
import logica.ControladorEvento;
import logica.ControladorPatrocinioInstitucion;
import datatypes.DTAsistente;
import datatypes.DTEdicion;
import datatypes.DTEdicionExtendido;
import datatypes.DTOrganizador;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;
import datatypes.DTInstitucion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import excepciones.MailExistenteExcepcion;
import excepciones.UsuarioExistenteExcepcion;

@WebServlet("/usuarios")
@MultipartConfig
public class UsuariosServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private Factory factory = Factory.getInstance();
    private ControladorUsuario controladorUsuario = factory.getControladorUsuario();
    private ControladorEvento ce = factory.getControladorEventoImpl();
    private ControladorPatrocinioInstitucion cpi = factory.getControladorPatrocinioInstitucion();

    public UsuariosServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String loggedUserNickname = (String) request.getSession(false).getAttribute("nickname");

        switch (request.getParameter("action")) {
        	case "alta":
        		handleAltaUsuario(request, response);
        		return;
        	case "logout":
        		handleLogout(request, response);
        		return;
        	case "editar":
        		handleEditar(request, response);
        		return;
        	case "consultaUsuarios":
        		obtenerDetallesUsuarios(request, loggedUserNickname);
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

        for (DTUsuario usuario : usuarios.values()) {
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
	}

	private void handleEditar(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setAttribute("usuarioEditar", request.getSession(false).getAttribute("nickname"));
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
		List<DTInstitucion> instituciones = cpi.obtenerInstituciones();
		request.setAttribute("instituciones", instituciones);

		request.getRequestDispatcher("/WEB-INF/usuarios/altaUsuario.jsp").forward(request, response);
	}

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	String action = request.getParameter("action");
    	String accionFromForm = request.getParameter("accion");
    	 
    	if ("login".equals(accionFromForm)) {
    		String nickname_email= (String) request.getParameter("nickameEmail");
    		String contrasena = (String) request.getParameter("contraseña");
    		System.out.println(nickname_email);
    		DTUsuario usuariologin = controladorUsuario.getUsuario(nickname_email);
    		if(usuariologin == null) {
    			
    			System.out.println("vacio por nick");
    		}
    		DTUsuario usuario = controladorUsuario.getUsuarioPorMail(nickname_email);
    		if(usuario == null) {
    			System.out.println("vacio por mail");
    		}
    		
    		
    		if (controladorUsuario.getUsuario(nickname_email) != null) {
    			usuariologin =  controladorUsuario.getUsuario(nickname_email);
    		}else if (controladorUsuario.getUsuarioPorMail(nickname_email) != null) {
    				usuariologin = controladorUsuario.getUsuario(nickname_email);
    		}else {
    				//usuario ingresado no existe 
    			}
    		if (usuariologin != null) {
    			System.out.println(usuariologin.getPassword());
    			if((usuariologin.getPassword()).equals(contrasena) ) {
    				HttpSession sesion = request.getSession(false);
    				if(usuariologin instanceof DTOrganizador)
    					sesion.setAttribute("rol", "organizador");
    				
    				if(usuariologin instanceof DTAsistente)
    					sesion.setAttribute("rol", "asistente"); 
    				
    			
    	            sesion.setAttribute("nickname", usuariologin.getNickname());
    	            sesion.setAttribute("email", usuariologin.getMail());

    	            response.sendRedirect(request.getContextPath() + "/home");
    	            		
    			}
    				
    		}
    		
    		
    		return;
    	}

        DTUsuario usuarioSesion = (DTUsuario) request.getSession().getAttribute("usuarioLogueado");

        // --- Alta de usuario ---
        if ("alta".equals(action)) {
            Map<String, String> errores = new HashMap<>();
            Map<String, String[]> formData = request.getParameterMap();
            request.setAttribute("formData", formData);

            String nickname = request.getParameter("nickname");
            String nombre = request.getParameter("nombre");
            String mail = request.getParameter("mail");
            String password = request.getParameter("password");
            String passwordConfirm = request.getParameter("passwordConfirm");
            String rol = request.getParameter("rol");

            // Validaciones básicas
            if (nickname == null || nickname.isBlank()) errores.put("nickname", "Debe ingresar un nickname.");
            if (nombre == null || nombre.isBlank()) errores.put("nombre", "Debe ingresar un nombre.");
            if (mail == null || mail.isBlank()) errores.put("mail", "Debe ingresar un correo electrónico.");
            if (password == null || password.isBlank()) errores.put("password", "Debe ingresar una contraseña.");
            if (!Objects.equals(password, passwordConfirm))
                errores.put("passwordConfirm", "Las contraseñas no coinciden.");
            if (rol == null || rol.isEmpty()) errores.put("rol", "Debe seleccionar un tipo de usuario.");

            try {
                // --- Imagen ---
                Part imgPart = request.getPart("img");
                String img = "default.png"; // imagen por defecto
                if (imgPart != null && imgPart.getSize() > 0) {
                    String fileName = Paths.get(imgPart.getSubmittedFileName()).getFileName().toString();
                    String fileExtension = fileName.substring(fileName.lastIndexOf("."));
                    String newFileName = nickname + fileExtension; // nombre único
                    String uploadDir = getServletContext().getRealPath("/media/");
                    java.io.File uploadFolder = new java.io.File(uploadDir);
                    if (!uploadFolder.exists()) uploadFolder.mkdirs();
                    imgPart.write(uploadDir + newFileName);
                    img = newFileName;
                }

                if ("asistente".equals(rol)) {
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
                        boolean existe = cpi.obtenerInstituciones().stream()
                                .anyMatch(i -> i.getNombre().equals(institucionNombre));
                        if (!existe) {
                            errores.put("institucion", "La institución seleccionada no existe.");
                        }
                    }

                    if (errores.isEmpty()) {
                        controladorUsuario.altaDeAsistente(nickname, nombre, mail, password, apellido, fechaNac,
                                institucionNombre, img);
                    }

                } else if ("organizador".equals(rol)) {
                    String descripcion = request.getParameter("descripcion");
                    String webSite = request.getParameter("webSite");
                    if (webSite != null && !webSite.isBlank() &&
                            !webSite.matches("^[\\w\\-]+(\\.[\\w\\-]+)+(/.*)?$")) {
                        errores.put("webSite", "Debe ingresar un sitio web válido (ej: example.com o www.example.com).");
                    }
                    if (errores.isEmpty()) {
                        controladorUsuario.altaDeOrganizador(nickname, nombre, mail, password, descripcion, webSite, img);
                    }
                }

            } catch (UsuarioExistenteExcepcion e) {
                errores.put("nickname", "El nombre de usuario ya está en uso.");
            } catch (MailExistenteExcepcion e) {
                errores.put("mail", "El correo electrónico ya está registrado.");
            } catch (Exception e) {
                errores.put("general", "Error al registrar usuario: " + e.getMessage());
            }

            // --- Mostrar errores con Bootstrap ---
            if (!errores.isEmpty()) {
                StringBuilder alertHtml = new StringBuilder();
                alertHtml.append("<div class='alert alert-danger'><ul>");
                for (String msg : errores.values()) {
                    alertHtml.append("<li>").append(msg).append("</li>");
                }
                alertHtml.append("</ul></div>");
                request.setAttribute("alertaError", alertHtml.toString());

                request.setAttribute("errores", errores);
                request.setAttribute("instituciones", cpi.obtenerInstituciones());
                request.getRequestDispatcher("/WEB-INF/usuarios/altaUsuario.jsp").forward(request, response);
                return;
            }

            // --- Usuario registrado correctamente ---
            DTUsuario nuevoUsuario = controladorUsuario.getUsuario(nickname);
            HttpSession sesion = request.getSession(false);
            if(nuevoUsuario instanceof DTAsistente)
            	sesion.setAttribute("rol", "asistente");
            else 
            	sesion.setAttribute("rol", "organizador");
            
            sesion.setAttribute("nickname",nuevoUsuario.getNickname());
            sesion.setAttribute("email",nuevoUsuario.getNickname());
            
            	
            
            //request.getSession().setAttribute("usuarioLogueado", nuevoUsuario);
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }
        

        // --- Modificar perfil ---
        
        if (usuarioSesion != null) {
            String nombre = request.getParameter("nombre");
            if (nombre == null || nombre.isBlank()) nombre = usuarioSesion.getNombre();

            String password = request.getParameter("password");
            if (password == null || password.isBlank()) password = usuarioSesion.getPassword();

            Part imgPart = request.getPart("img");
            String img = usuarioSesion.getImg();
            if (imgPart != null && imgPart.getSize() > 0) {
                String fileName = Paths.get(imgPart.getSubmittedFileName()).getFileName().toString();
                String fileExtension = fileName.substring(fileName.lastIndexOf("."));
                String newFileName = usuarioSesion.getNickname() + fileExtension;
                String uploadDir = getServletContext().getRealPath("/media/");
                java.io.File uploadFolder = new java.io.File(uploadDir);
                if (!uploadFolder.exists()) uploadFolder.mkdirs();
                imgPart.write(uploadDir + newFileName);
                img = newFileName;
            }

            if (usuarioSesion instanceof DTAsistente asistente) {
                String apellido = request.getParameter("apellido");
                if (apellido == null || apellido.isBlank()) apellido = asistente.getApellido();

                String fechaNacStr = request.getParameter("fechaNac");
                LocalDate fechaNac = asistente.getFechaNac();
                if (fechaNacStr != null && !fechaNacStr.isEmpty()) {
                    try {
                        fechaNac = LocalDate.parse(fechaNacStr);
                    } catch (DateTimeParseException e) {
                        fechaNac = asistente.getFechaNac();
                    }
                }

                controladorUsuario.modificarAsistente(asistente.getNickname(), nombre, password, apellido, fechaNac, img);

            } else if (usuarioSesion instanceof DTOrganizador org) {
                String descripcion = request.getParameter("descripcion");
                if (descripcion == null || descripcion.isBlank()) descripcion = org.getDescripcion();

                String webSite = request.getParameter("webSite");
                if (webSite == null || webSite.isBlank()) webSite = org.getWebSite();

                controladorUsuario.modificarOrganizador(org.getNickname(), nombre, password, descripcion, webSite, img);
            }

            usuarioSesion = controladorUsuario.getUsuario(usuarioSesion.getNickname());
            request.getSession().setAttribute("usuarioLogueado", usuarioSesion);
            response.sendRedirect("usuarios");
        } else {
            response.sendRedirect("usuarios");
        }
    }
}
