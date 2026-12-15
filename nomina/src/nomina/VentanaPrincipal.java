package nomina;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import javax.swing.BorderFactory;
import javax.swing.JFileChooser;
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
    static final String NOMBRE_ARCHIVO = "Nómina.txt";
    final ListaEmpleados empleados = new ListaEmpleados();
    final JMenu menuNomina = new JMenu("Nómina");
    final JMenuItem itemAgregar = new JMenuItem("Agregar empleado");
    final JMenuItem itemCalcular = new JMenuItem("Calcular nómina");
    final JMenuItem itemGuardar = new JMenuItem("Guardar archivo");
    final JMenuItem itemSalir = new JMenuItem("Salir");

    public VentanaPrincipal() {
        super("Nómina de empleados");
        inicio();
        setSize(520, 320);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(
                new WindowAdapter() {
                    @Override
                    public void windowClosing(WindowEvent evento) {
                        salir();
                    }
                });
    }

    private void inicio() {
        JMenuBar barra = new JMenuBar();
        menuNomina.add(itemAgregar);
        menuNomina.add(itemCalcular);
        menuNomina.add(new JSeparator());
        menuNomina.add(itemGuardar);
        menuNomina.add(new JSeparator());
        menuNomina.add(itemSalir);
        barra.add(menuNomina);
        setJMenuBar(barra);
        itemAgregar.addActionListener(evento -> new VentanaAgregarEmpleado(this, empleados).setVisible(true));
        itemCalcular.addActionListener(evento -> calcularNomina());
        itemGuardar.addActionListener(evento -> guardarArchivo());
        itemSalir.addActionListener(evento -> salir());
        JLabel titulo = new JLabel("Sistema de nómina", SwingConstants.CENTER);
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 24f));
        JLabel ayuda =
                new JLabel(
                        "<html><center>Use el menú <b>Nómina</b> para agregar empleados,<br>"
                                + "calcular la nómina y guardarla en un archivo de texto.</center></html>",
                        SwingConstants.CENTER);
        JPanel contenido = new JPanel(new BorderLayout(0, 12));
        contenido.setBorder(BorderFactory.createEmptyBorder(60, 20, 60, 20));
        contenido.add(titulo, BorderLayout.NORTH);
        contenido.add(ayuda, BorderLayout.CENTER);
        setContentPane(contenido);
    }

    private boolean hayEmpleados() {
        if (empleados.estaVacia()) {
            JOptionPane.showMessageDialog(
                    this, "Primero debe agregar al menos un empleado.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void calcularNomina() {
        if (hayEmpleados()) {
            new VentanaNomina(this, empleados).setVisible(true);
        }
    }

    private void guardarArchivo() {
        if (!hayEmpleados()) {
            return;
        }
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Seleccione la carpeta donde guardar " + NOMBRE_ARCHIVO);
        selector.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (selector.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File archivo = new File(selector.getSelectedFile(), NOMBRE_ARCHIVO);
        if (archivo.exists()) {
            int respuesta =
                    JOptionPane.showConfirmDialog(
                            this,
                            "El archivo ya existe. ¿Desea reemplazarlo?",
                            "Confirmación",
                            JOptionPane.YES_NO_OPTION);
            if (respuesta != JOptionPane.YES_OPTION) {
                return;
            }
        }
        try {
            escribirArchivo(archivo);
            JOptionPane.showMessageDialog(
                    this,
                    "Archivo guardado en:\n" + archivo.getAbsolutePath(),
                    "Mensaje",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException error) {
            JOptionPane.showMessageDialog(
                    this, "No se pudo guardar el archivo: " + error.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    void escribirArchivo(File archivo) throws IOException {
        try (BufferedWriter escritor = Files.newBufferedWriter(archivo.toPath(), StandardCharsets.UTF_8)) {
            escritor.write(empleados.convertirTexto());
        }
    }

    private void salir() {
        int respuesta =
                JOptionPane.showConfirmDialog(
                        this, "¿Desea salir del programa?", "Confirmación", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }
}
