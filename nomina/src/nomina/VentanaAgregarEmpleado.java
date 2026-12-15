package nomina;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

public class VentanaAgregarEmpleado extends JDialog {
    final JTextField campoNombre = new JTextField(18);
    final JTextField campoApellidos = new JTextField(18);
    final JComboBox<TipoCargo> listaCargo = new JComboBox<>(TipoCargo.values());
    final JRadioButton opcionMasculino = new JRadioButton(TipoGenero.MASCULINO.toString(), true);
    final JRadioButton opcionFemenino = new JRadioButton(TipoGenero.FEMENINO.toString());
    final JTextField campoSalarioDia = new JTextField(18);
    final JSpinner selectorDias = new JSpinner(new SpinnerNumberModel(30, 1, 31, 1));
    final JTextField campoOtrosIngresos = new JTextField(18);
    final JTextField campoPagosSalud = new JTextField(18);
    final JTextField campoAportePensiones = new JTextField(18);
    final JButton botonAgregar = new JButton("Agregar");
    final JButton botonLimpiar = new JButton("Limpiar");
    private final ListaEmpleados empleados;
    private int fila;

    public VentanaAgregarEmpleado(JFrame padre, ListaEmpleados empleados) {
        super(padre, "Agregar empleado", true);
        this.empleados = empleados;
        inicio();
        pack();
        setResizable(false);
        setLocationRelativeTo(padre);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void inicio() {
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createEmptyBorder(14, 16, 6, 16));
        ButtonGroup grupoGenero = new ButtonGroup();
        grupoGenero.add(opcionMasculino);
        grupoGenero.add(opcionFemenino);
        JPanel panelGenero = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelGenero.add(opcionMasculino);
        panelGenero.add(opcionFemenino);
        agregarFila(formulario, "Nombre:", campoNombre);
        agregarFila(formulario, "Apellidos:", campoApellidos);
        agregarFila(formulario, "Cargo:", listaCargo);
        agregarFila(formulario, "Género:", panelGenero);
        agregarFila(formulario, "Salario por día:", campoSalarioDia);
        agregarFila(formulario, "Días trabajados:", selectorDias);
        agregarFila(formulario, "Otros ingresos:", campoOtrosIngresos);
        agregarFila(formulario, "Pagos por salud:", campoPagosSalud);
        agregarFila(formulario, "Aporte pensiones:", campoAportePensiones);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        botones.add(botonAgregar);
        botones.add(botonLimpiar);
        botonAgregar.addActionListener(evento -> agregar());
        botonLimpiar.addActionListener(evento -> limpiarCampos());
        getRootPane().setDefaultButton(botonAgregar);
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(formulario, BorderLayout.CENTER);
        getContentPane().add(botones, BorderLayout.SOUTH);
    }

    private void agregarFila(JPanel panel, String texto, JComponent componente) {
        GridBagConstraints restricciones = new GridBagConstraints();
        restricciones.gridy = fila++;
        restricciones.insets = new Insets(4, 4, 4, 4);
        restricciones.anchor = GridBagConstraints.WEST;
        restricciones.gridx = 0;
        panel.add(new JLabel(texto), restricciones);
        restricciones.gridx = 1;
        restricciones.fill = GridBagConstraints.HORIZONTAL;
        restricciones.weightx = 1;
        panel.add(componente, restricciones);
    }

    Empleado leerEmpleado() {
        String nombre = campoNombre.getText().trim();
        String apellidos = campoApellidos.getText().trim();
        if (nombre.isEmpty() || apellidos.isEmpty()) {
            throw new IllegalArgumentException("El nombre y los apellidos son obligatorios.");
        }
        TipoGenero genero = opcionMasculino.isSelected() ? TipoGenero.MASCULINO : TipoGenero.FEMENINO;
        return new Empleado(
                nombre,
                apellidos,
                (TipoCargo) listaCargo.getSelectedItem(),
                genero,
                leerValor(campoSalarioDia, "Salario por día"),
                (Integer) selectorDias.getValue(),
                leerValor(campoOtrosIngresos, "Otros ingresos"),
                leerValor(campoPagosSalud, "Pagos por salud"),
                leerValor(campoAportePensiones, "Aporte pensiones"));
    }

    private double leerValor(JTextField campo, String nombreCampo) {
        String texto = campo.getText().trim();
        if (texto.isEmpty()) {
            return 0;
        }
        try {
            double valor = Double.parseDouble(texto.replace(",", "."));
            if (valor < 0) {
                throw new IllegalArgumentException("El campo \"" + nombreCampo + "\" no puede ser negativo.");
            }
            return valor;
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("El campo \"" + nombreCampo + "\" debe ser un número.");
        }
    }

    private void agregar() {
        try {
            Empleado empleado = leerEmpleado();
            empleados.agregarEmpleado(empleado);
            JOptionPane.showMessageDialog(
                    this,
                    "Empleado " + empleado.getNombre() + " " + empleado.getApellidos() + " agregado.",
                    "Mensaje",
                    JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
        } catch (IllegalArgumentException error) {
            JOptionPane.showMessageDialog(this, error.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    void limpiarCampos() {
        campoNombre.setText("");
        campoApellidos.setText("");
        listaCargo.setSelectedIndex(0);
        opcionMasculino.setSelected(true);
        campoSalarioDia.setText("");
        selectorDias.setValue(30);
        campoOtrosIngresos.setText("");
        campoPagosSalud.setText("");
        campoAportePensiones.setText("");
        campoNombre.requestFocusInWindow();
    }
}
