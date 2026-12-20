package creacionales.factorymethod2;

import static java.lang.IO.println;

// Interfaz para personas
// Guía. Contrato que comparten los tipos que implementan Persona.
interface Persona {

    void accion();
}

// Implementación concreta de persona: profesorado
// Guía. Relación con Persona. En el diagrama, «implementan».
class Profesores implements Persona {

    @Override
    public void accion() {
        println("El profesor da clases.");
    }
}

// Implementación concreta de persona: alumnado
// Guía. Relación con Persona. En el diagrama, «implementan».
class Alumno implements Persona {

    @Override
    public void accion() {
        println("El alumno asiste a clase.");
    }
}

// Clase base para la fábrica de personas
abstract class Factory {

    public abstract Persona crearPersona();
}

// Implementación de fábrica para profesores
// Guía. Relación con Factory. En el diagrama, «extienden».
class FabricaProfesores extends Factory {

    @Override
    public Persona crearPersona() {
        return new Profesores();
    }
}

// Implementación de fábrica para alumnos
// Guía. Relación con Factory. En el diagrama, «extienden».
class FabricaAlumno extends Factory {

    @Override
    public Persona crearPersona() {
        return new Alumno();
    }
}

// Ejemplo de uso
public class FactoryMethod2 {

    // Guía. Aplicar polimorfismo a tipos de un dominio diferente al catálogo.
    void main() {
        // Crear una fábrica de profesores
        Factory fabricaProfesores = new FabricaProfesores();

        // Utilizar la fábrica para crear un profesor
        Persona profesores = fabricaProfesores.crearPersona();

        // Operar con el profesor
        profesores.accion();

        // Crear una fábrica de alumnos
        Factory fabricaAlumno = new FabricaAlumno();

        // Utilizar la fábrica para crear un alumno
        Persona alumno = fabricaAlumno.crearPersona();

        // Operar con el alumno
        alumno.accion();
    }
}
