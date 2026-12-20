package erp.observer;

import static java.lang.IO.println;

import erp.cursos.Curso;

// Observador que actualiza el panel de control cuando finaliza un curso.
public class DashboardObserver implements ObservadorCurso {

    @Override
    public void actualizar(Curso curso) {
        println("Dashboard actualizado");
    }
}
