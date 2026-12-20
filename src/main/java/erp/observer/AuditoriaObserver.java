package erp.observer;

import static java.lang.IO.println;

import erp.cursos.Curso;

// Observador que registra la auditoría cuando finaliza un curso.
public class AuditoriaObserver implements ObservadorCurso {

    @Override
    public void actualizar(Curso curso) {
        println("Auditoría registrada");
    }
}
