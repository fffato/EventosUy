package logica;
import datatypes.DTEvento;
import java.time.LocalDate;
import java.util.Set;

import excepciones.NombreCategoriaExistenteException;

import excepciones.NombreEventoExistenteException;

public interface ControladorEvento {
	
	public void AltaDeEvento(String nombre, String descripcion, String sigla, LocalDate fechaAlta, Set<String> categorias) throws NombreEventoExistenteException;
	public void AltaDeCategoria(String nombre) throws NombreCategoriaExistenteException;
	public DTEvento ConsultaDeEvento(String nombre);
}
