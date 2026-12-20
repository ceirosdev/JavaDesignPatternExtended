package comportamiento.pagosstate;

interface EstadoPago {

    default void cobrar(PagoConState pago) {
        throw new IllegalStateException(
                "Solo se puede cobrar un pago autorizado."
        );
    }

    default void cancelar(PagoConState pago) {
        throw new IllegalStateException(
                "Solo se puede cancelar un pago autorizado."
        );
    }

    default void reembolsar(PagoConState pago) {
        throw new IllegalStateException(
                "Solo se puede reembolsar un pago cobrado."
        );
    }
}
