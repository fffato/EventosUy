/**
 * 
 */
module ServidorCentral {
	requires java.desktop;
	requires org.junit.jupiter.api;
	requires eclipselink;
	requires jakarta.persistence;
	requires jakarta.xml.ws;
    requires jakarta.xml.bind;

	opens logica to org.junit.jupiter.api;
}
