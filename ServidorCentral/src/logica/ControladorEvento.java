package logica;
import datatypes.DTEvento;
import datatypes.DTTipoRegistro;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;


import java.math.BigDecimal;


import excepciones.NombreCategoriaExistenteException;

import excepciones.NombreEventoExistenteException;


import excepciones.NombreTipoDeRegistroParaEdicionExistenteException;


public interface ControladorEvento {
	
	public void AltaDeEvento(String nombre, String descripcion, String sigla, LocalDate fechaAlta, Set<String> categorias) throws NombreEventoExistenteException;
	public void AltaDeCategoria(String nombre) throws NombreCategoriaExistenteException;
	public DTEvento ConsultaDeEvento(String nombre);
	public Set<String> listarEventos();
	public Set<String> obtenerEdiciones(String nombreEvento);
	public void AltaDeTipoDeRegistro(String nombre, String descripcion, BigDecimal costo, int cupo, String nombreEdicion)throws NombreTipoDeRegistroParaEdicionExistenteException;
	public List<DTTipoRegistro> listarTiposRegistroDeEdicion(String nombreEdicion);
}

