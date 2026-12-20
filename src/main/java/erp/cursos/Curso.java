package erp.cursos;

import erp.observer.ObservadorCurso;
import erp.strategy.EstrategiaCalculo;
import erp.usuarios.Alumno;
import erp.usuarios.Profesor;
import java.util.ArrayList;
import java.util.List;

// Curso del ERP con sus datos, la estrategia de cálculo, los observadores y el registro de matrículas.
public class Curso {

    private final String titulo;
    private final Profesor profesor;
    private final int duracion;
    private final int precio;
    private final String descripcion;
    private EstrategiaCalculo estrategia;
    private final List<ObservadorCurso> observadores = new ArrayList<>();
    private final List<Alumno> alumnos = new ArrayList<>();

    public Curso(String titulo, Profesor profesor, int duracion, int precio, String descripcion) {
        this.titulo = titulo;
        this.profesor = profesor;
        this.duracion = duracion;
        this.precio = precio;
        this.descripcion = descripcion;
    }

    public String getTitulo() {
        return titulo;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public int getDuracion() {
        return duracion;
    }

    public int getPrecio() {
        return precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setStrategy(EstrategiaCalculo estrategia) {
        if (estrategia == null) {
            throw new IllegalArgumentException("La estrategia de cálculo no puede ser nula.");
        }
        this.estrategia = estrategia;
    }

    public double calcularNotaFinal(double examen, double proyectoFinal, double practicas) {
        validarNota(examen);
        validarNota(proyectoFinal);
        validarNota(practicas);
        if (estrategia == null) {
            throw new IllegalStateException("El curso no tiene estrategia de cálculo.");
        }
        return estrategia.calcular(examen, proyectoFinal, practicas);
    }

    private static void validarNota(double nota) {
        if (!Double.isFinite(nota) || nota < 0.0 || nota > 10.0) {
            throw new IllegalArgumentException("La nota debe estar entre 0 y 10.");
        }
    }

    public void agregarObservador(ObservadorCurso observador) {
        observadores.add(observador);
    }

    public void retirarObservador(ObservadorCurso observador) {
        observadores.remove(observador);
    }

    public void finalizar() {
        for (ObservadorCurso observador : observadores) {
            observador.actualizar(this);
        }
    }

    public boolean estaMatriculado(Alumno alumno) {
        for (Alumno matriculado : alumnos) {
            if (matriculado == alumno) {
                return true;
            }
        }
        return false;
    }

    public void registrarAlumno(Alumno alumno) {
        alumnos.add(alumno);
    }

    @Override
    public String toString() {
        return titulo;
    }
}
