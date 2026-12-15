package nomina;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class VentanaNomina extends JDialog {
    private static final String[] COLUMNAS = {"Nombre", "Apellidos", "Sueldo mensual"};
    final JLabel etiquetaTotal = new JLabel();

    public VentanaNomina(JFrame padre, ListaEmpleados empleados) {
        super(padre, "Nómina de empleados", true);
        inicio(empleados);
        pack();
        setLocationRelativeTo(padre);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void inicio(ListaEmpleados empleados) {
        DefaultTableModel modelo =
                new DefaultTableModel(empleados.obtenerMatriz(), COLUMNAS) {
                    @Override
                    public boolean isCellEditable(int fila, int columna) {
                        return false;
                    }
                };
        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(24);
        tabla.getTableHeader().setReorderingAllowed(false);
        DefaultTableCellRenderer derecha = new DefaultTableCellRenderer();
        derecha.setHorizontalAlignment(SwingConstants.RIGHT);
        tabla.getColumnModel().getColumn(2).setCellRenderer(derecha);
        JScrollPane desplazamiento = new JScrollPane(tabla);
        desplazamiento.setPreferredSize(new Dimension(520, 200));
        etiquetaTotal.setText("Total nómina: " + Moneda.formato(empleados.calcularTotalNomina()));
        etiquetaTotal.setFont(etiquetaTotal.getFont().deriveFont(Font.BOLD, 14f));
        JButton botonCerrar = new JButton("Cerrar");
        botonCerrar.addActionListener(evento -> dispose());
        JPanel inferior = new JPanel(new BorderLayout());
        inferior.setBorder(BorderFactory.createEmptyBorder(10, 4, 4, 4));
        inferior.add(etiquetaTotal, BorderLayout.WEST);
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        panelBoton.add(botonCerrar);
        inferior.add(panelBoton, BorderLayout.EAST);
        JPanel contenido = new JPanel(new BorderLayout());
        contenido.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        contenido.add(desplazamiento, BorderLayout.CENTER);
        contenido.add(inferior, BorderLayout.SOUTH);
        setContentPane(contenido);
    }
}
