package comportamiento.pagosstate;

final class Autorizado implements EstadoPago {

    @Override
    public void cobrar(PagoConState pago) {
        pago.cambiarEstado(new Cobrado());
    }

    @Override
    public void cancelar(PagoConState pago) {
        pago.cambiarEstado(new Cancelado());
    }
}
