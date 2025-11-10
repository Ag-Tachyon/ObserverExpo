public interface IObservador {

    void actualizar(double valor);

    class ModuloRegistro implements IObservador {

        @Override
        public void actualizar(double valor) {
            System.out.println("[MÓDULO DE REGISTRO]: Guardando nuevo registro de " + String.format("%.2f", valor) + "°C en la Base de Datos.");
        }
    }
}