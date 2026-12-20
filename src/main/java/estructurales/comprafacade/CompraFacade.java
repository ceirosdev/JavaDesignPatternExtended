package estructurales.comprafacade;

public class CompraFacade {
    private Stock stock = new Stock();
    private Pago pago = new Pago();
    private Facturacion factura = new Facturacion();
    private Envio envio = new Envio();

    public void realizarCompra() {
        stock.comprobarProducto();
        pago.realizarPago();
        factura.generarFactura();
        envio.generarEnvio();
    }
}
