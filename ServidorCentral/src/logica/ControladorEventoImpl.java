package logica;

import java.time.LocalDateTime;

//import excepciones;

public class ControladorEventoImpl implements ControladorEvento {

	public ControladorEventoImpl() {}

	
	public void AltaDeEvento() {}
	
	public boolean existeEvento() { return true;} //prueba para los merge)
    
    public void AltaRegistroAEvento(string nicknameAsistente, string nombreEdicion, int idTipoRegistro) {
        int NO_PATROCINIO = -1;

        ManejadorTipoRegsitro mjdrTipoRegistro = ManejadorTipoRegistro.getInstance();

        DTTipoRegistro tipoRegistro = mjdrTipoRegistro.getDt(idTipoRegistro);

        
        addRegistro(
            NO_PATROCINIO, idTipoRegistro,
            nicknameAsistente, nombreEdicion,
            tipoRegistro.getCosto(), LocalDateTime.now()
        );
    }

    public 

    public DTConsultaRegistroAEvento ConsultaRegistroAEvento() {
        ManejadorUsuarios mjdrUsuarios = ManejadorUsuarios.getInstance();
        ManejadorRegistros mjdrRegistros = ManejadorRegistros.getInstance();

        Map<String, DTUsuario> usuarios = mjdrUsuarios.getDTUsuarios();
        Map<String, List<DTRegistro>> registrosDeUsuario = new Map<String, List<DTRegistro>>();

        for (String nickname : usuarios.key())
            registrosDeUsuario.put(nickname, mjdrRegistros.getRegistroDeUsuario(nickname));


        DTConsultaRegistroAEvento resultado = new DTConsultaRegistroAEvento(usuarios, registrosDeUsuario);
    }
}

