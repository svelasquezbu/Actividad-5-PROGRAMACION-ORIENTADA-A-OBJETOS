package hotel;

import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;

public class VentanaPrincipal extends JFrame {
    final Hotel hotel = new Hotel();
    final JMenu menuHotel = new JMenu("Hotel");
    final JMenuItem itemConsultar = new JMenuItem("Consultar habitaciones");
    final JMenuItem itemSalida = new JMenuItem("Salida de huéspedes");
    final JMenuItem itemSalir = new JMenuItem("Salir");

    public VentanaPrincipal() {
        super("Gestión de hotel");
        inicio();
        setSize(560, 320);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void inicio() {
        JMenuBar barra = new JMenuBar();
        menuHotel.add(itemConsultar);
        menuHotel.add(itemSalida);
        menuHotel.add(new JSeparator());
        menuHotel.add(itemSalir);
        barra.add(menuHotel);
        setJMenuBar(barra);
        itemConsultar.addActionListener(evento -> new VentanaHabitaciones(this, hotel).setVisible(true));
        itemSalida.addActionListener(evento -> solicitarSalida());
        itemSalir.addActionListener(evento -> dispose());
        JLabel titulo = new JLabel("Hotel", SwingConstants.CENTER);
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 26f));
        JLabel ayuda =
                new JLabel(
                        "<html><center>10 habitaciones simples<br>"
                                + "Habitaciones 1 a 5: $ 120.000 por día &nbsp;|&nbsp; 6 a 10: $ 160.000 por día<br><br>"
                                + "Use el menú <b>Hotel</b> para registrar ingresos y salidas.</center></html>",
                        SwingConstants.CENTER);
        JPanel contenido = new JPanel(new BorderLayout(0, 14));
        contenido.setBorder(BorderFactory.createEmptyBorder(50, 20, 50, 20));
        contenido.add(titulo, BorderLayout.NORTH);
        contenido.add(ayuda, BorderLayout.CENTER);
        setContentPane(contenido);
    }

    Habitacion validarSalida(String texto) {
        Habitacion habitacion = hotel.leerHabitacion(texto);
        if (habitacion.isDisponible()) {
            throw new IllegalArgumentException("La habitación " + habitacion.getNumero() + " no está ocupada.");
        }
        return habitacion;
    }

    private void solicitarSalida() {
        String texto =
                JOptionPane.showInputDialog(
                        this, "Número de habitación a entregar:", "Salida de huéspedes", JOptionPane.QUESTION_MESSAGE);
        if (texto == null) {
            return;
        }
        try {
            new VentanaSalida(this, validarSalida(texto)).setVisible(true);
        } catch (IllegalArgumentException error) {
            JOptionPane.showMessageDialog(this, error.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
