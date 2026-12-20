package creacionales.prototype;

import static java.lang.IO.println;

// Clase cliente que utiliza Prototype
// Guía. Distinguir lo que se guarda de lo que se imprime al depurar una copia.
public class MainOrdenador {
    void main() {
        // Crear un prototipo de ordenador de sobremesa
        OrdenadorSobremesa ordenadorSobremesaPrototipo =
                new OrdenadorSobremesa("Intel i5", 8, 512, "Gigabyte 360fx");
        OrdenadorSobremesa2 ordenadorSobremesaPrototipo2 =
                new OrdenadorSobremesa2("Intel i5", 8, 512, "Gigabyte 360fx", "verde");

        // Clonar el ordenador de sobremesa prototipo para crear un nuevo ordenador
        OrdenadorSobremesa nuevoOrdenador1 = ordenadorSobremesaPrototipo.clonar();
        println("Primer ordenador clonado:");
        nuevoOrdenador1.especificaciones();

        // Clonar el ordenador de sobremesa prototipo para crear otro ordenador nuevo
        OrdenadorSobremesa nuevoOrdenador2 = ordenadorSobremesaPrototipo.clonar();
        println(" ");
        println("Segundo ordenador clonado:");
        nuevoOrdenador2.especificaciones();

        // Modificar las especificaciones del segundo ordenador clonado
        nuevoOrdenador2.almacenamiento = 1024;
        println(" ");
        println("Segundo ordenador clonado modificado:");
        nuevoOrdenador2.especificaciones();

        // Ordenador clonado con el atributo color
        OrdenadorSobremesa2 nuevoOrdenador3 = ordenadorSobremesaPrototipo2.clonar();
        println(" ");
        println("Tercer ordenador clonado:");
        nuevoOrdenador3.especificaciones();
    }
}
