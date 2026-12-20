package comportamiento.pedidostienda;

import static java.lang.IO.println;

public class Main {

    void main() {
        // Pedido físico.
        Pedido pedido1 = new PedidoFisico();

        println("PEDIDO FÍSICO");
        pedido1.procesarPedido();

        println();

        // Pedido digital.
        Pedido pedido2 = new PedidoDigital();

        println("PEDIDO DIGITAL");
        pedido2.procesarPedido();
    }
}
