package hotel;

import java.time.LocalDate;

public class Huesped {
    private final String nombres;
    private final String apellidos;
    private final String documentoIdentidad;
    private final LocalDate fechaIngreso;

    public Huesped(String nombres, String apellidos, String documentoIdentidad, LocalDate fechaIngreso) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.documentoIdentidad = documentoIdentidad;
        this.fechaIngreso = fechaIngreso;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getDocumentoIdentidad() {
        return documentoIdentidad;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
}
