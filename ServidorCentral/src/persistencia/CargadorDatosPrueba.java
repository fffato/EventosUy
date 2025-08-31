package persistencia;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import datatypes.DTInstitucion;
import datatypes.DTTipoRegistro;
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
import logica.ControladorEvento;
import logica.ControladorPatrocinioInstitucion;
import logica.ControladorUsuario;
import logica.Factory;

public class CargadorDatosPrueba {
	private String separador = ";";
	private final Factory factory;
	private final String prefijoTareaUno;
	private final String PATH_INSTITUCIONES;
	private final String PATH_CATEGORIAS;	
	
	private final Map<String, Map<String, String>> CATEGORIAS;
	private final Map<String, Map<String, String>> EVENTOS;
	private final Map<String, Map<String, String>> USUARIOS;
	private final Map<String, Map<String, String>> EDICIONES;
	private final Map<String, Map<String, String>> PATROCINIOS;
	private final Map<String, Map<String, String>> INSTITUCIONES;
	private final Map<String, Map<String, String>> TIPOS_REGISTRO;
	private final Map<String, Map<String, String>> REGISTROS;
	
	public CargadorDatosPrueba() {
		this.factory = Factory.getInstance();
		this.prefijoTareaUno = "../../DatosPrueba/Tarea1/Entrega3/2025";
		this.PATH_INSTITUCIONES = this.prefijoTareaUno + "Instituciones.csv";
		this.PATH_CATEGORIAS = this.prefijoTareaUno + "Categorias.csv";
		
		this.CATEGORIAS = this.leerCSV(this.PATH_CATEGORIAS);
		this.EVENTOS = this.leerCSV(this.prefijoTareaUno + "Ediciones.csv");
		this.EDICIONES = this.leerCSV(this.prefijoTareaUno + "EdicionesEventos.csv");
		this.USUARIOS = this.leerCSV(this.prefijoTareaUno + "Usuarios.csv");
		this.PATROCINIOS = this.leerCSV(this.prefijoTareaUno + "Patrocinios.csv");
		this.INSTITUCIONES = this.leerCSV(this.prefijoTareaUno + "Instituciones.csv");
		this.TIPOS_REGISTRO = this.leerCSV(this.prefijoTareaUno + "TiposRegistro.csv");
		this.REGISTROS = this.leerCSV(this.prefijoTareaUno + "Registros.csv");

	}
	
	public void cargarTareaUnoEntregaTres() {
		this.cargarCategorias();
		this.cargarInstituciones();
		this.cargarEventos();
		this.cargarEdiciones();
		this.cargarUsuarios();
		this.cargarRegistros();
	}
	
	private void cargarCategorias() {
		final String PATH = prefijoTareaUno + "2025Categorias.csv";
        final String COL_NOMBRE = "Nombre";

		Map<String, Map<String, String>> archivo = leerCSV(PATH);
		for (Map<String, String> entrada: archivo.values())
	        try {
				factory.getControladorEventoImpl().AltaDeCategoria(entrada.get(COL_NOMBRE));
			} catch (NombreCategoriaExistenteException e) {
				System.out.println("La categoria " + entrada.get(COL_NOMBRE) + " ya existe");
			}
	}
	
	private void cargarUsuarios() {
		final String PATH_USUARIOS = this.prefijoTareaUno + "2025Usuarios.csv";
		final String PATH_ASISTENTES = this.prefijoTareaUno + "2025Usuarios-Asistentes.csv";
		final String PATH_ORGANIZADORES = this.prefijoTareaUno + "2025Usuarios-Organizadores.csv";

		Map<String, Map<String, String>> usuarios = leerCSV(PATH_USUARIOS);
		Map<String, Map<String, String>> asistentes = leerCSV(PATH_ASISTENTES);
		Map<String, Map<String, String>> organizadores = leerCSV(PATH_ORGANIZADORES);
		Map<String, String> usuario;
		for (String refUsuario : usuarios.keySet()) {
			usuario = usuarios.get(refUsuario);
            if (usuario.get("Tipo") == "A") 
            	cargarAsistente(usuario, asistentes.get(refUsuario));
            else
            	cargarOrganizador(usuario, organizadores.get(refUsuario));
		}
	}
	
	//Debe llamarse despues de
	//cargarInstituciones
	private void cargarAsistente(Map<String, String> asistente, Map<String, String> atribsParticulares) {
        ControladorUsuario controladorUsuario = this.factory.getControladorUsuario();
        String nombreInstitucion = null;
        
        if (asistente.get("Institucion") != "")
        	nombreInstitucion = asistente.get("Institucion");

		try {
			controladorUsuario.AltaDeAsistente(
				asistente.get("Nickname"), 
				asistente.get("Nombre"), 
				asistente.get("Correo"), 
				atribsParticulares.get("Apellido"), 
				this.string2LocalDate(asistente.get("FechaNacimiento"), "/"),
				nombreInstitucion
			);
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
        try {
			controladorUsuario.AltaDeOrganizador(
				organizador.get("Nickname"),
				organizador.get("Nombre"),
				organizador.get("Correo"), 
				atribsParticulares.get("Descripcion"), 
				atribsParticulares.get("SitioWeb")
			);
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
		for (Map<String, String> institucion : this.INSTITUCIONES.values())
			try {
				contrPatInst.AltaInstitucion(
					institucion.get("Nombre"), 
					institucion.get("Descripcion"), 
					institucion.get("SitioWeb")
				);
			} catch (InstitucionYaExisteExcepcion e) {
				System.out.println("Hay problemas con la institucion" + institucion.get("Nombre"));
				System.out.println(e.getMessage());
				e.printStackTrace();
			}
	}
	
	//Debe correrse luego de cargas las categorias
	private void cargarEventos() {
		ControladorEvento contrEvento = this.factory.getControladorEventoImpl();
		for (Map<String, String> evento : this.EVENTOS.values()) {
			Set<String> nombreCategorias = nombreCategoriasFromRefList(evento.get("Categorias"));
			try {
				contrEvento.AltaDeEvento(
					evento.get("Nombre"),
					evento.get("Descripcion"),
					evento.get("Sigla"),
					this.string2LocalDate(evento.get("FechaAlta"), "/"),
					nombreCategorias
				);
			} catch (NombreEventoExistenteException e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			}	
		}
	}
	
	private void cargarEdiciones() {
		ControladorEvento contrEvento = this.factory.getControladorEventoImpl();
		for (Map<String, String> evento : this.EVENTOS.values())
			try {
				contrEvento.AltaDeEdicion(
					this.nombreEventoPorRef(evento.get("Evento")),
					this.nicknameUsuarioPorRef(evento.get("Organizador")), 
					evento.get("Nombre"), 
					evento.get("Sigla"),
					evento.get("Ciudad"), 
					evento.get("Pais"),
					this.string2LocalDateTime(evento.get("FechaInicio")),
					this.string2LocalDateTime(evento.get("FechaFin")),
					this.string2LocalDateTime(evento.get("FechaAlta"))
				);
			} catch (NombreEdicionYaExiste e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			}
	}
	
	private void cargarTiposRegistro() {
		ControladorEvento contrEvento = this.factory.getControladorEventoImpl();
		for (Map<String, String> tipoRegistro : this.TIPOS_REGISTRO.values())
			try {
				contrEvento.AltaDeTipoDeRegistro(
					tipoRegistro.get("Nombre"), 
					tipoRegistro.get("Descripcion"), 
					new BigDecimal(tipoRegistro.get("Costo")), 
					Integer.parseInt(tipoRegistro.get("Cupo")), 
					this.nombreEdicionPorRef(tipoRegistro.get("EdicionEvento"))
				);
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
		for (Map<String, String> patrocinio : this.PATROCINIOS.values())
			try {
				contPatInst.AltaPatrocinio(
						this.nombreEdicionPorRef(patrocinio.get("EdicionEvento")), 
						(int) this.idInstitucionPorRef(patrocinio.get("Institucion")), 
						this.string2NivelPatrocinio(patrocinio.get("Nivel")),
						new BigDecimal(patrocinio.get("Aporte")),
						this.idTipoRegistroPorRef(patrocinio.get("TipoRegistro")), 
						this.string2LocalDate(patrocinio.get("fechaPatrocinio"), "-"), 
						Integer.parseInt(patrocinio.get("cantidadRegistro")), 
						patrocinio.get("codigoPatrocinio"), 
						this.nombreInstitucionPorRef(patrocinio.get("Institucion")));
			} catch (CostoExcedidoException e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			} catch (PatrocinioYaExiste e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			}
	}
	
	private void cargarRegistros() {
		ControladorEvento contrEvento = this.factory.getControladorEventoImpl();
		for (Map<String, String> registro : this.REGISTROS.values())
			try {
				contrEvento.AltaRegistroAEvento(
					this.nicknameUsuarioPorRef(
						registro.get("Usuario")), 
					this.nombreEdicionPorRef(registro.get("EdicionEvento")), 
					this.idTipoRegistroPorRef(registro.get("TipoRegistro")), 
					this.string2LocalDateTime(registro.get("FechaRegistro")), 
					new BigDecimal(registro.get("Costo"))
				);
			} catch (NoHayCuposTipoRegistroException e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			} catch (AsistenteYaEstaRegistradoException e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			}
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
		
		try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String[] cabezales = br.readLine().split(this.separador);
            
            String linea;
            String[] columnas;
            Map<String, String> entrada;
            while ((linea = br.readLine()) != null) {
                columnas = linea.split(this.separador);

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
	
	private LocalDate string2LocalDate(String fecha, String separator) {
		String[] fechaNacimientoDescompuesto = fecha.split("/");
    	return LocalDate.of(
			Integer.parseInt(fechaNacimientoDescompuesto[0]), 
			Month.of(Integer.parseInt(fechaNacimientoDescompuesto[1])),
			Integer.parseInt(fechaNacimientoDescompuesto[2])
    	);
	}
	
	private LocalDateTime string2LocalDateTime(String fecha) {
    	return LocalDateTime.of(
			string2LocalDate(fecha, "/"),
			LocalTime.of(12, 0)
    	);
	}
	
	private String categoriaPorRef(String ref) {
		return CATEGORIAS.get(ref).get("Nombre");
	}
	
	private String nombreEventoPorRef(String ref) {
		return this.EVENTOS.get(ref).get("Nombre");
	}
	
	private String nicknameUsuarioPorRef(String ref) {
		return this.USUARIOS.get(ref).get("Nickname");
	}
	
	private String nombreEdicionPorRef(String ref) {
		return this.EDICIONES.get(ref).get("Nombre");
	}
	
	private Integer idInstitucionPorRef(String ref) throws IllegalArgumentException {
		ControladorPatrocinioInstitucion contPatInst = this.factory.getControladorPatrocinioInstitucion();
		List<DTInstitucion> institucionesEnSistema = contPatInst.obtenerInstituciones();
		for (DTInstitucion institucion : institucionesEnSistema)
			if (institucion.getNombre().equalsIgnoreCase(this.INSTITUCIONES.get(ref).get("Nombre")))
				return institucion.getId();
		
		throw new IllegalArgumentException("La institucion no esta registrada en el sistema.");
	}
	
	private String nombreInstitucionPorRef(String ref) {
		ControladorPatrocinioInstitucion contPatInst = this.factory.getControladorPatrocinioInstitucion();
		List<DTInstitucion> institucionesEnSistema = contPatInst.obtenerInstituciones();
		for (DTInstitucion institucion : institucionesEnSistema)
			if (institucion.getNombre().equalsIgnoreCase(this.INSTITUCIONES.get(ref).get("Nombre")))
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
		}
		
		throw new IllegalArgumentException("El nivel de patrocinio no existe");
	}
	
	private int idTipoRegistroPorRef(String ref) throws IllegalArgumentException {
		ControladorEvento contrEvento = this.factory.getControladorEventoImpl();
		Map<String, String> tipoRegistroCSV = this.TIPOS_REGISTRO.get(ref);
		
		// Es el nombre de la edicion a la que el TipoRegistro
		// que tiene ref recibido por parametro pertenece
		String nombreEdicion = this.nombreEdicionPorRef(tipoRegistroCSV.get("EdicionEvento"));
		
		List<DTTipoRegistro> tiposRegistro = contrEvento.listarTiposRegistroDeEdicion(nombreEdicion);
		for (DTTipoRegistro tipoRegistro : tiposRegistro)
			if (tipoRegistro.getNombre().equalsIgnoreCase(tipoRegistroCSV.get("Nombre")));
		
		throw new IllegalArgumentException("El Tipo de Registro no esta en el sistema");
	}

}
















