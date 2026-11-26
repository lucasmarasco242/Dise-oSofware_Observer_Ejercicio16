Ejercicio 16 - Panel Financiero de Variación de Divisas

Explicación del programa

En este ejercicio se implementó el patrón de diseño Observer para propagar cambios de cotización de una divisa y su variación porcentual a distintas herramientas de visualización y alarmas, sin utilizar librerías externas ni imports.
El programa cuenta con:
- Una interfaz ObservadorDivisa con el método alCambiarCotizacion(String divisa, double valorActual, double variacionPorcentual).
- Tres clases observadoras (GraficoTendenciaDivisa, TablaConversionDivisa y AlarmaLimiteDivisa) que procesan la cotización y variación recibidas.
- Una clase CotizacionDivisa que calcula la variación porcentual respecto al valor anterior y notifica sobre una copia sincronizada de los observadores.

Luego, dentro del método main, se crea la cotización de USD, se suscriben los observadores y se actualizan los valores.

Lógica utilizada

La lógica del programa consiste en:
- Calcular la variación porcentual al actualizar la cotización y enviar parámetros simples sin sobrecargar la memoria.
- Sincronizar el acceso a la lista de observadores y notificar sobre una copia para evitar errores ante modificaciones simultáneas.

Resultado de la ejecución

La ejecución del programa muestra en la consola lo siguiente:
[GRAFICO TENDENCIA] USD -> $1020.0 (2.0%)
[TABLA CONVERSION] 500.0 USD = 510000.0 (Var: 2.0%)
[GRAFICO TENDENCIA] USD -> $1060.0 (3.9215686274509802%)
[TABLA CONVERSION] 500.0 USD = 530000.0 (Var: 3.9215686274509802%)
[ALARMA LIMITE] USD superó el límite superior (1050.0): $1060.0

Captura de pantalla

<img width="703" height="227" alt="image" src="https://github.com/user-attachments/assets/bf6a3da2-fbc8-46db-bebb-4d4128394279" />
