public class GraficoTendenciaDivisa implements ObservadorDivisa {
    public void alCambiarCotizacion(String divisa, double valorActual, double variacionPorcentual) {
        System.out.println("[GRAFICO TENDENCIA] " + divisa + " -> $" + valorActual + " (" + variacionPorcentual + "%)");
    }
}