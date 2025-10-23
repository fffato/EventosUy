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
		request.getRequestDispatcher("/WEB-INF/usuarios/inicioSesion.jsp").forward(request, response);
		switch (request.getParameter("accion")) {
		
		case "logout":
			handleLogout(request, response);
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

	
	private void handleLogout(HttpServletRequest request, HttpServletResponse response) throws IOException {
		HttpSession sesion = request.getSession(false);
		if (sesion != null) {
		    sesion.invalidate();
		}

		// Redirige al HomeServlet,y le crea sesion de visitante nuevamente
		response.sendRedirect(request.getContextPath() + "/home");
	}

	

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	String accion = request.getParameter("accion");

    	switch (accion) { 
    		case "login":
    			handleLoginPost(request, response);
    			return;
    		
    		}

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
