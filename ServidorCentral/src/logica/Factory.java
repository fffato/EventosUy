package logica;

public class Factory {
	private static Factory instance = null;

	private Factory() {
	}

	public static Factory getInstance() {
		if (instance == null) {
			instance = new Factory();
		}
		return instance;
	}

	public ControladorUsuario getControladorUsuario() {
		return new ControladorUsuarioImpl();
	}

	public ControladorEvento getControladorEventoImpl() {
		return new ControladorEventoImpl();
	}

	public ControladorPatrocinioInstitucion getControladorPatrocinioInstitucion() {
		return new ControladorPatrocinioInstitucionImpl();
	}

}
