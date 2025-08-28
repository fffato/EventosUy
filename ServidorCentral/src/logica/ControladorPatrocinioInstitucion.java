package logica;
import java.math.BigDecimal;
import java.time.LocalDate;

import datatypes.NivelPatrocinio;
import excepciones.CostoExcedidoException;
import excepciones.PatrocinioYaExiste;

public interface ControladorPatrocinioInstitucion {
	void AltaInstitucion(String nombre,String website,String descripcion);
	void AltaPatrocinio(String nombreEdicion,int idInstitucion,NivelPatrocinio nivel,BigDecimal aporte,int idTipoRegistro,LocalDate fecha,int cantidadEntradasPatrocinadas,String codigoPatrocinio) throws CostoExcedidoException,PatrocinioYaExiste;
	
}
