package erp.state;

import erp.matriculas.Matricula;

// Estado finalizado: la matrícula ya no admite más transiciones.
public class EstadoFinalizada extends EstadoMatricula {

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
        throw new IllegalStateException("Solo se puede finalizar una matrícula activa.");
    }

    @Override
    public String getNombre() {
        return "Finalizada";
    }
}
