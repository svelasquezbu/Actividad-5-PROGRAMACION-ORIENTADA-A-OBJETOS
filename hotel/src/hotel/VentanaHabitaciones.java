package hotel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class VentanaHabitaciones extends JDialog {
    private static final Color VERDE = new Color(46, 125, 50);
    private static final Color ROJO = new Color(198, 40, 40);
    final JTextField campoNumero = new JTextField(4);
    final JButton botonAceptar = new JButton("Aceptar");
    private final JFrame padre;
    private final Hotel hotel;

    public VentanaHabitaciones(JFrame padre, Hotel hotel) {
        super(padre, "Consultar habitaciones", true);
        this.padre = padre;
        this.hotel = hotel;
        inicio();
        pack();
        setResizable(false);
        setLocationRelativeTo(padre);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void inicio() {
        JLabel titulo = new JLabel("Estado de las habitaciones", SwingConstants.CENTER);
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 16f));
        titulo.setBorder(BorderFactory.createEmptyBorder(12, 0, 8, 0));
        JPanel cuadricula = new JPanel(new GridLayout(2, 5, 10, 10));
        cuadricula.setBorder(BorderFactory.createEmptyBorder(4, 14, 4, 14));
        for (Habitacion habitacion : hotel.getHabitaciones()) {
            cuadricula.add(crearTarjeta(habitacion));
        }
        JPanel inferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 12));
        inferior.add(new JLabel("Número de habitación a ocupar:"));
        inferior.add(campoNumero);
        inferior.add(botonAceptar);
        JButton botonCerrar = new JButton("Cerrar");
        inferior.add(botonCerrar);
        botonAceptar.addActionListener(evento -> seleccionar());
        botonCerrar.addActionListener(evento -> dispose());
        getRootPane().setDefaultButton(botonAceptar);
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(titulo, BorderLayout.NORTH);
        getContentPane().add(cuadricula, BorderLayout.CENTER);
        getContentPane().add(inferior, BorderLayout.SOUTH);
    }

    private JPanel crearTarjeta(Habitacion habitacion) {
        Color color = habitacion.isDisponible() ? VERDE : ROJO;
        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(color, 2), BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        JLabel numero = new JLabel("Habitación " + habitacion.getNumero());
        numero.setFont(numero.getFont().deriveFont(Font.BOLD));
        JLabel precio = new JLabel(Formatos.moneda(habitacion.getPrecioDia()) + " / día");
        JLabel estado = new JLabel(habitacion.isDisponible() ? "Disponible" : "No disponible");
        estado.setForeground(color);
        estado.setFont(estado.getFont().deriveFont(Font.BOLD));
        for (JLabel etiqueta : new JLabel[] {numero, precio, estado}) {
            etiqueta.setAlignmentX(Component.CENTER_ALIGNMENT);
            tarjeta.add(etiqueta);
            tarjeta.add(Box.createVerticalStrut(4));
        }
        return tarjeta;
    }

    Habitacion validarSeleccion() {
        Habitacion habitacion = hotel.leerHabitacion(campoNumero.getText());
        if (!habitacion.isDisponible()) {
            throw new IllegalArgumentException(
                    "La habitación " + habitacion.getNumero() + " está ocupada. Seleccione otra.");
        }
        return habitacion;
    }

    private void seleccionar() {
        try {
            Habitacion habitacion = validarSeleccion();
            dispose();
            new VentanaIngreso(padre, habitacion).setVisible(true);
        } catch (IllegalArgumentException error) {
            JOptionPane.showMessageDialog(this, error.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
