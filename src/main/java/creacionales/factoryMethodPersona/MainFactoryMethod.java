package creacionales.factoryMethodPersona;

// Ejemplo de uso
public class MainFactoryMethod {

    // Guía. Distinguir la creación de otra instancia de la modificación de una referencia externa.
    void main() {
        // Crear una fábrica de profesores
        Fabrica fabricaProfesor = new FabricaProfesor();

        // Utilizar la fábrica para crear un profesor
        Persona profesor = fabricaProfesor.crearPersona();

        // Operar con el profesor
        profesor.accion();

        crear(profesor, fabricaProfesor);
    }

    public static void crear(Persona objeto, Fabrica fabricaProfesor) {
        objeto = fabricaProfesor.crearPersona();
        objeto.accion();
    }
}
