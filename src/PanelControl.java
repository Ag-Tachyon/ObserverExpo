public class PanelControl implements IObservador {

    @Override
    public void actualizar(double valor) {
        System.out.println("[PANEL DE CONTROL]: Actualizando gráfica. La temperatura ahora es: " + String.format("%.2f", valor) + "°C");
    }
}

