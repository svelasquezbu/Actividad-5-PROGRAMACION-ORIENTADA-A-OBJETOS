package nomina;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListaEmpleados {
    private final List<Empleado> lista = new ArrayList<>();

    public void agregarEmpleado(Empleado empleado) {
        lista.add(empleado);
    }

    public List<Empleado> getEmpleados() {
        return Collections.unmodifiableList(lista);
    }

    public boolean estaVacia() {
        return lista.isEmpty();
    }

    public double calcularTotalNomina() {
        double total = 0;
        for (Empleado empleado : lista) {
            total += empleado.calcularNomina();
        }
        return total;
    }

    public Object[][] obtenerMatriz() {
        Object[][] datos = new Object[lista.size()][3];
        for (int i = 0; i < lista.size(); i++) {
            Empleado empleado = lista.get(i);
            datos[i][0] = empleado.getNombre();
            datos[i][1] = empleado.getApellidos();
            datos[i][2] = Moneda.formato(empleado.calcularNomina());
        }
        return datos;
    }

    public String convertirTexto() {
        StringBuilder texto = new StringBuilder();
        texto.append("NÓMINA DE EMPLEADOS\n");
        texto.append("===================\n\n");
        for (Empleado empleado : lista) {
            texto.append("Nombre = ").append(empleado.getNombre()).append('\n');
            texto.append("Apellidos = ").append(empleado.getApellidos()).append('\n');
            texto.append("Cargo = ").append(empleado.getCargo()).append('\n');
            texto.append("Género = ").append(empleado.getGenero()).append('\n');
            texto.append("Salario por día = ").append(Moneda.formato(empleado.getSalarioDia())).append('\n');
            texto.append("Días trabajados = ").append(empleado.getDiasTrabajados()).append('\n');
            texto.append("Otros ingresos = ").append(Moneda.formato(empleado.getOtrosIngresos())).append('\n');
            texto.append("Pagos por salud = ").append(Moneda.formato(empleado.getPagosSalud())).append('\n');
            texto.append("Aporte pensiones = ")
                    .append(Moneda.formato(empleado.getAportePensiones()))
                    .append('\n');
            texto.append("Salario mensual = ").append(Moneda.formato(empleado.calcularNomina())).append('\n');
            texto.append("---------\n");
        }
        texto.append("Total nómina = ").append(Moneda.formato(calcularTotalNomina())).append('\n');
        return texto.toString();
    }
}
