package erp.certificados;

import static java.lang.IO.println;

import erp.cursos.Curso;
import erp.usuarios.Alumno;

// Certificado básico de un alumno para un curso, sin opciones adicionales.
public class CertificadoBasico implements Certificado {

    private final Alumno alumno;
    private final Curso curso;

    public CertificadoBasico(Alumno alumno, Curso curso) {
        this.alumno = alumno;
        this.curso = curso;
    }

    @Override
    public void mostrar() {
        println("Certificado de " + alumno.getNombre() + ": " + curso.getTitulo());
    }
}
