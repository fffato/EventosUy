package test;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import datatypes.DTEdicion;
import datatypes.DTPatrocinio;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;
import datatypes.NivelPatrocinio;

class DTEdicionExtendido {
	@Test
	void testDTEdicionExtendido() {
		LocalDateTime ini =  LocalDateTime.of(2025, 9, 14, 18, 30);
		LocalDateTime fin = LocalDateTime.of(2025, 9, 1, 15, 30);
		LocalDateTime creacion =  LocalDateTime.of(2024, 9, 1, 18, 30);
		DTEdicion d = new DTEdicion("nombree", "sig" ,ini,fin, "mdeo", "uruguay","pepe", creacion);
		DTRegistro dr = new DTRegistro(2,4,5,"pedrito","edicion1",15000,fin);
		
		DTTipoRegistro dtt = new DTTipoRegistro(2,"tipoPro","el mejor de toods",500000,50,"edicion1");
		
		
		DTPatrocinio dp = new DTPatrocinio(4,5,"edicion1",500000,"45p7b",fin,76,(NivelPatrocinio)ORO);
		
		DTEdicionExtendido dt = new DTEdicionExtendido(d,new ArrayList<DTTiporegistro>(dtt),new ArrayList<DTRegistro>(dr),new ArrayList<DTPatrocinio>(dp));
	}

	
}
