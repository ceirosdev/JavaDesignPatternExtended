package retos.transportepedidos;

import static java.lang.IO.println;

public class Main {

    // Patrón Strategy: encapsula el cálculo tarifario de envío normal y envío rápido
    // como estrategias intercambiables, de modo que el mismo pedido cambia de modalidad
    // sin cambiar su peso ni su identidad.
    void main() {
        Pedido pedido = new Pedido(2, new EnvioNormal());
        println(pedido.getPeso() + " kg, envío normal: " + pedido.liquidar() + " céntimos");

        pedido.cambiarModalidad(new EnvioRapido());
        println(pedido.getPeso() + " kg, envío rápido: " + pedido.liquidar() + " céntimos");

        try {
            new Pedido(0, new EnvioNormal());
        } catch (IllegalArgumentException e) {
            println(e.getMessage());
        }
    }
}
