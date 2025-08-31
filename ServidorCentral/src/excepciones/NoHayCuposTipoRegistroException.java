package excepciones;

import java.lang.Exception;

public class NoHayCuposTipoRegistroException extends Exception {
    private static final long serialVersionUID = 1L;

	public NoHayCuposTipoRegistroException(String msg) {
        super(msg);
    }
}

