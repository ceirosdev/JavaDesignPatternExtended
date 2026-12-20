package erp.state;

import erp.matriculas.Matricula;

// Estado activo: la matrícula solo puede pasar a finalizada.
public class EstadoActiva extends EstadoMatricula {

    @Override
    public void pagar(Matricula matricula) {
        throw new IllegalStateException("Solo se puede pagar una matrícula pendiente.");
    }

    @Override
    public void activar(Matricula matricula) {
        throw new IllegalStateException("Solo se puede activar una matrícula pagada.");
    }

    @Override
    public void finalizar(Matricula matricula) {
        matricula.cambiarEstado(new EstadoFinalizada());
    }

    @Override
    public String getNombre() {
        return "Activa";
    }
}
