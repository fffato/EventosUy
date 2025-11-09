/**
 * 
 */
module ServidorCentral {
	requires java.desktop;
	requires eclipselink;
	requires jakarta.persistence;
	requires org.junit.jupiter;
	requires jakarta.xml.ws;
    requires jakarta.xml.bind;

	opens logica to org.junit.jupiter.api;
	opens test.java to org.junit.jupiter.api;

}
