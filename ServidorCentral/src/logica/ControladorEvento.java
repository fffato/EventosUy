package logica;
import datatypes.DTCategoria;
import datatypes.DTEdicionExtendido;
import datatypes.DTEvento;
import java.time.LocalDate;
import java.util.Map;
import java.util.Set;

import excepciones.NombreCategoriaExistenteException;

import excepciones.NombreEventoExistenteException;

public interface ControladorEvento {
	
	public void AltaDeEvento(String nombre, String descripcion, String sigla, LocalDate fechaAlta, Set<String> categorias) throws NombreEventoExistenteException;
	public void AltaDeCategoria(String nombre) throws NombreCategoriaExistenteException;
	public Map<String,DTEvento> ObtenerEventos();
	public Map<String,DTCategoria> ObtenerCategorias();
	public DTEvento ConsultaDeEvento(String nombre);
	public DTEdicionExtendido ObtenerDTExtendidoEdicion (String nombreEdicion);
}
