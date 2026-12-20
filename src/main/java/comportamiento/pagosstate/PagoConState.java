package comportamiento.pagosstate;

public class PagoConState {

    private EstadoPago estado = new Autorizado();

    public void cobrar() {
        estado.cobrar(this);
    }

    public void cancelar() {
        estado.cancelar(this);
    }

    public void reembolsar() {
        estado.reembolsar(this);
    }

    void cambiarEstado(EstadoPago nuevoEstado) {
        estado = nuevoEstado;
    }
}
