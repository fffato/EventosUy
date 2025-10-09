package com.eventosuy.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.*;

import datatypes.*;
import logica.ControladorUsuario;
import logica.ControladorEvento;
import logica.Factory;
import persistencia.CargadorDatosPrueba;
import datatypes.EstadoEdicion;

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

        // Simular sesión para usuario "imm"
        DTUsuario usuarioSesion = (DTUsuario) request.getSession().getAttribute("usuarioLogueado");
        if (usuarioSesion == null) {
            if (cu.Listar().isEmpty()) {
                CargadorDatosPrueba datos = new CargadorDatosPrueba(
                        "datos-prueba-tarea2p2-csv-v1_1/2025", true);
                datos.cargarTareaUnoEntregaTres();
            }
            usuarioSesion = cu.getUsuario("imm");
            if (usuarioSesion != null) {
                request.getSession().setAttribute("usuarioLogueado", usuarioSesion);
            }
        }

        // Verificar si se quiere editar
        String nicknameEditar = request.getParameter("editar");
        if (nicknameEditar != null && !nicknameEditar.isEmpty()) {
            if (usuarioSesion != null && usuarioSesion.getNickname().equals(nicknameEditar)) {
                DTUsuario usuarioEditar = cu.getUsuario(nicknameEditar);
                if (usuarioEditar != null) {
                    request.setAttribute("usuarioEditar", usuarioEditar);
                    request.getRequestDispatcher("/WEB-INF/usuarios/editarPerfil.jsp").forward(request, response);
                    return;
                }
            } else {
                response.sendRedirect("usuarios");
                return;
            }
        }

        // Mapas de datos
        Map<String, DTUsuario> usuarios = cu.Listar();
        Map<Integer, DTTipoRegistro> tiposRegistro = ce.getTodosTipoRegistro();
        Map<String, List<DTRegistro>> registrosPorAsistente = new HashMap<>();
        Map<String, List<DTEdicionExtendido>> edicionesPorOrganizador = new HashMap<>();
        Map<String, DTEdicion> TodasEdiciones = ce.getTodosEdiciones();

        for (DTUsuario usuario : usuarios.values()) {
            if (usuario instanceof DTAsistente asistente) {
                registrosPorAsistente.put(asistente.getNickname(), cu.getRegistrosAsistente(asistente.getNickname()));
            } else if (usuario instanceof DTOrganizador org) {
                List<DTEdicionExtendido> ediciones = new ArrayList<>();
                for (String nombreEd : org.getEdiciones()) {
                    DTEdicionExtendido ed = cu.ObtenerDTExtendidoEdicion(nombreEd);
                    if (ed != null) {
                        if (ed.getEstado() == EstadoEdicion.ACEPTADA ||
                                (usuarioSesion != null &&
                                        (usuarioSesion.getNickname().equals(org.getNickname()) ||
                                         usuarioSesion.getMail().equalsIgnoreCase(org.getMail())))) {
                            ediciones.add(ed);
                        }
                    }
                }
                edicionesPorOrganizador.put(org.getNickname(), ediciones);
            }
        }

        request.setAttribute("usuarios", usuarios);
        request.setAttribute("registrosPorAsistente", registrosPorAsistente);
        request.setAttribute("tiposRegistro", tiposRegistro);
        request.setAttribute("edicionesPorOrganizador", edicionesPorOrganizador);
        request.setAttribute("TodasEdiciones", TodasEdiciones);

        request.getRequestDispatcher("/WEB-INF/usuarios/usuarios.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        DTUsuario usuarioSesion = (DTUsuario) request.getSession().getAttribute("usuarioLogueado");

        if (usuarioSesion != null) {
            
            String nombre = request.getParameter("nombre");
            String password = request.getParameter("password");

            // Imagen
            Part imgPart = request.getPart("img");
            String img = usuarioSesion.getImg(); 
            if (imgPart != null && imgPart.getSize() > 0) {
                String fileName = Paths.get(imgPart.getSubmittedFileName()).getFileName().toString();
                String uploadPath = getServletContext().getRealPath("/media/") + fileName;
                imgPart.write(uploadPath);
                img = request.getContextPath() + "/media/" + fileName;
            }

           //Corroboro que no sobrescriba campos vacios
            if (nombre == null || nombre.isEmpty()) nombre = usuarioSesion.getNombre();
            if (password == null || password.isEmpty()) password = usuarioSesion.getPassword();

            if (usuarioSesion instanceof DTAsistente asistente) {
                String apellido = request.getParameter("apellido");
                String fechaNacStr = request.getParameter("fechaNac");
                LocalDate fechaNac = asistente.getFechaNac();
                if (fechaNacStr != null && !fechaNacStr.isEmpty()) {
                    fechaNac = LocalDate.parse(fechaNacStr);
                }
                if (apellido == null || apellido.isEmpty()) apellido = asistente.getApellido();

                cu.ModificarAsistente(asistente.getNickname(), nombre, password, apellido, fechaNac, img);

            } else if (usuarioSesion instanceof DTOrganizador org) {
                String descripcion = request.getParameter("descripcion");
                String webSite = request.getParameter("webSite");
                if (descripcion == null || descripcion.isEmpty()) descripcion = org.getDescripcion();
                if (webSite == null || webSite.isEmpty()) webSite = org.getWebSite();

                cu.ModificarOrganizador(org.getNickname(), nombre, password, descripcion, webSite, img);
            }

            // Actualiza la sesion
            usuarioSesion = cu.getUsuario(usuarioSesion.getNickname());
            request.getSession().setAttribute("usuarioLogueado", usuarioSesion);

            response.sendRedirect("usuarios");
        } else {
            response.sendRedirect("usuarios");
        }
    }
}
