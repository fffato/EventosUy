package publisher;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.jws.WebMethod;

public class DateUtils {
    @WebMethod(exclude = true)
    public static LocalDateTime toLocalDateTime(String isoDateTime) {
        if (isoDateTime == null || isoDateTime.isBlank()) return null;
        return LocalDateTime.parse(isoDateTime);
    }

    @WebMethod(exclude = true)
    public static LocalDate toLocalDate(String isoDate) {
        if (isoDate == null || isoDate.isBlank()) return null;
        return LocalDate.parse(isoDate);
    }
}