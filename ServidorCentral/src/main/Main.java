package main;

import persistencia.CargadorDatosPrueba;
import presentacion.Principal;
import publisher.EventoPublisher;
import publisher.PatrocinioInstitucionPublisher;
import publisher.UsuarioPublisher;

public class Main {

	public static void main(String[] args) {
		CargadorDatosPrueba datosPrueba = new CargadorDatosPrueba(
				"datos-prueba-tarea3-csv-v1_0/2025", true);
		datosPrueba.cargarTareaUnoEntregaTres();
        publishWebServices();
		new Principal();
	}

	private static void publishWebServices() {
        publishEventoPublisher();
        publishPatrocinioInstitucionPublisher();
        publishUsuarioPublisher();
	}

	private static void publishUsuarioPublisher() {
        UsuarioPublisher usuarioPublisher = new UsuarioPublisher();
        usuarioPublisher.publish();
	}

	private static void publishPatrocinioInstitucionPublisher() {
        PatrocinioInstitucionPublisher patrocinioInstitucionPublisher = 
            new PatrocinioInstitucionPublisher();
        patrocinioInstitucionPublisher.publish();
	}

	private static void publishEventoPublisher() {
		EventoPublisher eventoPublisher = new EventoPublisher();
        eventoPublisher.publish();
	}

}
