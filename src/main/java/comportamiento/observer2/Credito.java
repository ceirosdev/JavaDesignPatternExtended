package comportamiento.observer2;

import java.util.ArrayList;
import java.util.List;

// Guía. Relación con Observer. En el diagrama, «llama a extraer()».
class Credito {

    private List<Observer> observadores = new ArrayList<>();
    private double importeActual;

    public void agregarObservador(Observer observador) {
        observadores.add(observador);
    }

    public void eliminarObservador(Observer observador) {
        observadores.remove(observador);
    }

    public void setimporteActual(double importe) {
        this.importeActual = importe;
        notificarObservadores();
    }

    private void notificarObservadores() {
        for (Observer observador : observadores) {
            observador.extraer(importeActual);
        }
    }
}
