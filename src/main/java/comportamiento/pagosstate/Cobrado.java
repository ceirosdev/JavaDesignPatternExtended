package comportamiento.pagosstate;

final class Cobrado implements EstadoPago {

    @Override
    public void cancelar(PagoConState pago) {
        throw new IllegalStateException(
                "El pago ya se cobró. Solicita un reembolso."
        );
    }

    @Override
    public void reembolsar(PagoConState pago) {
        pago.cambiarEstado(new Reembolsado());
    }
}
