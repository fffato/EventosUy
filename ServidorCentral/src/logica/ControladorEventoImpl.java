package logica;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import datatypes.DTTipoRegistro;
import datatypes.DTAsistente;
import datatypes.DTConsultaRegistroAEvento;
import datatypes.DTDatosRegistroAEdicionDeEvento;
import datatypes.DTRegistro;
import excepciones.NoHayCuposTipoRegistroException;
import excepciones.AsistenteYaEstaRegistradoException;

public class ControladorEventoImpl implements ControladorEvento {

	public ControladorEventoImpl() {}

	
	public void AltaDeEvento() {}
	
	public boolean existeEvento() { return true;} //prueba para los merge)
    
    public void AltaRegistroAEvento(string nicknameAsistente, string nombreEdicion, int idTipoRegistro) 
            throws NoHayCuposTipoRegistroException, AsistenteYaEstaRegistradoException {
        int NO_PATROCINIO = -1;

        ManejadorTipoRegsitro mjdrTipoRegistro = ManejadorTipoRegistro.getInstance();
        ManejadorRegistro mjdrRegistro = ManejadorRegistro.getInstance();

        DTTipoRegistro tipoRegistro = mjdrTipoRegistro.getDt(idTipoRegistro);

        int cantRegistrosOcupados = mjdrRegistro.getCantRegistrosPorNombreEdicionYIdTipoRegistro(nombreEdicion, idTipoRegistro);
        boolean cuposSaturados = tipoRegistro.getCupo() == cantRegistrosOcupados;

        if (cuposSaturados)
            throw NoHayCuposTipoRegistro("Los cupos del tipo de registro ya estan saturados.");

        boolean yaEstaRegistrado = mjdrRegistro.estaRegistradoAsistenteAEdicion(nombreEdicion, nicknameAsistente);
        if (yaEstaRegistrado)
            throw AsistenteYaEstaRegistradoException("El asistente ya esta registrado a esa edicion.");
        
        mjdrRegistro.addRegistro(
            NO_PATROCINIO, idTipoRegistro,
            nicknameAsistente, nombreEdicion,
            tipoRegistro.getCosto(), LocalDateTime.now()
        );
    }

    public DTDatosRegistroAEdicionDeEvento GetDatosRegistroAEdicionDeEvento() {
        return new DTDatosRegistroAEdicionDeEvento(
            ManejadorEvento.getInstance().Get(),
            ManejadorEdicion.getInstance().getTodos(),
            ManejadorTipoRegistro.getInstance().getTodos(),
            ManejadorUsuario.getInstance().getAsistentes()
        );
    }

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

