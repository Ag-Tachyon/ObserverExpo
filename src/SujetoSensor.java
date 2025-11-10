import java.util.ArrayList;
import java.util.List;

public abstract class SujetoSensor {

    private List<IObservador> observadores = new ArrayList<>();

    public void adjuntar(IObservador o) {
        System.out.println("-> OBSERVADOR ADJUNTADO: " + o.getClass().getSimpleName());
        observadores.add(o);
    }

    public void desAdjuntar(IObservador o) {
        observadores.remove(o);
        System.out.println("-> OBSERVADOR REMOVIDO: " + o.getClass().getSimpleName());
    }

    protected void notificar(double valor) {
        for (IObservador observador : observadores) {
            observador.actualizar(valor);
        }
    }

    public abstract void medir();
}