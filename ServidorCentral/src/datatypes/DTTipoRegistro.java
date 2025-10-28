package datatypes;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAccessType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTTipoRegistro {

	private int id;
	private String nombre;
	private String descripcion;
	private BigDecimal costo;
	private int cupo;
	private String nombreEdicion;

    public DTTipoRegistro() {}

	public DTTipoRegistro(int id, String nombre, String descripcion, BigDecimal costo, int cupo, String nombreEdicion) {
		this.id = id; // una vez que creamos el DTTipoRegistro, el TipoRegistro correspondiente ya
						// estaba en el manejador entonces tiene id.
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.costo = costo;
		this.cupo = cupo;
		this.nombreEdicion = nombreEdicion;
	}

	public int getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public BigDecimal getCosto() {
		return costo;
	}

	public int getCupo() {
		return cupo;
	}

	public String getNombreEdicion() {
		return nombreEdicion;
	}

	public String toString() {
		return new StringBuilder().append("TipoRegistro [#").append(id).append("]\n").append(" Nombre: ")
				.append(nombre != null ? nombre : "N/A").append("\n").append(" Descripción: ")
				.append(descripcion != null ? descripcion : "N/A").append("\n").append(" Costo: ")
				.append(costo != null ? costo.toPlainString() : "N/A").append("\n").append(" Cupo: ").append(cupo)
				.append("\n").append(" Edición: ").append(nombreEdicion != null ? nombreEdicion : "N/A").toString();
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof DTTipoRegistro))
			return false;
		DTTipoRegistro that = (DTTipoRegistro) o;
		return id == that.id;
	}

	@Override
	public int hashCode() {
		return Integer.hashCode(id);
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public void setCosto(BigDecimal costo) {
		this.costo = costo;
	}

	public void setCupo(int cupo) {
		this.cupo = cupo;
	}

	public void setNombreEdicion(String nombreEdicion) {
		this.nombreEdicion = nombreEdicion;
	}

}
