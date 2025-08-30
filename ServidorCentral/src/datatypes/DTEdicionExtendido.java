package datatypes;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class DTEdicionExtendido {
	private String nombre;
	private String sigla;
    private LocalDateTime inicio;
    private LocalDateTime fin;
    private String ciudad;
    private String pais;
    private String nomorganizador;
    private List<DTTipoRegistro> tiposRegistro ;
    private List<DTRegistro> registros;
    private List<DTPatrocinio> patrocinios;
    
    public DTEdicionExtendido(DTEdicion dt,List<DTTipoRegistro> tiposreg, List<DTRegistro> regs, List<DTPatrocinio> patrocinios) {
    	this.nombre = dt.getNombre();
    	this.sigla = dt.getSigla();
    	this.inicio = dt.getInicio();
    	this.fin = dt.getFin();
    	this.ciudad = dt.getCiudad();
    	this.pais = dt.getPais();
    	this.nomorganizador = dt.getNombreOrganizador();
    	this.tiposRegistro = new ArrayList<>(tiposreg);
    	this.registros =  new ArrayList<>(regs); 
    	this.patrocinios = new ArrayList<>(patrocinios);
    }
    
    public String getNombre() {
    	return nombre;
    }
    public String getSigla() {
    	return sigla;
    }
    public LocalDateTime getInicio() {
    	return inicio;
    }
    public LocalDateTime getFin() {
    	return fin;
    }
    public String getCiudad() {
    	return ciudad;
    }
    public String getPais() {
    	return pais;
    }
    public String getOrganizador() {
    	return nomorganizador;
    }
    public Set<DTTipoRegistro> getTiposRegistro() {
    	return new HashSet<>(tiposRegistro);
    }
    public Set<DTRegistro> getRegistros() {
    	return new HashSet<>(registros);
    }
    public Set<DTPatrocinio> getPatrocinios() {
    	return new HashSet<>(patrocinios);
    }
	@Override
	public int hashCode() {
		return Objects.hash(ciudad, fin, inicio, nombre, nomorganizador, pais, patrocinios, registros, sigla,
				tiposRegistro);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DTEdicionExtendido other = (DTEdicionExtendido) obj;
		return Objects.equals(ciudad, other.ciudad) && Objects.equals(fin, other.fin)
				&& Objects.equals(inicio, other.inicio) && Objects.equals(nombre, other.nombre)
				&& Objects.equals(nomorganizador, other.nomorganizador) && Objects.equals(pais, other.pais)
				&& Objects.equals(patrocinios, other.patrocinios) && Objects.equals(registros, other.registros)
				&& Objects.equals(sigla, other.sigla) && Objects.equals(tiposRegistro, other.tiposRegistro);
	}
    
    
}
