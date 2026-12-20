package erp.matriculas;

import static java.lang.IO.println;

import erp.cursos.Curso;
import erp.state.EstadoMatricula;
import erp.state.EstadoPendiente;
import erp.usuarios.Alumno;

// Contexto del patrón State: una matrícula que avanza de Pendiente a Pagada, Activa y Finalizada.
public class Matricula {

    private final Alumno alumno;
    private final Curso curso;
    private EstadoMatricula estado;

    public Matricula(Alumno alumno, Curso curso) {
        this.alumno = alumno;
        this.curso = curso;
        this.estado = new EstadoPendiente();
    }

    public void pagar() {
        estado.pagar(this);
        println("Estado de la matrícula: " + estado.getNombre());
    }

    public void activar() {
        estado.activar(this);
        println("Estado de la matrícula: " + estado.getNombre());
    }

    public void finalizar() {
        estado.finalizar(this);
        println("Estado de la matrícula: " + estado.getNombre());
        curso.finalizar();
    }

    public String getEstado() {
        return estado.getNombre();
    }

    public void cambiarEstado(EstadoMatricula estado) {
        this.estado = estado;
    }
}
