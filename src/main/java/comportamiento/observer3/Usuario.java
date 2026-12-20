package comportamiento.observer3;

import static java.lang.IO.println;

// Guía. Relación con Observer. En el diagrama, «implementa y compara el umbral».
class Usuario implements Observer {

    private double umbral;

    public Usuario(double umbral) {
        this.umbral = umbral;
    }

    @Override
    public void actualizar(double temperatura) {
        if (temperatura > umbral) {
            println("¡Alerta! La temperatura ha superado el umbral de " + umbral + " grados.");
        }
    }
}
