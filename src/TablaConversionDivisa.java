public class TablaConversionDivisa implements ObservadorDivisa {
    private double montoBase;

    public TablaConversionDivisa(double montoBase) {
        this.montoBase = montoBase;
    }

    public void alCambiarCotizacion(String divisa, double valorActual, double variacionPorcentual) {
        double convertido = montoBase * valorActual;
        System.out.println("[TABLA CONVERSION] " + montoBase + " " + divisa + " = " + convertido + " (Var: " + variacionPorcentual + "%)");
    }
}