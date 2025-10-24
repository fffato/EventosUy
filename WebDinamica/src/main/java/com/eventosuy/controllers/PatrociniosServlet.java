package com.eventosuy.controllers;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import datatypes.DTInstitucion;
import datatypes.DTPatrocinio;
import excepciones.InstitucionYaExisteExcepcion;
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
import logica.Factory;
import persistencia.CargadorDatosPrueba;


@WebServlet("/PatrociniosServlet")
@MultipartConfig
public class PatrociniosServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public PatrociniosServlet() {
        super();
       
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		CargadorDatosPrueba cargador = new CargadorDatosPrueba("datos-prueba-tarea2p2-csv-v1_1/2025",true);
	    cargador.cargarTareaUnoEntregaTres();
		Factory factory = Factory.getInstance();
	
		ControladorEvento cont = factory.getControladorEventoImpl();
		List<String> categorias = cont.getCategorias();
		request.setAttribute("categorias", categorias);
		
		ControladorPatrocinioInstitucion controladorP = factory.getControladorPatrocinioInstitucion();
		
		//if(request.getAttribute("action") == "consultarEdiciones") {
		List<DTInstitucion> instituciones = controladorP.obtenerInstituciones();
		Map<Integer,List<DTPatrocinio>> mapInstitucionesPatrocinios = new HashMap<Integer,List<DTPatrocinio>>();
		for(DTInstitucion dtinstitucion: instituciones) {
			int id = dtinstitucion.getId();
			List<DTPatrocinio> patrocinios = controladorP.obtenerPatrociniosIdInstitucion(id);
			mapInstitucionesPatrocinios.put(id, patrocinios);
		}
		request.setAttribute("mapPatrocinios",mapInstitucionesPatrocinios);
		request.setAttribute("instituciones",instituciones);
		request.getRequestDispatcher("/WEB-INF/instituciones/instituciones.jsp").forward(request, response);
		//}
		}
	

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		    String accion = request.getParameter("accion"); //con esto identifico la accion del form que me llemo al servlet
			Factory factory = Factory.getInstance();
			ControladorPatrocinioInstitucion controladorP = factory.getControladorPatrocinioInstitucion();
			ControladorEvento cont = factory.getControladorEventoImpl();
			String nombre = request.getParameter("nombre");
			String sitio = request.getParameter("sitio");
			String descripcion = request.getParameter("descripcion");
			Part imgPart = request.getPart("imagen");
		    String img = "noimage.png"; 
		    if (imgPart != null && imgPart.getSize() > 0)
		        img = handleImagePost(nombre, imgPart);
			                   
			
			try {
				//chequear tema imagen , ahora todas las que demos de alta a mano van a tener noimage
				controladorP.altaInstitucion(nombre, sitio, descripcion,img);
				/*
				HttpSession sesion = request.getSession(true);
				sesion.setAttribute("toastMessage", "✅ Institucion creada exitosamente.");
				sesion.setAttribute("toastType", "success");
				*/
				response.sendRedirect(request.getContextPath()+"/PatrociniosServlet?succ="+"Institucion creada exitosamente");
				return;
			} catch (InstitucionYaExisteExcepcion e) {
				/*
				HttpSession sesion = request.getSession(true);
				sesion.setAttribute("toastMessage", "Ya existe una institucion con ese nombre");
				sesion.setAttribute("toastType", "error");
				*/
			    response.sendRedirect(request.getContextPath()+"/PatrociniosServlet?err="+"Ya existe una institucion con ese nombre");
			}
			
			
			
	}
	private String handleImagePost(String nombreinstitucion, Part imgPart) throws IOException {
		String fileName = Paths.get(imgPart.getSubmittedFileName()).getFileName().toString();
		String fileExtension = fileName.substring(fileName.lastIndexOf("."));
		String newFileName = nombreinstitucion + fileExtension;
		String uploadDir = getServletContext().getRealPath("/media/");
		File uploadFolder = new File(uploadDir);
		
		if (!uploadFolder.exists()) 
			uploadFolder.mkdirs();
		
		imgPart.write(uploadDir + newFileName);
		return newFileName;
	}

}
