package comportamiento.observer2;

import static java.lang.IO.println;

// Guía. Relación con Observer. En el diagrama, «implementa y comprueba el límite».
class Usuario implements Observer {

    private double limite;

    public Usuario(double limite) {
        this.limite = limite;
    }

    @Override
    public void extraer(double importe) {
        if (importe > limite) {
            println("¡Alerta! Ha excedido el límite de crédito " + limite + " euros.");
        }
    }
}
