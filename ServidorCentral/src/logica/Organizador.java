package logica;
import java.util.List;
import datatypes.DTOrganizador;

import java.util.ArrayList;

public class Organizador extends Usuario{
    private String descripcion;
    private String webSite;
    private String password;
    private List<String> nombreEdiciones;

    public Organizador(String nickname, String nombre, String mail, String password, String descripcion, String webSite, String img) {
        super(nickname, nombre, mail, password, img);
        this.descripcion= descripcion;
        this.webSite= webSite;
        this.nombreEdiciones= new ArrayList<>();
    }

    public void setDescripcion(String descripcion) {
        this.descripcion=descripcion;
    }

    public String getDescripcion() {
        return this.descripcion;
    }
    
    public void setWebSite(String webSite) {
        this.webSite=webSite;
    }

    public String getWebSite() {
        return this.webSite;
    }

    public void agregarEdicion(String nombreEdicion) {
        nombreEdiciones.add(nombreEdicion);
    }

    public List<String> getEdiciones(){
        return nombreEdiciones;
    }

    public void setEdiciones(List<String> nombreEdiciones) {
        this.nombreEdiciones = nombreEdiciones;
    }

    public DTOrganizador getDT() {
        return new DTOrganizador(this.nickname, this.nombre,this.mail, this.password, this.descripcion, this.webSite, this.getEdiciones(), img
        );
    }

}

