public class CotizacionDivisa {
    private String codigo;
    private double valorAnterior;
    private double valorActual;
    private ObservadorDivisa[] observadores = new ObservadorDivisa[10];
    private int cantidad = 0;

    public CotizacionDivisa(String codigo, double valorInicial) {
        this.codigo = codigo;
        this.valorAnterior = valorInicial;
        this.valorActual = valorInicial;
    }

    public synchronized void suscribir(ObservadorDivisa observador) {
        if (observador == null || cantidad >= observadores.length) {
            return;
        }
        for (int i = 0; i < cantidad; i++) {
            if (observadores[i] == observador) {
                return;
            }
        }
        observadores[cantidad] = observador;
        cantidad++;
    }

    public synchronized void desuscribir(ObservadorDivisa observador) {
        for (int i = 0; i < cantidad; i++) {
            if (observadores[i] == observador) {
                for (int j = i; j < cantidad - 1; j++) {
                    observadores[j] = observadores[j + 1];
                }
                observadores[cantidad - 1] = null;
                cantidad--;
                return;
            }
        }
    }

    public void actualizarCotizacion(double nuevoValor) {
        if (nuevoValor <= 0.0) {
            return;
        }
        double variacion = 0.0;
        if (valorActual != 0.0) {
            variacion = ((nuevoValor - valorActual) / valorActual) * 100.0;
        }
        this.valorAnterior = this.valorActual;
        this.valorActual = nuevoValor;
        notificar(variacion);
    }

    private void notificar(double variacion) {
        ObservadorDivisa[] copia;
        int total;
        synchronized (this) {
            copia = new ObservadorDivisa[cantidad];
            for (int i = 0; i < cantidad; i++) {
                copia[i] = observadores[i];
            }
            total = cantidad;
        }
        for (int i = 0; i < total; i++) {
            copia[i].alCambiarCotizacion(codigo, valorActual, variacion);
        }
    }
}