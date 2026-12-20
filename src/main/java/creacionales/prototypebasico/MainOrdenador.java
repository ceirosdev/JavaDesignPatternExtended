package creacionales.prototypebasico;

import static java.lang.IO.println;

// Clase cliente que utiliza Prototype
// Guía. Comprobar el alcance de una modificación sobre una copia.
public class MainOrdenador {
    void main() {
        // Crear un prototipo de ordenador de sobremesa
        OrdenadorSobremesa ordenadorSobremesaPrototipo = new OrdenadorSobremesa("Intel i5");

        // Clonar el ordenador de sobremesa prototipo para crear un nuevo ordenador
        OrdenadorSobremesa nuevoOrdenador1 = ordenadorSobremesaPrototipo.clonar();
        println("Primer ordenador clonado:");
        nuevoOrdenador1.especificaciones();

        // Clonar el ordenador de sobremesa prototipo para crear otro ordenador nuevo
        OrdenadorSobremesa nuevoOrdenador2 = ordenadorSobremesaPrototipo.clonar();
        println(" ");
        println("Segundo ordenador clonado:");
        nuevoOrdenador2.especificaciones();
        nuevoOrdenador2.setProcesador("Intel i9");
        println(" ");
        println("Procesador modificado:");
        nuevoOrdenador2.especificaciones();
    }
}
