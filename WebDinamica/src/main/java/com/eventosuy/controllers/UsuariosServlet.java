package com.eventosuy.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

import datatypes.DTUsuario;
import logica.Factory;
import persistencia.CargadorDatosPrueba;
import logica.ControladorUsuario;
import logica.ControladorEvento;
import datatypes.DTAsistente;
import datatypes.DTEdicion;
import datatypes.DTEdicionExtendido;
import datatypes.DTOrganizador;
import datatypes.DTRegistro;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Servlet implementation class UsuariosServlet
 */
@WebServlet("/usuarios")
public class UsuariosServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Factory factory = Factory.getInstance();
	ControladorUsuario cu = factory.getControladorUsuario();
	ControladorEvento ce = factory.getControladorEventoImpl();

	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UsuariosServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        CargadorDatosPrueba datos = new CargadorDatosPrueba("datos-prueba-tarea2p2-csv-v1_0/2025", true);
        datos.cargarTareaUnoEntregaTres();

        Map<String, DTUsuario> usuarios = cu.Listar();

        // maps auxiliares
        Map<String, List<DTRegistro>> registrosPorAsistente = new HashMap<>();
        Map<String, List<DTEdicionExtendido>> edicionesPorOrganizador = new HashMap<>();

        for (DTUsuario usuario : usuarios.values()) {
            if (usuario instanceof DTAsistente asistente) {
                List<DTRegistro> registros = cu.getRegistrosAsistente(asistente.getNickname());
                registrosPorAsistente.put(asistente.getNickname(), registros);
            } else if (usuario instanceof DTOrganizador organizador) {
                List<DTEdicionExtendido> ediciones = new ArrayList<>();
                for (String nombreEd : organizador.getEdiciones()) {
                    DTEdicionExtendido ed = cu.ObtenerDTExtendidoEdicion(nombreEd);
                    if (ed != null) {
                        ediciones.add(ed);
                    }
                }
                edicionesPorOrganizador.put(organizador.getNickname(), ediciones);
            }
        }

        request.setAttribute("usuarios", usuarios);
        request.setAttribute("registrosPorAsistente", registrosPorAsistente);
        request.setAttribute("edicionesPorOrganizador", edicionesPorOrganizador);

        request.getRequestDispatcher("/WEB-INF/usuarios/usuarios.jsp").forward(request, response);
    }


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
