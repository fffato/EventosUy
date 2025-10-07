package logica;
import java.math.BigDecimal;
import java.time.LocalDate;

import datatypes.NivelPatrocinio;
import datatypes.DTPatrocinio;
import excepciones.CostoExcedidoException;
import excepciones.InstitucionYaExisteExcepcion;
import excepciones.PatrocinioYaExiste;
import datatypes.DTEdicion;
import datatypes.DTInstitucion;
import java.util.Map;
import datatypes.DTTipoRegistro;
import java.util.List;
public interface ControladorPatrocinioInstitucion {
	void AltaInstitucion(String nombre,String website,String descripcion) throws InstitucionYaExisteExcepcion;
	void AltaPatrocinio(String nombreEdicion,int idInstitucion,NivelPatrocinio nivel,BigDecimal aporte,int idTipoRegistro,LocalDate fecha,int cantidadEntradasPatrocinadas,String codigoPatrocinio,String nombreInstitucion) throws CostoExcedidoException,PatrocinioYaExiste;
	DTPatrocinio ObtenerDetalles(int idInstitucion,String nombreEdicion);
	public List<DTInstitucion> obtenerInstituciones();
	public List<DTTipoRegistro> obtenerTiposRegistro();
	public Map<String, List<String>> listarEventosYEdiciones();
	public List<DTTipoRegistro> obtenerTiposRegistroPorEdicion(String nombreEdicion);
	public DTEdicion obtenerDTEdicion(String nombreEdicion);
	public List<DTPatrocinio> obtenerPatrociniosIdInstitucion(int id);
	}




