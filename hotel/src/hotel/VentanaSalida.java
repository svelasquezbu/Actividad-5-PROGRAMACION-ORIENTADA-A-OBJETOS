package hotel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.time.LocalDate;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class VentanaSalida extends JDialog {
    final JTextField campoFechaSalida = new JTextField(16);
    final JButton botonCalcular = new JButton("Calcular");
    final JButton botonRegistrar = new JButton("Registrar salida");
    final JLabel etiquetaDias = new JLabel("-");
    final JLabel etiquetaTotal = new JLabel("-");
    final JLabel etiquetaMensaje = new JLabel(" ");
    private final Habitacion habitacion;

    public VentanaSalida(JFrame padre, Habitacion habitacion) {
        super(padre, "Salida de huésped", true);
        this.habitacion = habitacion;
        inicio();
        pack();
        setResizable(false);
        setLocationRelativeTo(padre);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void inicio() {
        Huesped huesped = habitacion.getHuesped();
        JLabel titulo = new JLabel("Habitación " + habitacion.getNumero(), SwingConstants.CENTER);
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 16f));
        titulo.setBorder(BorderFactory.createEmptyBorder(12, 0, 0, 0));
        Formulario formulario = new Formulario();
        formulario.agregarFila("Huésped:", new JLabel(huesped.getNombreCompleto()));
        formulario.agregarFila("Documento:", new JLabel(huesped.getDocumentoIdentidad()));
        formulario.agregarFila("Fecha de ingreso:", new JLabel(Formatos.fecha(huesped.getFechaIngreso())));
        formulario.agregarFila("Precio por día:", new JLabel(Formatos.moneda(habitacion.getPrecioDia())));
        formulario.agregarFila("Fecha de salida (dd/mm/aaaa):", campoFechaSalida);
        formulario.agregarFila("Días de alojamiento:", etiquetaDias);
        formulario.agregarFila("Total a pagar:", etiquetaTotal);
        etiquetaTotal.setFont(etiquetaTotal.getFont().deriveFont(Font.BOLD, 14f));
        etiquetaMensaje.setForeground(new Color(198, 40, 40));
        etiquetaMensaje.setPreferredSize(new Dimension(300, 36));
        etiquetaMensaje.setVerticalAlignment(SwingConstants.TOP);
        formulario.agregarFilaCompleta(etiquetaMensaje);
        botonCalcular.setEnabled(false);
        botonRegistrar.setEnabled(false);
        campoFechaSalida.getDocument().addDocumentListener(new OyenteFecha());
        botonCalcular.addActionListener(evento -> calcular());
        botonRegistrar.addActionListener(evento -> registrarSalida());
        JButton botonCancelar = new JButton("Cancelar");
        botonCancelar.addActionListener(evento -> dispose());
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        botones.add(botonCalcular);
        botones.add(botonRegistrar);
        botones.add(botonCancelar);
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(titulo, BorderLayout.NORTH);
        getContentPane().add(formulario, BorderLayout.CENTER);
        getContentPane().add(botones, BorderLayout.SOUTH);
    }

    void validarFecha() {
        botonRegistrar.setEnabled(false);
        etiquetaDias.setText("-");
        etiquetaTotal.setText("-");
        try {
            habitacion.calcularDias(Formatos.leerFecha(campoFechaSalida.getText()));
            botonCalcular.setEnabled(true);
            etiquetaMensaje.setText(" ");
        } catch (IllegalArgumentException error) {
            botonCalcular.setEnabled(false);
            etiquetaMensaje.setText(
                    campoFechaSalida.getText().isBlank() ? " " : "<html>" + error.getMessage() + "</html>");
        }
    }

    void calcular() {
        LocalDate salida = Formatos.leerFecha(campoFechaSalida.getText());
        etiquetaDias.setText(String.valueOf(habitacion.calcularDias(salida)));
        etiquetaTotal.setText(Formatos.moneda(habitacion.calcularTotal(salida)));
        botonRegistrar.setEnabled(true);
    }

    private void registrarSalida() {
        String nombre = habitacion.getHuesped().getNombreCompleto();
        habitacion.liberar();
        JOptionPane.showMessageDialog(
                this,
                "Salida registrada de " + nombre + ". La habitación " + habitacion.getNumero() + " queda disponible.",
                "Mensaje",
                JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }

    private class OyenteFecha implements DocumentListener {
        @Override
        public void insertUpdate(DocumentEvent evento) {
            validarFecha();
        }

        @Override
        public void removeUpdate(DocumentEvent evento) {
            validarFecha();
        }

        @Override
        public void changedUpdate(DocumentEvent evento) {
            validarFecha();
        }
    }
}
