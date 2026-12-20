package erp.observer;

import static java.lang.IO.println;

import erp.cursos.Curso;

// Observador que simula el envío de un correo cuando finaliza un curso.
public class EmailObserver implements ObservadorCurso {

    @Override
    public void actualizar(Curso curso) {
        println("Email enviado");
    }
}
