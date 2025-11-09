package com.eventosuy.controllers;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import publisher.DtInstitucion;
import publisher.DtPatrocinio;
import publisher.EventoPublisher;
import publisher.EventoPublisherService;
import publisher.InstitucionYaExisteExcepcion_Exception;
import publisher.PatrocinioInstitucionPublisher;
import publisher.PatrocinioInstitucionPublisherService;


@WebServlet("/PatrociniosServlet")
@MultipartConfig
public class PatrociniosServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public PatrociniosServlet() {
        super();
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		EventoPublisherService eventoPublisherService = new EventoPublisherService();
		EventoPublisher eventoPublisher = eventoPublisherService.getEventoPublisherPort();
		
		PatrocinioInstitucionPublisherService patInstPublisherService = new PatrocinioInstitucionPublisherService();
		PatrocinioInstitucionPublisher patInstPublisher = patInstPublisherService.getPatrocinioInstitucionPublisherPort();
		
		List<String> categorias = eventoPublisher.getCategorias().getItem();
		request.setAttribute("categorias", categorias);
		List<DtInstitucion> instituciones = patInstPublisher.obtenerInstituciones().getItem();
		Map<Integer,List<DtPatrocinio>> mapInstitucionesPatrocinios = new HashMap<Integer,List<DtPatrocinio>>();
		
		for(DtInstitucion dtinstitucion: instituciones) {
			int id = dtinstitucion.getId();
			
			List<DtPatrocinio> patrocinios = patInstPublisher.obtenerPatrociniosIdInstitucion(id).getItem();
			mapInstitucionesPatrocinios.put(id, patrocinios);
		}
		
		request.setAttribute("mapPatrocinios",mapInstitucionesPatrocinios);
		request.setAttribute("instituciones",instituciones);
		request.getRequestDispatcher("/WEB-INF/instituciones/instituciones.jsp").forward(request, response);
	}
	

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		//final String DEFAULT_IMG = "noimage.png";
		
		PatrocinioInstitucionPublisherService patInstPublisherService = new PatrocinioInstitucionPublisherService();
		PatrocinioInstitucionPublisher patInstPublisher = patInstPublisherService
				.getPatrocinioInstitucionPublisherPort();

		String nombre = request.getParameter("nombre");
		String sitio = request.getParameter("sitio");
		String descripcion = request.getParameter("descripcion");
		Part imgPart = request.getPart("imagen");
		String img = "";
	
		
		boolean recibimosImagen = imgPart != null && imgPart.getSize() > 0;
		if (recibimosImagen) {
			img = Base64.getEncoder().encodeToString(imgPart.getInputStream().readAllBytes());
		}else {
		    // default base64 que vos generaste del png gris 128
		    img = "iVBORw0KGgoAAAANSUhEUgAAAI AAAACACAIAAADTED8xAAAAGXRFWHRTb2Z0d2FyZQB3d3cuaW5rc2NhcGUub3Jnm+48GgAAAFpJREFUeJztwTEBAAAAwqD1T20ND6AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD4BJppAAG/jGjNAAAAAElFTkSuQmCC".replace(" ","");
		}
		try {
			patInstPublisher.altaInstitucion(nombre, sitio, descripcion, img);
			response.sendRedirect(
					request.getContextPath() + "/PatrociniosServlet?succ=" + "Institucion creada exitosamente");
			return;
		} catch (InstitucionYaExisteExcepcion_Exception e) {
			response.sendRedirect(
					request.getContextPath() + "/PatrociniosServlet?err=" + "Ya existe una institucion con ese nombre");
		}

	}
	/*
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
	}*/

}
