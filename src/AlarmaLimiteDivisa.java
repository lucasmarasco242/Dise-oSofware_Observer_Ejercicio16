public class AlarmaLimiteDivisa implements ObservadorDivisa {
    private double limiteSuperior;
    private double limiteInferior;

    public AlarmaLimiteDivisa(double limiteSuperior, double limiteInferior) {
        this.limiteSuperior = limiteSuperior;
        this.limiteInferior = limiteInferior;
    }

    public void alCambiarCotizacion(String divisa, double valorActual, double variacionPorcentual) {
        if (valorActual >= limiteSuperior) {
            System.out.println("[ALARMA LIMITE] " + divisa + " superó el límite superior (" + limiteSuperior + "): $" + valorActual);
        } else if (valorActual <= limiteInferior) {
            System.out.println("[ALARMA LIMITE] " + divisa + " cayó por debajo del límite inferior (" + limiteInferior + "): $" + valorActual);
        }
    }
}