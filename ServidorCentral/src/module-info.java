/**
 * 
 */
module ServidorCentral {
	requires java.desktop;
	requires org.junit.jupiter.api;
	requires eclipselink;
	requires jakarta.persistence;
	requires jakarta.xml.ws;

	opens logica to org.junit.jupiter.api;
}
