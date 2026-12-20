package erp.state;

import erp.matriculas.Matricula;

// Estado pagado: la matrícula solo puede pasar a activa.
public class EstadoPagada extends EstadoMatricula {

    @Override
    public void pagar(Matricula matricula) {
        throw new IllegalStateException("Solo se puede pagar una matrícula pendiente.");
    }

    @Override
    public void activar(Matricula matricula) {
        matricula.cambiarEstado(new EstadoActiva());
    }

    @Override
    public void finalizar(Matricula matricula) {
        throw new IllegalStateException("Solo se puede finalizar una matrícula activa.");
    }

    @Override
    public String getNombre() {
        return "Pagada";
    }
}
