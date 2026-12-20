package erp.observer;

import erp.cursos.Curso;

// Contrato común de los observadores que reaccionan al evento «Curso finalizado».
public interface ObservadorCurso {

    void actualizar(Curso curso);
}
