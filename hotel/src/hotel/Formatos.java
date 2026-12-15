package hotel;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;

public final class Formatos {
    private static final Locale COLOMBIA = Locale.forLanguageTag("es-CO");
    private static final DateTimeFormatter FECHA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private Formatos() {}

    public static String moneda(double valor) {
        return String.format(COLOMBIA, "$ %,.0f", valor);
    }

    public static String fecha(LocalDate fecha) {
        return fecha.format(FECHA);
    }

    public static LocalDate leerFecha(String texto) {
        try {
            return LocalDate.parse(texto.trim(), FECHA);
        } catch (DateTimeParseException error) {
            throw new IllegalArgumentException("La fecha debe tener el formato dd/mm/aaaa y ser válida.");
        }
    }
}
