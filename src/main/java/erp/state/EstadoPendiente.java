package erp.state;

import erp.matriculas.Matricula;

// Estado pendiente: la matrícula solo puede pasar a pagada.
public class EstadoPendiente extends EstadoMatricula {

    @Override
    public void pagar(Matricula matricula) {
        matricula.cambiarEstado(new EstadoPagada());
    }

    @Override
    public void activar(Matricula matricula) {
        throw new IllegalStateException("Solo se puede activar una matrícula pagada.");
    }

    @Override
    public void finalizar(Matricula matricula) {
        throw new IllegalStateException("Solo se puede finalizar una matrícula activa.");
    }

    @Override
    public String getNombre() {
        return "Pendiente";
    }
}
