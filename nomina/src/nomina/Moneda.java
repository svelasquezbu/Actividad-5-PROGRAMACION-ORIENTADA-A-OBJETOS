package nomina;

import java.util.Locale;

public final class Moneda {
    private static final Locale COLOMBIA = Locale.forLanguageTag("es-CO");

    private Moneda() {}

    public static String formato(double valor) {
        return String.format(COLOMBIA, "$ %,.2f", valor);
    }
}
