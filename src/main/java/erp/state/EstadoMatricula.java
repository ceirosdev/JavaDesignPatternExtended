package erp.state;

import erp.matriculas.Matricula;

// Estado abstracto de la matrícula: cada estado concreto decide qué transición es válida.
public abstract class EstadoMatricula {

    public abstract void pagar(Matricula matricula);

    public abstract void activar(Matricula matricula);

    public abstract void finalizar(Matricula matricula);

    public abstract String getNombre();
}
