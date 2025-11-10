import java.util.Random;

public class SensorTemperatura extends SujetoSensor {

    private double temperaturaActual;

    @Override
    public void medir() {
        Random rand = new Random();
        this.temperaturaActual = 20.0 + (5.0 * rand.nextDouble());

        System.out.println("\n*** Sensor Temperatura - Nuevo Valor: " + String.format("%.2f", temperaturaActual) + "°C ***");

        notificar(this.temperaturaActual);
    }
}