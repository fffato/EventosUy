
	package com.eventosuy.controllers;
	import jakarta.servlet.ServletException;
	import jakarta.servlet.annotation.MultipartConfig;
	import jakarta.servlet.annotation.WebServlet;
	import jakarta.servlet.http.HttpServlet;
	import jakarta.servlet.http.HttpServletRequest;
	import jakarta.servlet.http.HttpServletResponse;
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
	import datatypes.DTAsistente;
	import datatypes.DTEdicion;
	import datatypes.DTEdicionExtendido;
	import datatypes.DTOrganizador;
	import datatypes.DTRegistro;
	import datatypes.DTTipoRegistro;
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
    private ControladorUsuario cu = factory.getControladorUsuario();
    private ControladorEvento ce = factory.getControladorEventoImpl();

    public UsuariosServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        DTUsuario usuarioSesion = (DTUsuario) request.getSession().getAttribute("usuarioLogueado");

        // --- Alta de usuario ---
        if ("alta".equals(action)) {
            request.getRequestDispatcher("/WEB-INF/usuarios/altaUsuario.jsp").forward(request, response);
            return;
        }


        // --- Cerrar sesión ---
        if ("logout".equals(action)) {
            request.getSession().invalidate();
            response.sendRedirect("usuarios");
            return;
        }

        // --- Editar perfil ---
	  
        // Verificar si se quiere editar

        String nicknameEditar = request.getParameter("editar");
        if (nicknameEditar != null && usuarioSesion != null &&
                nicknameEditar.equals(usuarioSesion.getNickname())) {

            DTUsuario usuarioEditar = cu.getUsuario(nicknameEditar);
            if (usuarioEditar == null) usuarioEditar = usuarioSesion;

            request.setAttribute("usuarioEditar", usuarioEditar);
            request.getRequestDispatcher("/WEB-INF/usuarios/editarPerfil.jsp").forward(request, response);
            return;
        }
        

        // --- Listado de usuarios ---
        try {
            CargadorDatosPrueba datos = new CargadorDatosPrueba("datos-prueba-tarea2p2-csv-v1_1/2025", true);
            datos.cargarTareaUnoEntregaTres();
        } catch (Exception e) {
            // ignorar si ya estan cargados
        }

        Map<String, DTUsuario> usuarios = cu.Listar();
        Map<Integer, DTTipoRegistro> tiposRegistro = ce.getTodosTipoRegistro();
        Map<String, List<DTRegistro>> registrosPorAsistente = new HashMap<>();
        Map<String, List<DTEdicionExtendido>> edicionesPorOrganizador = new HashMap<>();
        Map<String, DTEdicion> todasEdiciones = ce.getTodosEdiciones();

        for (DTUsuario usuario : usuarios.values()) {
            if (usuario instanceof DTAsistente asistente) {
                registrosPorAsistente.put(asistente.getNickname(), cu.getRegistrosAsistente(asistente.getNickname()));
            } else if (usuario instanceof DTOrganizador org) {
                List<DTEdicionExtendido> ediciones = new ArrayList<>();
                for (String nombreEd : org.getEdiciones()) {
                    DTEdicionExtendido ed = cu.ObtenerDTExtendidoEdicion(nombreEd);
                    if (ed != null && (ed.getEstado() == EstadoEdicion.ACEPTADA ||
                            (usuarioSesion != null &&
                             (usuarioSesion.getNickname().equals(org.getNickname()) ||
                              usuarioSesion.getMail().equalsIgnoreCase(org.getMail()))))) {
                        ediciones.add(ed);
                    }
                }
                edicionesPorOrganizador.put(org.getNickname(), ediciones);
            }
        }
        //--------------JOSE-----------------------------
        if("registros".equals(action)) {
        	request.setAttribute("usuarios", usuarios);
            request.setAttribute("registrosPorAsistente", registrosPorAsistente);
            request.setAttribute("tiposRegistro", tiposRegistro);
            request.setAttribute("edicionesPorOrganizador", edicionesPorOrganizador);
            request.setAttribute("TodasEdiciones", todasEdiciones);
            //si quiero probar con asistente descomento esta
            /*request.getSession().setAttribute("rol", "Asistente");
            request.getSession().setAttribute("nickname", "sofirod");
            */
            //si quiero probar con organizador descomento esta
            request.getSession().setAttribute("rol", "Organizador");
            request.getSession().setAttribute("nickname", "imm");
            
            request.getRequestDispatcher("/WEB-INF/usuarios/consultaRegistros.jsp").forward(request, response);
            
            return;
        }
        
        //--------------------JOSE-------------------------------

        request.setAttribute("usuarios", usuarios);
        request.setAttribute("registrosPorAsistente", registrosPorAsistente);
        request.setAttribute("tiposRegistro", tiposRegistro);
        request.setAttribute("edicionesPorOrganizador", edicionesPorOrganizador);
        request.setAttribute("TodasEdiciones", todasEdiciones);

        request.getRequestDispatcher("/WEB-INF/usuarios/usuarios.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        DTUsuario usuarioSesion = (DTUsuario) request.getSession().getAttribute("usuarioLogueado");

        // Alta de usuario 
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

            // Validaciones
            if (nickname == null || nickname.isBlank()) errores.put("nickname", "Debe ingresar un nickname.");
            if (nombre == null || nombre.isBlank()) errores.put("nombre", "Debe ingresar un nombre.");
            if (mail == null || mail.isBlank()) errores.put("mail", "Debe ingresar un correo electrónico.");
            if (password == null || password.isBlank()) errores.put("password", "Debe ingresar una contraseña.");
            if (!Objects.equals(password, passwordConfirm)) errores.put("passwordConfirm", "Las contraseñas no coinciden.");
            if (rol == null || rol.isEmpty()) errores.put("rol", "Debe seleccionar un tipo de usuario.");

            try {
                if ("asistente".equals(rol)) {
                    String apellido = request.getParameter("apellido");
                    String fechaNacStr = request.getParameter("fechaNac");
                    LocalDate fechaNac = null;
                    try { fechaNac = LocalDate.parse(fechaNacStr); } 
                    catch (DateTimeParseException e) { errores.put("fechaNac", "Fecha inválida."); }

                    if (errores.isEmpty()) {
                        cu.AltaDeAsistente(nickname, nombre, mail, password, apellido, fechaNac, null, "default.png");
                    }
                } else if ("organizador".equals(rol)) {
                    String descripcion = request.getParameter("descripcion");
                    String webSite = request.getParameter("webSite");
                    if (webSite != null && !webSite.isBlank() &&
                            !webSite.matches("^[\\w\\-]+(\\.[\\w\\-]+)+(/.*)?$")) {
                            errores.put("webSite", "Debe ingresar un sitio web válido (ej: example.com o www.example.com).");
                        }
                    if (errores.isEmpty()) {
                        cu.AltaDeOrganizador(nickname, nombre, mail, password, descripcion, webSite, "default.png");
                    }
                }
            } catch (UsuarioExistenteExcepcion e) { errores.put("nickname", "El nombre de usuario ya está en uso."); }
            catch (MailExistenteExcepcion e) { errores.put("mail", "El correo electrónico ya está registrado."); }
            catch (Exception e) { errores.put("general", "Error al registrar usuario: " + e.getMessage()); }

            if (!errores.isEmpty()) {
                request.setAttribute("errores", errores);
                request.getRequestDispatcher("/WEB-INF/usuarios/altaUsuario.jsp").forward(request, response);
                return;
            }

            DTUsuario nuevoUsuario = cu.getUsuario(nickname);
            request.getSession().setAttribute("usuarioLogueado", nuevoUsuario);
            response.sendRedirect("usuarios");
            return;
        }
        
        

        // --- Modificar perfil ---
        if (usuarioSesion != null) {
            String nombre = request.getParameter("nombre");
            if (nombre == null || nombre.isBlank()) nombre = usuarioSesion.getNombre();

            String password = request.getParameter("password");
            if (password == null || password.isBlank()) password = usuarioSesion.getPassword();

           
            Part imgPart = request.getPart("img");
            String img = usuarioSesion.getImg(); // Mantener imagen previa si no se sube nueva
            if (imgPart != null && imgPart.getSize() > 0) {
                String fileName = Paths.get(imgPart.getSubmittedFileName()).getFileName().toString();
                String uploadPath = getServletContext().getRealPath("/media/") + fileName;
                imgPart.write(uploadPath);
                img = fileName; // guardo solo el nombre del archivo
            }


            if (usuarioSesion instanceof DTAsistente asistente) {
                String apellido = request.getParameter("apellido");
                if (apellido == null || apellido.isBlank()) apellido = asistente.getApellido();

                String fechaNacStr = request.getParameter("fechaNac");
                LocalDate fechaNac = asistente.getFechaNac();
                if (fechaNacStr != null && !fechaNacStr.isEmpty()) {
                    try { fechaNac = LocalDate.parse(fechaNacStr); }
                    catch (DateTimeParseException e) { fechaNac = asistente.getFechaNac(); }
                }

                cu.ModificarAsistente(asistente.getNickname(), nombre, password, apellido, fechaNac, img);

            } else if (usuarioSesion instanceof DTOrganizador org) {
                String descripcion = request.getParameter("descripcion");
                if (descripcion == null || descripcion.isBlank()) descripcion = org.getDescripcion();

                String webSite = request.getParameter("webSite");
                if (webSite == null || webSite.isBlank()) webSite = org.getWebSite();

                cu.ModificarOrganizador(org.getNickname(), nombre, password, descripcion, webSite, img);
            }

            usuarioSesion = cu.getUsuario(usuarioSesion.getNickname());
            request.getSession().setAttribute("usuarioLogueado", usuarioSesion);
            response.sendRedirect("usuarios");
        } else {
            response.sendRedirect("usuarios");
        }
    }
}
