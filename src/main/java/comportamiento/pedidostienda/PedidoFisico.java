package comportamiento.pedidostienda;

import static java.lang.IO.println;

public class PedidoFisico extends Pedido {

    @Override
    protected void comprobarDisponibilidad() {
        println("Comprobando stock...");
    }

    @Override
    protected void prepararProducto() {
        println("Empaquetando producto...");
    }

    @Override
    protected void entregarProducto() {
        println("Enviando paquete...");
    }
}
