package hotel;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Formulario extends JPanel {
    private int fila;

    public Formulario() {
        super(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(12, 16, 6, 16));
    }

    public void agregarFila(String texto, JComponent componente) {
        GridBagConstraints restricciones = new GridBagConstraints();
        restricciones.gridy = fila++;
        restricciones.insets = new Insets(4, 4, 4, 4);
        restricciones.anchor = GridBagConstraints.WEST;
        restricciones.gridx = 0;
        add(new JLabel(texto), restricciones);
        restricciones.gridx = 1;
        restricciones.fill = GridBagConstraints.HORIZONTAL;
        restricciones.weightx = 1;
        add(componente, restricciones);
    }

    public void agregarFilaCompleta(JComponent componente) {
        GridBagConstraints restricciones = new GridBagConstraints();
        restricciones.gridy = fila++;
        restricciones.gridx = 0;
        restricciones.gridwidth = 2;
        restricciones.insets = new Insets(4, 4, 4, 4);
        restricciones.fill = GridBagConstraints.HORIZONTAL;
        add(componente, restricciones);
    }
}
