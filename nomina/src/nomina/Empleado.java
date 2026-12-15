package nomina;

public class Empleado {
    private final String nombre;
    private final String apellidos;
    private final TipoCargo cargo;
    private final TipoGenero genero;
    private final double salarioDia;
    private final int diasTrabajados;
    private final double otrosIngresos;
    private final double pagosSalud;
    private final double aportePensiones;

    public Empleado(
            String nombre,
            String apellidos,
            TipoCargo cargo,
            TipoGenero genero,
            double salarioDia,
            int diasTrabajados,
            double otrosIngresos,
            double pagosSalud,
            double aportePensiones) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cargo = cargo;
        this.genero = genero;
        this.salarioDia = salarioDia;
        this.diasTrabajados = diasTrabajados;
        this.otrosIngresos = otrosIngresos;
        this.pagosSalud = pagosSalud;
        this.aportePensiones = aportePensiones;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public TipoCargo getCargo() {
        return cargo;
    }

    public TipoGenero getGenero() {
        return genero;
    }

    public double getSalarioDia() {
        return salarioDia;
    }

    public int getDiasTrabajados() {
        return diasTrabajados;
    }

    public double getOtrosIngresos() {
        return otrosIngresos;
    }

    public double getPagosSalud() {
        return pagosSalud;
    }

    public double getAportePensiones() {
        return aportePensiones;
    }

    public double calcularNomina() {
        return (diasTrabajados * salarioDia) + otrosIngresos - pagosSalud - aportePensiones;
    }
}
