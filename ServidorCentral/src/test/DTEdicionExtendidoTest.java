package test;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import org.junit.jupiter.api.Test;

import datatypes.DTEdicion;
import datatypes.DTEdicionExtendido;
import datatypes.DTPatrocinio;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;
import datatypes.EstadoEdicion;
import datatypes.NivelPatrocinio;

class DTEdicionExtendidoTest {

    private DTEdicion crearDTEdicionBase() {
        LocalDateTime ini = LocalDateTime.of(2025, 1, 10, 9, 0);
        LocalDateTime fin = LocalDateTime.of(2025, 1, 12, 18, 0);
        LocalDateTime cre = LocalDateTime.of(2024, 12, 1, 8, 0);
        Set<Integer> idsTipos = new HashSet<>(Set.of(1, 2, 3));

        return new DTEdicion("NombreEdicion","NE2025",ini,fin,"Montevideo","Uruguay","OrgUY",cre,idsTipos, EstadoEdicion.INGRESADA, "noimage.png");
    }

    private DTTipoRegistro tr(int id, String nombre) {
        return new DTTipoRegistro(id,nombre,"desc " + nombre,new BigDecimal("123.45"),100, "NombreEdicion");
    }

    private DTRegistro reg(int id, int idPat, int idTipo, String nick, String ed, String costo, LocalDateTime fecha) {
        return new DTRegistro(id, idPat,idTipo,nick,ed,new BigDecimal(costo),fecha);
    }

    private DTPatrocinio pat(int id, int idInst, String ed, String aporte, String cod, LocalDate fecha,int maxEntradas, NivelPatrocinio nivel, String nombreInst) {
        return new DTPatrocinio(id,idInst,ed,new BigDecimal(aporte),cod,fecha, maxEntradas, nivel, nombreInst);
    }

    @Test
    void testConstructorYGetters() {
        DTEdicion base = crearDTEdicionBase();

        List<DTTipoRegistro> tipos = new ArrayList<>();
        tipos.add(tr(1, "General"));
        tipos.add(tr(2, "Estudiante"));

        List<DTRegistro> regs = List.of(reg(10, 0, 1, "ana", "NombreEdicion", "100.00", LocalDateTime.of(2025, 1, 10, 10, 0)),reg(11, 0, 2, "luis", "NombreEdicion", "80.00", LocalDateTime.of(2025, 1, 10, 11, 0)));

        List<DTPatrocinio> pats = List.of(pat(20, 300, "NombreEdicion", "5000", "PROMO500", LocalDate.of(2024, 12, 5), 50, NivelPatrocinio.PLATA, "Inst1"),pat(21, 301, "NombreEdicion", "7000", "PROMO700", LocalDate.of(2024, 12, 6), 70, NivelPatrocinio.ORO, "Inst2"));

        DTEdicionExtendido ext = new DTEdicionExtendido(base, tipos, regs, pats);

        // Campos simples
        assertEquals("NombreEdicion", ext.getNombre());
        assertEquals("NE2025", ext.getSigla());
        assertEquals(base.getInicio(), ext.getInicio());
        assertEquals(base.getFin(), ext.getFin());
        assertEquals("Montevideo", ext.getCiudad());
        assertEquals("Uruguay", ext.getPais());
        assertEquals("OrgUY", ext.getOrganizador());

        // Colecciones (los getters devuelven Set)
        Set<DTTipoRegistro> tiposOut = ext.getTiposRegistro();
        assertEquals(2, tiposOut.size());
        assertTrue(tiposOut.stream().anyMatch(t -> "General".equals(t.getNombre())));
        assertTrue(tiposOut.stream().anyMatch(t -> "Estudiante".equals(t.getNombre())));

        Set<DTRegistro> regsOut = ext.getRegistros();
        assertEquals(2, regsOut.size());
        assertTrue(regsOut.stream().anyMatch(r -> "ana".equals(r.getNicknameAsistente())));
        assertTrue(regsOut.stream().anyMatch(r -> "luis".equals(r.getNicknameAsistente())));

        Set<DTPatrocinio> patsOut = ext.getPatrocinios();
        assertEquals(2, patsOut.size());
        assertTrue(patsOut.stream().anyMatch(p -> "Inst1".equals(p.getNombreInstitucion())));
        assertTrue(patsOut.stream().anyMatch(p -> "Inst2".equals(p.getNombreInstitucion())));
    }

    @Test
    void testListasConstructor() {
        DTEdicion base = crearDTEdicionBase();

        List<DTTipoRegistro> tipos = new ArrayList<>(List.of(tr(1, "General")));
        List<DTRegistro> regs = new ArrayList<>();
        List<DTPatrocinio> pats = new ArrayList<>();

        DTEdicionExtendido ext = new DTEdicionExtendido(base, tipos, regs, pats);

        tipos.add(tr(2, "VIP"));
        regs.add(reg(10, 0, 1, "ana", "NombreEdicion", "100.00", LocalDateTime.of(2025, 1, 10, 10, 0)));
        pats.add(pat(20, 300, "NombreEdicion", "5000", "PROMO500", LocalDate.of(2024, 12, 5), 50, NivelPatrocinio.PLATA, "Inst1"));

        assertEquals(1, ext.getTiposRegistro().size());
        assertTrue(ext.getRegistros().isEmpty());
        assertTrue(ext.getPatrocinios().isEmpty());
    }

    @Test
    void testListasGetters() {
        DTEdicion base = crearDTEdicionBase();

        List<DTTipoRegistro> tipos = new ArrayList<>(List.of(tr(1, "General")));
        List<DTRegistro> regs = new ArrayList<>(List.of(reg(10, 0, 1, "ana", "NombreEdicion", "100.00", LocalDateTime.of(2025, 1, 10, 10, 0))));
        List<DTPatrocinio> pats = new ArrayList<>(List.of(pat(20, 300, "NombreEdicion", "5000", "PROMO500", LocalDate.of(2024, 12, 5), 50, NivelPatrocinio.PLATA, "Inst1")));

        DTEdicionExtendido ext = new DTEdicionExtendido(base, tipos, regs, pats);

        Set<DTTipoRegistro> copiaTipos = ext.getTiposRegistro();
        assertEquals(1, copiaTipos.size());
        copiaTipos.add(tr(99, "Inyectado"));   
        assertEquals(2, copiaTipos.size()); // copia se le agrego
        assertEquals(1, ext.getTiposRegistro().size()); // el original no cambia 

        Set<DTRegistro> copiaRegs = ext.getRegistros();
        copiaRegs.clear();
        assertEquals(0, copiaRegs.size());
        assertEquals(1, ext.getRegistros().size());

        Set<DTPatrocinio> copiaPats = ext.getPatrocinios();
        copiaPats.clear();
        assertEquals(0, copiaPats.size());
        assertEquals(1, ext.getPatrocinios().size());
    }

    @Test
    void testEqualsYHashCode() {
        DTEdicion base1 = crearDTEdicionBase();

        DTTipoRegistro tGen = tr(1, "General");     
        DTTipoRegistro tEst = tr(2, "Estudiante");
        DTRegistro rAna = reg(10, 0, 1, "ana", "NombreEdicion", "100.00",LocalDateTime.of(2025, 1, 10, 10, 0));
        DTPatrocinio pInst1 = pat(20, 300, "NombreEdicion", "5000", "PROMO500",LocalDate.of(2024, 12, 5), 50, NivelPatrocinio.PLATA, "Inst1");

        List<DTTipoRegistro> tiposAB = List.of(tGen, tEst);
        List<DTRegistro> regsAB = List.of(rAna);          
        List<DTPatrocinio> patsAB = List.of(pInst1);      

        DTEdicionExtendido a = new DTEdicionExtendido(base1, tiposAB, regsAB, patsAB);

        DTEdicion base2 = crearDTEdicionBase();
        DTEdicionExtendido b = new DTEdicionExtendido(base2, tiposAB, regsAB, patsAB);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());

        // deben ser distintos
        DTEdicion base3 = new DTEdicion("OtraEdicion","OE2025",base1.getInicio(),base1.getFin(),base1.getCiudad(),base1.getPais(),base1.getNombreOrganizador(),  base1.getFechaCreacion(),base1.getTiposRegistro(), EstadoEdicion.INGRESADA, "noimage.png");

        DTEdicionExtendido c = new DTEdicionExtendido(base3, tiposAB, regsAB, patsAB);
        assertNotEquals(a, c);
    }

}
