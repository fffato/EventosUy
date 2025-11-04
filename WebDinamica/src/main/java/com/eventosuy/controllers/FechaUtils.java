package com.eventosuy.controllers;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.GregorianCalendar;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

public class FechaUtils {

    public static XMLGregorianCalendar toXML(LocalDateTime dateTime) {
        if (dateTime == null)
            return null;
        try {
            GregorianCalendar gcal = GregorianCalendar.from(
                dateTime.atZone(ZoneId.systemDefault())
            );
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(gcal);
        } catch (Exception e) {
            throw new RuntimeException("Error convirtiendo LocalDateTime a XMLGregorianCalendar", e);
        }
    }

	public static XMLGregorianCalendar toXML(LocalDate dateTime) {
        if (dateTime == null)
            return null;
        try {
            GregorianCalendar gcal = GregorianCalendar.from(
                dateTime.atStartOfDay(ZoneId.systemDefault())
            );
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(gcal);
        } catch (Exception e) {
            throw new RuntimeException("Error convirtiendo LocalDateTime a XMLGregorianCalendar", e);
        }
    }
}
