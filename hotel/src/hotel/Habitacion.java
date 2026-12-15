package hotel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Habitacion {
    private final int numero;
    private final double precioDia;
    private Huesped huesped;

    public Habitacion(int numero, double precioDia) {
        this.numero = numero;
        this.precioDia = precioDia;
    }

    public int getNumero() {
        return numero;
    }

    public double getPrecioDia() {
        return precioDia;
    }

    public Huesped getHuesped() {
        return huesped;
    }

    public boolean isDisponible() {
        return huesped == null;
    }

    public void ocupar(Huesped nuevoHuesped) {
        if (!isDisponible()) {
            throw new IllegalStateException("La habitación " + numero + " no está disponible.");
        }
        huesped = nuevoHuesped;
    }

    public void liberar() {
        huesped = null;
    }

    public long calcularDias(LocalDate fechaSalida) {
        if (isDisponible()) {
            throw new IllegalStateException("La habitación " + numero + " no está ocupada.");
        }
        if (!fechaSalida.isAfter(huesped.getFechaIngreso())) {
            throw new IllegalArgumentException(
                    "La fecha de salida debe ser mayor a la fecha de ingreso ("
                            + Formatos.fecha(huesped.getFechaIngreso())
                            + ").");
        }
        return ChronoUnit.DAYS.between(huesped.getFechaIngreso(), fechaSalida);
    }

    public double calcularTotal(LocalDate fechaSalida) {
        return calcularDias(fechaSalida) * precioDia;
    }
}
