package hotel;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.time.LocalDate;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class VentanaIngreso extends JDialog {
    final JTextField campoFecha = new JTextField(Formatos.fecha(LocalDate.now()), 16);
    final JTextField campoNombres = new JTextField(16);
    final JTextField campoApellidos = new JTextField(16);
    final JTextField campoDocumento = new JTextField(16);
    private final Habitacion habitacion;

    public VentanaIngreso(JFrame padre, Habitacion habitacion) {
        super(padre, "Ingreso de huésped", true);
        this.habitacion = habitacion;
        inicio();
        pack();
        setResizable(false);
        setLocationRelativeTo(padre);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void inicio() {
        Formulario formulario = new Formulario();
        JLabel etiquetaHabitacion =
                new JLabel(
                        habitacion.getNumero() + "  ("
                                + Formatos.moneda(habitacion.getPrecioDia())
                                + " por día)");
        etiquetaHabitacion.setFont(etiquetaHabitacion.getFont().deriveFont(Font.BOLD));
        formulario.agregarFila("Habitación:", etiquetaHabitacion);
        formulario.agregarFila("Fecha de ingreso (dd/mm/aaaa):", campoFecha);
        formulario.agregarFila("Nombres:", campoNombres);
        formulario.agregarFila("Apellidos:", campoApellidos);
        formulario.agregarFila("Documento de identidad:", campoDocumento);
        JButton botonRegistrar = new JButton("Registrar ingreso");
        JButton botonCancelar = new JButton("Cancelar");
        botonRegistrar.addActionListener(evento -> registrar());
        botonCancelar.addActionListener(evento -> dispose());
        getRootPane().setDefaultButton(botonRegistrar);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        botones.add(botonRegistrar);
        botones.add(botonCancelar);
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(formulario, BorderLayout.CENTER);
        getContentPane().add(botones, BorderLayout.SOUTH);
    }

    Huesped leerHuesped() {
        String nombres = campoNombres.getText().trim();
        String apellidos = campoApellidos.getText().trim();
        String documento = campoDocumento.getText().trim();
        if (campoFecha.getText().isBlank() || nombres.isEmpty() || apellidos.isEmpty() || documento.isEmpty()) {
            throw new IllegalArgumentException("Todos los campos son obligatorios.");
        }
        if (!documento.matches("\\d{5,12}")) {
            throw new IllegalArgumentException("El documento de identidad debe tener entre 5 y 12 dígitos.");
        }
        return new Huesped(nombres, apellidos, documento, Formatos.leerFecha(campoFecha.getText()));
    }

    private void registrar() {
        try {
            Huesped huesped = leerHuesped();
            habitacion.ocupar(huesped);
            JOptionPane.showMessageDialog(
                    this,
                    "Ingreso registrado: " + huesped.getNombreCompleto() + " en la habitación " + habitacion.getNumero()
                            + ".",
                    "Mensaje",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (IllegalArgumentException | IllegalStateException error) {
            JOptionPane.showMessageDialog(this, error.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
