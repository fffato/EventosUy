package logica;

import java.math.BigDecimal;
import java.time.LocalDate;
import excepciones.CostoExcedidoException;
import excepciones.PatrocinioYaExiste;
import datatypes.NivelPatrocinio;

public class ControladorPatrocinioInstitucionImpl implements ControladorPatrocinioInstitucion {

	@Override
	public void AltaInstitucion(String nombre, String website, String descripcion) {
		ManejadorInstitucion.getInstance().Crear(nombre, website, descripcion);
	}

	public void AltaPatrocinio(String nombreEdicion, int idInstitucion, NivelPatrocinio nivel, BigDecimal aporte,
	        int idTipoRegistro, LocalDate fecha, int cantidadEntradasPatrocinadas, String codigoPatrocinio) 
	        throws CostoExcedidoException, PatrocinioYaExiste {

	    ManejadorPatrocinio.getInstance().addPatrocinio(idInstitucion, nombreEdicion, aporte, codigoPatrocinio, 
	            fecha, cantidadEntradasPatrocinadas, nivel);

	    TipoRegistro tipo = ManejadorTipoRegistro.getInstance().get(idTipoRegistro);
	    BigDecimal cantEntradas = new BigDecimal(cantidadEntradasPatrocinadas);
	    BigDecimal costoEntradas = tipo.getCosto().multiply(cantEntradas);
	    BigDecimal limite = aporte.multiply(new BigDecimal("0.2"));

	    if (costoEntradas.compareTo(limite) > 0) {
	        throw new CostoExcedidoException("El costo de los registros gratuitos (" + costoEntradas
	                + ") supera el 20% del aporte (" + limite + ").");
	    }
	    if (ManejadorPatrocinio.getInstance().getPatrocinio(idInstitucion, nombreEdicion)!=null) 	{
	    	throw new PatrocinioYaExiste("Ya existe un patrocinio de esta institucion para la edicion "+ nombreEdicion);
	    }
	}
	
	



	
}
