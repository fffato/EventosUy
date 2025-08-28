package excepciones;

import java.lang.Exception;

class AsistenteYaEstaRegistradoException extends Exception {
    public AsistenteYaEstaRegistradoException(String msg) {
        super(msg);
    }
}

