public class Main {
    public static void main(String[] args) {
        CotizacionDivisa dolar = new CotizacionDivisa("USD", 1000.0);

        ObservadorDivisa grafico = new GraficoTendenciaDivisa();
        ObservadorDivisa tabla = new TablaConversionDivisa(500.0);
        ObservadorDivisa alarma = new AlarmaLimiteDivisa(1050.0, 950.0);

        dolar.suscribir(grafico);
        dolar.suscribir(tabla);
        dolar.suscribir(alarma);

        dolar.actualizarCotizacion(1020.0);
        dolar.actualizarCotizacion(1060.0);
    }
}