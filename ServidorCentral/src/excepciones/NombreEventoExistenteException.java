package excepciones;
//excepcion para alertar que existe un evento con ese nombre

@SuppressWarnings("serial")
public class NombreEventoExistenteException extends Exception {
	
	public NombreEventoExistenteException (String mensaje) {
		super(mensaje);
	}
}
