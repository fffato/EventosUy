package excepciones;

import java.lang.Exception;

public class AsistenteYaEstaRegistradoException extends Exception {
    private static final long serialVersionUID = 1L;

	public AsistenteYaEstaRegistradoException(String msg) {
        super(msg);
    }
}

