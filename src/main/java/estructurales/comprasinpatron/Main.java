package estructurales.comprasinpatron;

public class Main {
    void main() {
        Stock stock = new Stock();
        Pago pago = new Pago();
        Facturacion factura = new Facturacion();
        Envio envio = new Envio();

        stock.comprobarProducto();
        pago.realizarPago();
        factura.generarFactura();
        envio.generarEnvio();
    }
}
