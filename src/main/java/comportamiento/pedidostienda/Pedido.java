package comportamiento.pedidostienda;

import static java.lang.IO.println;

public abstract class Pedido {

    // Método plantilla.
    // Define el orden del proceso.
    public final void procesarPedido() {
        comprobarDisponibilidad();
        procesarPago();
        prepararProducto();
        entregarProducto();
        enviarConfirmacion();
    }

    // Pasos que cambian según el pedido.
    protected abstract void comprobarDisponibilidad();

    protected abstract void prepararProducto();

    protected abstract void entregarProducto();

    // Pasos comunes a todos los pedidos.
    protected void procesarPago() {
        println("Procesando pago...");
    }

    protected void enviarConfirmacion() {
        println("Enviando confirmación al cliente");
    }
}
