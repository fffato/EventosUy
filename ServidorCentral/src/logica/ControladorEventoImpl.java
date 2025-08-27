package logica;

import logica.

//import excepciones;

public class ControladorEventoImpl implements ControladorEvento {

	public ControladorEventoImpl() {}

	
	public void AltaDeEvento() {}
	
	public boolean existeEvento() { return true;} //prueba para los merge)
    
    public void AltaRegistroAEvento(string nicknameAsistente, string nombreEdicion, int idTipoRegistro) {
        int NO_PATROCINIO = -1;
        
        ManejadorTipoRegsitro mjdrTipoRegistro = ManejadorTipoRegistro.getInstance();
        DTTipoRegistro dt = mjdrTipoRegistro.getDt(idTipoRegistro);
    }
}

