package creacionales.factorymethod3;

import static java.lang.IO.println;

// Interfaz para personas
// Guía. Contrato que comparten los tipos que implementan Persona.
interface Persona {

    void accion();

    void cobrar();
}

// Implementación concreta de persona: profesorado
// Guía. Relación con Persona. En el diagrama, «implementan».
class Profesores implements Persona {

    @Override
    public void accion() {
        println("El profesor da clases.");
    }

    @Override
    public void cobrar() {
        println("El profesor debería cobrar más.");
    }
}

// Implementación concreta de persona: alumnado
// Guía. Relación con Persona. En el diagrama, «implementan».
class Alumno implements Persona {

    @Override
    public void accion() {
        println("El alumno asiste a clase.");
    }

    @Override
    public void cobrar() {
        println("El alumno cobra si no aprueba.");
    }
}

// Implementación concreta de persona: administrativo
// Guía. Relación con Persona. En el diagrama, «implementan».
class Administrativo implements Persona {

    @Override
    public void accion() {
        println("El administrativo curra.");
    }

    @Override
    public void cobrar() {
        println("El administrativo cobra bastante.");
    }
}

// Clase base para la fábrica de personas
abstract class Factory {

    public abstract Persona crearPersona();
}

// Implementación de fábrica para profesores
// Guía. Relación con Factory. En el diagrama, «extienden».
class DepartamentoProfesores extends Factory {

    @Override
    public Persona crearPersona() {
        return new Profesores();
    }
}

// Implementación de fábrica para alumnos
// Guía. Relación con Factory. En el diagrama, «extienden».
class DepartamentoAlumno extends Factory {

    @Override
    public Persona crearPersona() {
        return new Alumno();
    }
}

// Guía. Relación con Factory. En el diagrama, «extienden».
class DepartamentoAdministrativo extends Factory {

    @Override
    public Persona crearPersona() {
        return new Administrativo();
    }
}

// Ejemplo de uso
public class FactoryMethod2 {

    // Guía. Ampliar una familia de creadores y comprobar dos operaciones por producto.
    void main() {
        // Crear una fábrica de profesores
        Factory departureProfesores = new DepartamentoProfesores();

        // Utilizar la fábrica para crear un profesor
        Persona profesores = departureProfesores.crearPersona();

        // Operar con el profesor
        profesores.accion();
        profesores.cobrar();

        // Crear una fábrica de alumnos
        Factory departureAlumno = new DepartamentoAlumno();

        // Utilizar la fábrica para crear un alumno
        Persona alumno = departureAlumno.crearPersona();

        // Operar con el alumno
        alumno.accion();
        alumno.cobrar();

        // Crear una fábrica de administrativos
        Factory departureadmin = new DepartamentoAdministrativo();

        Persona administrativo = departureadmin.crearPersona();

        administrativo.accion();
        administrativo.cobrar();
    }
}
