package comportamiento.pedidostienda;

import static java.lang.IO.println;

public class PedidoDigital extends Pedido {

    @Override
    protected void comprobarDisponibilidad() {
        println("Comprobando licencia...");
    }

    @Override
    protected void prepararProducto() {
        println("Generando clave de licencia...");
    }

    @Override
    protected void entregarProducto() {
        println("Enviando enlace de descarga...");
    }
}
