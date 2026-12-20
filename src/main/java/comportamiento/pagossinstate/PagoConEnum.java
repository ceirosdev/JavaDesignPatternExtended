package comportamiento.pagossinstate;

public class PagoConEnum {

    private enum Estado {
        AUTORIZADO, COBRADO, CANCELADO, REEMBOLSADO
    }

    private Estado estado = Estado.AUTORIZADO;

    public void cobrar() {
        if (estado != Estado.AUTORIZADO) {
            throw new IllegalStateException(
                    "Solo se puede cobrar un pago autorizado."
            );
        }
        estado = Estado.COBRADO;
    }

    public void cancelar() {
        if (estado == Estado.COBRADO) {
            throw new IllegalStateException(
                    "El pago ya se cobró. Solicita un reembolso."
            );
        }
        if (estado != Estado.AUTORIZADO) {
            throw new IllegalStateException(
                    "Solo se puede cancelar un pago autorizado."
            );
        }
        estado = Estado.CANCELADO;
    }

    public void reembolsar() {
        if (estado != Estado.COBRADO) {
            throw new IllegalStateException(
                    "Solo se puede reembolsar un pago cobrado."
            );
        }
        estado = Estado.REEMBOLSADO;
    }
}
