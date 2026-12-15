package hotel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Hotel {
    public static final int TOTAL_HABITACIONES = 10;
    private static final double PRECIO_ECONOMICO = 120000;
    private static final double PRECIO_SUPERIOR = 160000;
    private final List<Habitacion> habitaciones = new ArrayList<>();

    public Hotel() {
        for (int numero = 1; numero <= TOTAL_HABITACIONES; numero++) {
            double precio = numero <= TOTAL_HABITACIONES / 2 ? PRECIO_ECONOMICO : PRECIO_SUPERIOR;
            habitaciones.add(new Habitacion(numero, precio));
        }
    }

    public List<Habitacion> getHabitaciones() {
        return Collections.unmodifiableList(habitaciones);
    }

    public Habitacion getHabitacion(int numero) {
        if (numero < 1 || numero > TOTAL_HABITACIONES) {
            throw new IllegalArgumentException(
                    "El número de habitación debe estar entre 1 y " + TOTAL_HABITACIONES + ".");
        }
        return habitaciones.get(numero - 1);
    }

    public Habitacion leerHabitacion(String texto) {
        try {
            return getHabitacion(Integer.parseInt(texto.trim()));
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Debe ingresar un número de habitación válido.");
        }
    }
}
