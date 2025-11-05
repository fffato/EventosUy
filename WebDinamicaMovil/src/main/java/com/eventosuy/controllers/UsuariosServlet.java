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
import publisher.DtOrganizador;
import publisher.DtRegistro;
import publisher.DtTipoRegistro;
import publisher.DtUsuario;
import publisher.EstadoEdicion;
import publisher.EventoPublisher;
import publisher.EventoPublisherService;
import publisher.PatrocinioInstitucionPublisher;
import publisher.PatrocinioInstitucionPublisherService;
import publisher.UsuarioPublisher;
import publisher.UsuarioPublisherService;


@WebServlet("/usuarios")
@MultipartConfig
public class UsuariosServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private EventoPublisherService service = new EventoPublisherService();
	private EventoPublisher eventoPublisher = service.getEventoPublisherPort();
	private UsuarioPublisherService serviceU= new UsuarioPublisherService();
	private UsuarioPublisher usuarioPublisher =  serviceU.getUsuarioPublisherPort();
	private PatrocinioInstitucionPublisherService serviceP = new PatrocinioInstitucionPublisherService();
	private PatrocinioInstitucionPublisher patrocinioInstiPublisher = serviceP.getPatrocinioInstitucionPublisherPort();

	
	public UsuariosServlet() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		

		String loggedUserNickname = (String) request.getSession(false).getAttribute("nickname");

		if(loggedUserNickname.equals(""))
			request.getRequestDispatcher("/WEB-INF/usuarios/inicioSesion.jsp").forward(request, response);
		
		switch (request.getParameter("action")) {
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
		List<DtUsuario> usuarioslist = usuarioPublisher.listar().getItem();
		Map<String, DtUsuario> usuarios = new HashMap<>();
		for(DtUsuario u : usuarioslist){
			usuarios.put(u.getNickname(), u);
		}
		
		List<DtTipoRegistro>tiposRegistrolist = eventoPublisher.getTodosTipoRegistro().getItem();
		Map<Integer, DtTipoRegistro> tiposRegistro = new HashMap<>();
		for(DtTipoRegistro t : tiposRegistrolist){
			tiposRegistro.put(t.getId(), t);
		}
		
		Map<String, List<DtRegistro>> registrosPorAsistente = new HashMap<>();
		
		Map<String, List<DtEdicionExtendido>> edicionesPorOrganizador = new HashMap<>();
		List<DtEdicion>todasEdicioneslist = eventoPublisher.getTodosEdiciones().getItem();
		Map<String, DtEdicion> todasEdiciones = new HashMap<>();
		for(DtEdicion e : todasEdicioneslist){
			todasEdiciones.put(e.getNombre(), e);
		}
		for (DtUsuario usuario : usuarios.values()) {
			if (usuario instanceof DtAsistente asistente) {
				registrosPorAsistente.put(asistente.getNickname(),
						usuarioPublisher.getRegistrosAsistente(asistente.getNickname()).getItem());
			} else if (usuario instanceof DtOrganizador org) {
				List<DtEdicionExtendido> ediciones = new ArrayList<>();
				for (String nombreEd : org.getNombreEdiciones()) {
					DtEdicionExtendido ed = eventoPublisher.obtenerDTExtendidoEdicion(nombreEd);
					if ((ed.getEstado() == EstadoEdicion.ACEPTADA
							|| (loggedUserNickname != null && loggedUserNickname.equals(org.getNickname())))) {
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
		String action = request.getParameter("action");

		switch (action) {
			case "login":
				handleLoginPost(request, response);
				return;
			case "confirmarAsistencia":
				int idReg = Integer.parseInt(request.getParameter("idRegistro"));
				try {
					eventoPublisher.marcarAsistencia(idReg, true);
					
					response.sendRedirect(request.getContextPath()+"/usuarios?action=registros");
					return;
				}catch(IllegalArgumentException e) {
					
					return;
				}
		}
	}

	private void handleLoginPost(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {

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

		authenticateUser(request, response, usuario);
	}

	private void setErrorEnSession(HttpServletRequest request, HttpServletResponse response, String msgError)
			throws IOException, ServletException {
		String msgErrorEncoded = URLEncoder.encode(msgError, "UTF-8");
		response.sendRedirect(request.getContextPath() + "/usuarios?err=" + msgErrorEncoded);
	}

	private void authenticateUser(HttpServletRequest request, HttpServletResponse response, DtUsuario usuario)
			throws IOException {
		if (!usuario.getPassword().equals(request.getParameter("password"))) {
			response.sendRedirect(
					request.getContextPath() + "/usuarios?err=" + URLEncoder.encode("Contraseña incorrecta", "UTF-8"));
			return;
		}
		if (usuario instanceof DtOrganizador) {
			response.sendRedirect(request.getContextPath() + "/usuarios?err="
					+ URLEncoder.encode("El usuario no es un asistente", "UTF-8"));
			return;
		}

		HttpSession sesion = request.getSession(false);
		
		if(usuario instanceof DtOrganizador)
			sesion.setAttribute("rol", "organizador");
		
		if (usuario instanceof DtAsistente) {
			sesion.setAttribute("rol", "asistente");
			sesion.setAttribute("nickname", usuario.getNickname());
			sesion.setAttribute("email", usuario.getMail());
			sesion.setAttribute("img", usuario.getImg());

			response.sendRedirect(request.getContextPath() + "/eventos");
		}

	}

}
