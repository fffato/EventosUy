package main;

import persistencia.CargadorDatosPrueba;
import presentacion.Principal;

public class Main {

	public static void main(String[] args) {
		CargadorDatosPrueba datosPrueba = new CargadorDatosPrueba(
				"../DatosPrueba/Tarea2/Parte2/datos-prueba-tarea2p2-csv-v1_1/2025", false);
		datosPrueba.cargarTareaUnoEntregaTres();
		new Principal();
	}

}
