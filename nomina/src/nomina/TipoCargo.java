package nomina;

public enum TipoCargo {
    DIRECTIVO("Directivo"),
    ESTRATEGICO("Estratégico"),
    OPERATIVO("Operativo");

    private final String etiqueta;

    TipoCargo(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
