package persistencia;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import datatypes.DTEvento;
import datatypes.DTInstitucion;
import datatypes.DTPatrocinio;
import datatypes.DTTipoRegistro;
import datatypes.EstadoEdicion;
import datatypes.EstadoEvento;
import datatypes.NivelPatrocinio;
import excepciones.AsistenteYaEstaRegistradoException;
import excepciones.CostoExcedidoException;
import excepciones.InstitucionYaExisteExcepcion;
import excepciones.MailExistenteExcepcion;
import excepciones.NoHayCuposTipoRegistroException;
import excepciones.NombreCategoriaExistenteException;
import excepciones.NombreEdicionYaExiste;
import excepciones.NombreEventoExistenteException;
import excepciones.NombreTipoDeRegistroParaEdicionExistenteException;
import excepciones.PatrocinioYaExiste;
import excepciones.UsuarioExistenteExcepcion;
import logica.ControladorPatrocinioInstitucion;
import logica.ControladorUsuario;
import logica.EventoPublisher;
import logica.Factory;
import logica.ManejadorEdicion;
import logica.ManejadorEvento;
import logica.ManejadorRegistro;
import logica.ManejadorUsuario;

public class CargadorDatosPrueba {
	private String separador = ";";
	private final Factory factory;
	private final String prefijoTareaUno;

	private final Map<String, Map<String, String>> categorias;
	private final Map<String, Map<String, String>> eventos;
	private final Map<String, Map<String, String>> usuarios;
	private final Map<String, Map<String, String>> asistentes;
	private final Map<String, Map<String, String>> organizadores;
	private final Map<String, Map<String, String>> ediciones;
	private final Map<String, Map<String, String>> patrocinios;
	private final Map<String, Map<String, String>> instituciones;
	private final Map<String, Map<String, String>> tiposRegistro;
	private final Map<String, Map<String, String>> registros;
	private final Map<String, Map<String, String>> seguidos;
	private boolean callAsLibrary;
	private final String carpetaImagenes = "/persistencia/datos-prueba-tarea3-img-v1_0/";

	public CargadorDatosPrueba(String prefijo, boolean callAsLibrary) {
		this.callAsLibrary = callAsLibrary;
		this.factory = Factory.getInstance();
		this.prefijoTareaUno = prefijo;

		this.categorias = this.leerCSV(this.prefijoTareaUno + "Categorias.csv");
		this.eventos = this.leerCSV(this.prefijoTareaUno + "Eventos.csv");
		this.ediciones = this.leerCSV(this.prefijoTareaUno + "EdicionesEventos.csv");
		this.usuarios = this.leerCSV(this.prefijoTareaUno + "Usuarios.csv");
		this.asistentes = this.leerCSV(this.prefijoTareaUno + "Usuarios-Asistentes.csv");
		this.organizadores = this.leerCSV(this.prefijoTareaUno + "Usuarios-Organizadores.csv");
		this.patrocinios = this.leerCSV(this.prefijoTareaUno + "Patrocinios.csv");
		this.instituciones = this.leerCSV(this.prefijoTareaUno + "Instituciones.csv");
		this.tiposRegistro = this.leerCSV(this.prefijoTareaUno + "TipoRegistro.csv");
		this.registros = this.leerCSV(this.prefijoTareaUno + "Registros.csv");
		this.seguidos = this.leerCSV(this.prefijoTareaUno + "SeguidoresSeguidos.csv");
	}

	public void cargarTareaUnoEntregaTres() {
		this.cargarCategorias();
		this.cargarInstituciones();
		this.cargarEventos();
		this.cargarUsuarios();
		this.cargarEdiciones();
		this.cargarTiposRegistro();
		this.cargarPatrocinios();
		this.cargarRegistros();
		this.cargarSeguidos();
	}

	private void cargarSeguidos() {
		for (Map<String, String> seguidor : this.seguidos.values())
			factory.getControladorUsuario().seguirUsuario(
				seguidor.get("NickNameSeguidor"), 
				seguidor.get("NickNameSeguido")
			);
	}

	private void cargarCategorias() {
		final String COL_NOMBRE = "Nombre";

		for (Map<String, String> entrada : this.categorias.values())
			try {
				factory.getControladorEventoImpl().altaDeCategoria(entrada.get(COL_NOMBRE));
			} catch (NombreCategoriaExistenteException e) {
				System.out.println("La categoria " + entrada.get(COL_NOMBRE) + " ya existe");
			}
	}

	private void cargarUsuarios() {
		Map<String, String> usuario;
		for (String refUsuario : this.usuarios.keySet()) {
			usuario = this.usuarios.get(refUsuario);
			if (usuario.get("Tipo").equals("A"))
				cargarAsistente(usuario, getAtributosAsistentePorRef(refUsuario));
			else
				cargarOrganizador(usuario, getAtributosOrganizadorPorRef(refUsuario));
		}
	}

	private Map<String, String> getAtributosAsistentePorRef(String ref) throws IllegalArgumentException {
		Map<String, String> atributos = this.asistentes.get(ref);
		if (atributos == null)
			throw new IllegalArgumentException("El Asistente con ref " + ref + " no existe");

		return atributos;
	}

	private Map<String, String> getAtributosOrganizadorPorRef(String ref) throws IllegalArgumentException {
		Map<String, String> atributos = this.organizadores.get(ref);
		if (atributos == null)
			throw new IllegalArgumentException("El Organizador con ref " + ref + " no existe");

		return atributos;
	}

	// Debe llamarse despues de
	// cargarInstituciones
	private void cargarAsistente(Map<String, String> asistente, Map<String, String> atribsParticulares) {
		ControladorUsuario controladorUsuario = this.factory.getControladorUsuario();
		String nombreInstitucion = null;
		String img;

		if (atribsParticulares.get("Institucion") != "")
			nombreInstitucion = atribsParticulares.get("Institucion");

		try {
			img = imagenABase64(asistente.get("Imagen"));
			controladorUsuario.altaDeAsistente(asistente.get("Nickname"), asistente.get("Nombre"),
					asistente.get("Correo"), asistente.get("Contraseña"), atribsParticulares.get("Apellido"),
					this.string2LocalDate(atribsParticulares.get("FechaNacimiento"), "/", "dd/mm/yyyy"),
					this.nombreInstitucionPorRef(nombreInstitucion), img);
		} catch (MailExistenteExcepcion e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		} catch (UsuarioExistenteExcepcion e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	private void cargarOrganizador(Map<String, String> organizador, Map<String, String> atribsParticulares) {
		ControladorUsuario controladorUsuario = this.factory.getControladorUsuario();
		String img;
		try {
			img = imagenABase64(organizador.get("Imagen"));
			controladorUsuario.altaDeOrganizador(organizador.get("Nickname"), organizador.get("Nombre"),
					organizador.get("Correo"), organizador.get("Contraseña"), atribsParticulares.get("Descripcion"),
					atribsParticulares.get("SitioWeb"), img);
		} catch (MailExistenteExcepcion e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		} catch (UsuarioExistenteExcepcion e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	private void cargarInstituciones() {
		ControladorPatrocinioInstitucion contrPatInst = this.factory.getControladorPatrocinioInstitucion();
		for (Map<String, String> institucion : this.instituciones.values())
			try {
				contrPatInst.altaInstitucion(institucion.get("Nombre"), institucion.get("SitioWeb"),
						institucion.get("Descripcion"), "" // ojo al piojo
				);
			} catch (InstitucionYaExisteExcepcion e) {
				System.out.println("Hay problemas con la institucion " + institucion.get("Nombre"));
				System.out.println(e.getMessage());
				e.printStackTrace();
			}
	}

	// Debe correrse luego de cargas las categorias
	private void cargarEventos() {
		EventoPublisher contrEvento = this.factory.getControladorEventoImpl();
		for (Map<String, String> evento : this.eventos.values()) {
			Set<String> nombreCategorias = nombreCategoriasFromRefList(evento.get("Categorias"));
			try {
				String img = imagenABase64(evento.get("Imagen"));
				contrEvento.altaDeEvento(
						evento.get("Nombre"), 
						evento.get("Descripcion"), 
						evento.get("Sigla"),
						this.string2LocalDate(evento.get("FechaAlta"), "/", "dd/mm/yyyy"), 
						nombreCategorias,
						img);
				
				if (evento.get("Finalizado").equalsIgnoreCase("si"))
					contrEvento.finalizarEvento(evento.get("Nombre"));
				
				for (int i = 0; i < Integer.valueOf(evento.get("Visitas")); i++)
					contrEvento.agregarVisita(evento.get("Nombre"));
			} catch (NombreEventoExistenteException e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			}
		}
	}

	private void cargarEdiciones() {
		EventoPublisher contrEvento = this.factory.getControladorEventoImpl();
		ManejadorEdicion manejadorEdicion = ManejadorEdicion.getInstance();
		for (Map<String, String> edicion : this.ediciones.values())
			try {
				DTEvento evento = contrEvento.consultaDeEvento(
						nombreEventoPorRef(edicion.get("Evento")));
				String img = imagenABase64(edicion.get("Imagen"));
				if (evento.getEstado() == EstadoEvento.FINALIZADO) {
					manejadorEdicion .crear(
							edicion.get("Nombre"), 
							edicion.get("Sigla"), 
							this.string2LocalDateTime(edicion.get("FechaInicio")), 
							this.string2LocalDateTime(edicion.get("FechaFin")), 
							edicion.get("Ciudad"), 
							edicion.get("Pais"), 
							this.nicknameUsuarioPorRef(edicion.get("Organizador")), 
							this.string2LocalDateTime(edicion.get("FechaAlta")),
							img, 
							edicion.get("Video"), 
							this.nombreEventoPorRef(edicion.get("Evento"))
						);

					ManejadorEvento.getInstance().agregarEdicionAEvento(
							this.nombreEventoPorRef(edicion.get("Evento")), 
							edicion.get("Nombre")
						);
					ManejadorUsuario.getInstance().agregarEdicionAOrganizador(
							this.nicknameUsuarioPorRef(edicion.get("Organizador")),
							edicion.get("Nombre")
						);
				} else {
				contrEvento.altaDeEdicion(this.nombreEventoPorRef(edicion.get("Evento")),
						this.nicknameUsuarioPorRef(edicion.get("Organizador")), edicion.get("Nombre"),
						edicion.get("Sigla"), edicion.get("Ciudad"), edicion.get("Pais"),
						this.string2LocalDateTime(edicion.get("FechaInicio")),
						this.string2LocalDateTime(edicion.get("FechaFin")),
						this.string2LocalDateTime(edicion.get("FechaAlta")),
						img, edicion.get("Video"));
				}

				// El estado por defecto es Ingresada
				if ("Aceptada".equals(edicion.get("Estado")))
					contrEvento.actualizarEstadoEdicion(edicion.get("Nombre"), EstadoEdicion.ACEPTADA);
				else if ("Rechazada".equals(edicion.get("Estado")))
					contrEvento.actualizarEstadoEdicion(edicion.get("Nombre"), EstadoEdicion.RECHAZADA);
			} catch (NombreEdicionYaExiste e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			}
	}

	private void cargarTiposRegistro() {
		EventoPublisher contrEvento = this.factory.getControladorEventoImpl();
		for (Map<String, String> tipoRegistro : this.tiposRegistro.values())
			try {
				contrEvento.altaDeTipoDeRegistro(tipoRegistro.get("Nombre"), tipoRegistro.get("Descripcion"),
						new BigDecimal(tipoRegistro.get("Costo")), Integer.parseInt(tipoRegistro.get("Cupo")),
						this.nombreEdicionPorRef(tipoRegistro.get("EdicionEvento")));
			} catch (NumberFormatException e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			} catch (NombreTipoDeRegistroParaEdicionExistenteException e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			}
	}

	private void cargarPatrocinios() {
		ControladorPatrocinioInstitucion contPatInst = this.factory.getControladorPatrocinioInstitucion();
		for (Map<String, String> patrocinio : this.patrocinios.values())
			try {
				contPatInst.altaPatrocinio(this.nombreEdicionPorRef(patrocinio.get("EdicionEvento")),
						(int) this.idInstitucionPorRef(patrocinio.get("Institucion")),
						this.string2NivelPatrocinio(patrocinio.get("Nivel")), new BigDecimal(patrocinio.get("Aporte")),
						this.idTipoRegistroPorRef(patrocinio.get("TipoRegistro")),
						this.string2LocalDate(patrocinio.get("fechaPatrocinio"), "/", "dd/mm/yyyy"),
						Integer.parseInt(patrocinio.get("cantidadRegistros")), patrocinio.get("codigoPatrocinio"),
						this.nombreInstitucionPorRef(patrocinio.get("Institucion")));
			} catch (CostoExcedidoException e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			} catch (PatrocinioYaExiste e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			}
		
	}

	private void cargarRegistros() {
		final String ASISTE  = "S";
		ManejadorRegistro mjdrRegistro = ManejadorRegistro.getInstance();
		EventoPublisher contrEvento = this.factory.getControladorEventoImpl();
		for (Map<String, String> registro : this.registros.values())
			try {
				if (registro.get("Patrocinio") == "")
					contrEvento.altaRegistroAEvento(this.nicknameUsuarioPorRef(registro.get("Usuario")),
							this.nombreEdicionPorRef(registro.get("EdicionEvento")),
							this.idTipoRegistroPorRef(registro.get("TipoRegistro")),
							this.string2LocalDateTime(registro.get("FechaRegistro")),
							new BigDecimal(registro.get("Costo")));
				else {
					contrEvento.altaRegistroAEventoPatrocinado(this.nicknameUsuarioPorRef(registro.get("Usuario")),
							this.nombreEdicionPorRef(registro.get("EdicionEvento")),
							this.idTipoRegistroPorRef(registro.get("TipoRegistro")),
							this.string2LocalDateTime(registro.get("FechaRegistro")),
							this.idPatrocinioPorRef(registro.get("Patrocinio")));
				}

				int idRegistro = 
						mjdrRegistro.getRegistroPorNombreEdicionYNicknameAsistente(
								nicknameUsuarioPorRef(registro.get("Usuario")), 
								nombreEdicionPorRef(registro.get("EdicionEvento"))
							).getId();
					contrEvento.marcarAsistencia(
							idRegistro, 
							registro.get("Asiste").equalsIgnoreCase(ASISTE)
						);
			} catch (NoHayCuposTipoRegistroException e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			} catch (AsistenteYaEstaRegistradoException e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			}
	}

	private int idPatrocinioPorRef(String refPatrocinio) {
		Map<String, String> entradaPatrocinio = this.patrocinios.get(refPatrocinio);
		ControladorPatrocinioInstitucion contrPatrInst = Factory.getInstance().getControladorPatrocinioInstitucion();
		DTPatrocinio patrocinio = contrPatrInst.obtenerPatrocinioPorInstitucionEvento(
				this.idInstitucionPorRef(entradaPatrocinio.get("Institucion")),
				this.nombreEdicionPorRef(entradaPatrocinio.get("EdicionEvento")));

		return patrocinio.getId();
	}

	private Set<String> nombreCategoriasFromRefList(String refs) {
		String[] refCategorias = refs.split(",");
		Set<String> nombreCategorias = new HashSet<>();
		for (String refCategoria : refCategorias)
			nombreCategorias.add(this.categoriaPorRef(refCategoria.trim()));
		return nombreCategorias;
	}

	private Map<String, Map<String, String>> leerCSV(String path) {
		Map<String, Map<String, String>> archivo = new HashMap<>();
		BufferedReader br;

		try {
			if (this.callAsLibrary) {
				InputStream is = CargadorDatosPrueba.class.getResourceAsStream(path);
				br = new BufferedReader(new InputStreamReader(is));
			} else {
				br = new BufferedReader(new FileReader(path));
			}
			String lineaCabezales = br.readLine();
			String[] cabezales = lineaCabezales.split(this.separador);

			String linea;
			String[] columnas;
			Map<String, String> entrada;
			while ((linea = br.readLine()) != null) {
				if ("".equals(linea)) // aparentemente esto es null-safe
					break;

				// El -1 viene de que queremos Strings vacios en caso de que
				// una fila tenga un campo vacio luego de un separador
				// ej : a;\n -> ["a", ""]
				columnas = linea.split(this.separador, -1);

				entrada = new HashMap<>();
				for (int i = 1; i < cabezales.length; i++)
					entrada.put(cabezales[i], columnas[i]);

				archivo.put(columnas[0], entrada);
			}
		} catch (IOException e) {
			System.out.println("Hay problemas abriendo el archivo: " + path);
			e.printStackTrace();
		}

		return archivo;
	}
	
	//---------------------CAMBIO PARA LAS IMAGENES-----------------------------------------
	private String imagenABase64(String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.equals("-"))
            return ""; // placeholder si no hay imagen

        try (InputStream is = CargadorDatosPrueba.class.getResourceAsStream(carpetaImagenes + nombreArchivo)) {
            if (is == null)
                throw new IllegalArgumentException("No se encontró la imagen: " + nombreArchivo);
            byte[] bytes = is.readAllBytes();
            return Base64.getEncoder().encodeToString(bytes);
        } catch (IOException e) {
            throw new RuntimeException("Error leyendo la imagen " + nombreArchivo, e);
        }
    }
	
//----------------------------------------------------------------------
	

	public static void printNestedMap(Map<String, Map<String, String>> data) {
		for (Map.Entry<String, Map<String, String>> outerEntry : data.entrySet()) {
			String outerKey = outerEntry.getKey();
			Map<String, String> innerMap = outerEntry.getValue();

			System.out.println("[" + outerKey + "]"); // clave principal
			for (Map.Entry<String, String> innerEntry : innerMap.entrySet()) {
				System.out.printf("   %-15s : %s%n", innerEntry.getKey(), innerEntry.getValue());
			}
			System.out.println(); // línea en blanco entre bloques
		}
	}

	private LocalDate string2LocalDate(String fecha, String separator, String format) {
		if (!format.contains("/"))
			throw new IllegalArgumentException("El formato es invalido, puede ser {yyyy/mm/dd, dd/mm/yyyy}");

		List<String> splitFecha = Arrays.asList(fecha.split(separator));
		List<String> splitFormat = Arrays.asList(format.split("/"));

		Integer anio = Integer.parseInt(splitFecha.get(splitFormat.indexOf("yyyy")));
		Integer mes = Integer.parseInt(splitFecha.get(splitFormat.indexOf("mm")));
		Integer dia = Integer.parseInt(splitFecha.get(splitFormat.indexOf("dd")));

		return LocalDate.of(anio, Month.of(mes), dia);
	}

	private LocalDateTime string2LocalDateTime(String fecha) {
		return LocalDateTime.of(string2LocalDate(fecha, "/", "dd/mm/yyyy"), LocalTime.of(12, 0));
	}

	private String categoriaPorRef(String ref) {
		return categorias.get(ref).get("Nombre");
	}

	private String nombreEventoPorRef(String ref) throws IllegalArgumentException {
		Map<String, String> evento = this.eventos.get(ref);
		if (evento == null)
			throw new IllegalArgumentException("No existe un evento con Ref " + ref);

		return evento.get("Nombre");
	}

	private String nicknameUsuarioPorRef(String ref) {
		return this.usuarios.get(ref).get("Nickname");
	}

	private String nombreEdicionPorRef(String ref) {
		if (!this.ediciones.containsKey(ref))
			throw new IllegalArgumentException("La edicion de ref " + ref + " no existe.");
		return this.ediciones.get(ref).get("Nombre");
	}

	private Integer idInstitucionPorRef(String ref) throws IllegalArgumentException {
		ControladorPatrocinioInstitucion contPatInst = this.factory.getControladorPatrocinioInstitucion();
		List<DTInstitucion> institucionesEnSistema = contPatInst.obtenerInstituciones();
		for (DTInstitucion institucion : institucionesEnSistema)
			if (institucion.getNombre().equalsIgnoreCase(this.instituciones.get(ref).get("Nombre")))
				return institucion.getId();

		throw new IllegalArgumentException("La institucion no esta registrada en el sistema.");
	}

	private String nombreInstitucionPorRef(String ref) {
		if (ref == null)
			return null;

		ControladorPatrocinioInstitucion contPatInst = this.factory.getControladorPatrocinioInstitucion();
		List<DTInstitucion> institucionesEnSistema = contPatInst.obtenerInstituciones();
		for (DTInstitucion institucion : institucionesEnSistema)
			if (institucion.getNombre().equalsIgnoreCase(this.instituciones.get(ref).get("Nombre")))
				return institucion.getNombre();

		throw new IllegalArgumentException("La institucion no esta registrada en el sistema.");
	}

	private NivelPatrocinio string2NivelPatrocinio(String nivel) throws IllegalArgumentException {
		switch (nivel) {
		case "Oro":
			return NivelPatrocinio.ORO;
		case "Plata":
			return NivelPatrocinio.PLATA;
		case "Bronce":
			return NivelPatrocinio.BRONCE;
		case "Platino":
			return NivelPatrocinio.PLATINO;
		}

		throw new IllegalArgumentException("El nivel de patrocinio no existe");
	}

	private int idTipoRegistroPorRef(String ref) throws IllegalArgumentException {
		EventoPublisher contrEvento = this.factory.getControladorEventoImpl();
		Map<String, String> tipoRegistroCSV = this.tiposRegistro.get(ref);

		// Es el nombre de la edicion a la que el TipoRegistro
		// que tiene ref recibido por parametro pertenece
		String nombreEdicion = this.nombreEdicionPorRef(tipoRegistroCSV.get("EdicionEvento"));

		List<DTTipoRegistro> tiposRegistro = contrEvento.listarTiposRegistroDeEdicion(nombreEdicion);
		for (DTTipoRegistro tipoRegistro : tiposRegistro)
			if (tipoRegistro.getNombre().equalsIgnoreCase(tipoRegistroCSV.get("Nombre")))
				return tipoRegistro.getId();

		throw new IllegalArgumentException("El Tipo de Registro no esta en el sistema");
	}

}
