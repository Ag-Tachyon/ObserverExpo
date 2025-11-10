// Main.java
public class Main {
    public static void main(String[] args) {

        SensorTemperatura sensor = new SensorTemperatura();

        IObservador panel = new PanelControl();
        IObservador alertas = new SistemaAlertas();
        IObservador registro = new IObservador.ModuloRegistro();

        System.out.println("--- CONFIGURACIÓN INICIAL: ADJUNTANDO OBSERVADORES ---");

        sensor.adjuntar(panel);
        sensor.adjuntar(alertas);
        sensor.adjuntar(registro);

        System.out.println("\n--- DEMOSTRACIÓN ---");

        System.out.println("\n--- CICLO 1: Lectura Normal ---");
        sensor.medir();

        System.out.println("\n--- CICLO 2: El sensor cambia de estado (otra lectura) ---");
        sensor.medir();

        System.out.println("\n--- CICLO 3: Removiendo el Panel de Control ---");
        sensor.desAdjuntar(panel);

        System.out.println("\n--- CICLO 4: Lectura sin el Panel de Control ---");
        sensor.medir();
    }
}