package erp.facade;

import static java.lang.IO.println;

import erp.cursos.Curso;
import erp.logs.Logger;
import erp.matriculas.Matricula;
import erp.usuarios.Alumno;

// Fachada que simplifica el alta de una matrícula comprobando alumno, curso y duplicados.
public class MatriculaFacade {

    private final Alumno alumno;
    private final Curso curso;

    public MatriculaFacade(Alumno alumno, Curso curso) {
        this.alumno = alumno;
        this.curso = curso;
    }

    public Matricula realizarMatricula() {
        if (alumno == null) {
            throw new IllegalArgumentException("El alumno no existe.");
        }
        if (curso == null) {
            throw new IllegalArgumentException("El curso no existe.");
        }
        if (curso.estaMatriculado(alumno)) {
            throw new IllegalArgumentException("El alumno ya está matriculado en este curso.");
        }
        Matricula matricula = new Matricula(alumno, curso);
        curso.registrarAlumno(alumno);
        Logger.getInstancia().log("Alumno matriculado.");
        println("Estado de la matrícula: Pendiente");
        return matricula;
    }
}
