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
    
    public void AltaRegistroAEvento(String nicknameAsistente, String nombreEdicion, int idTipoRegistro) 
            throws NoHayCuposTipoRegistroException, AsistenteYaEstaRegistradoException {
        int NO_PATROCINIO = -1;

        ManejadorTipoRegistro mjdrTipoRegistro = ManejadorTipoRegistro.getInstance();
        ManejadorRegistro mjdrRegistro = ManejadorRegistro.getInstance();

        DTTipoRegistro tipoRegistro = mjdrTipoRegistro.obtener(idTipoRegistro);

        int cantRegistrosOcupados = mjdrRegistro.getCantRegistrosPorNombreEdicionYIdTipoRegistro(nombreEdicion, idTipoRegistro);

        boolean cuposSaturados = tipoRegistro.getCupo() == cantRegistrosOcupados;
        if (cuposSaturados)
            throw new NoHayCuposTipoRegistroException("Los cupos del tipo de registro ya estan saturados.");

        boolean yaEstaRegistrado = mjdrRegistro.estaRegistradoAsistenteAEdicion(nicknameAsistente, nombreEdicion);
        if (yaEstaRegistrado)
            throw new AsistenteYaEstaRegistradoException("El asistente ya esta registrado a esa edicion.");
        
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
        ManejadorUsuario mjdrUsuarios = ManejadorUsuario.getInstance();
        ManejadorRegistro mjdrRegistros = ManejadorRegistro.getInstance();

        Map<String, DTAsistente> asistentes = mjdrUsuarios.getAsistentes();
        Map<String, List<DTRegistro>> registrosDeUsuario = new HashMap<>();

        for (String nickname : asistentes.keySet())
            registrosDeUsuario.put(nickname, mjdrRegistros.getRegistrosDeAsistente(nickname));

        return new DTConsultaRegistroAEvento(asistentes, registrosDeUsuario, ManejadorTipoRegistro.getInstance().getTodos());
    }
}

