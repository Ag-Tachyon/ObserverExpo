// SistemaAlertas.java
public class SistemaAlertas implements IObservador {

    private static final double UMBRAL_CRITICO = 24.5;

    @Override
    public void actualizar(double valor) {
        System.out.print("[SISTEMA DE ALERTAS]: Comprobando umbral...");
        if (valor > UMBRAL_CRITICO) {
            System.out.println(" ¡ALARMA! Temperatura crítica (" + String.format("%.2f", valor) + "°C). Enviando correo al supervisor.");
        } else {
            System.out.println(" Temperatura dentro de parámetros seguros.");
        }
    }
}
