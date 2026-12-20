package creacionales.singleton;

import static java.lang.IO.println;

public class EjercicioSinSingleton {

    // Constructor público para permitir la creación de instancias desde fuera de la clase
    public EjercicioSinSingleton() {}

    // Método de ejemplo para mostrar el funcionamiento
    public void mostrarMensaje() {
        println("¡Ejercicio sin singleton!");
    }

    // Guía. Distinguir dos objetos de dos referencias al mismo objeto.
    void main() {
        // Crear dos instancias del objeto, pero son diferentes objetos
        EjercicioSinSingleton objeto1 = new EjercicioSinSingleton();
        EjercicioSinSingleton objeto2 = new EjercicioSinSingleton();

        // Usar las instancias para llamar al método mostrarMensaje
        objeto1.mostrarMensaje();
        objeto2.mostrarMensaje();

        // Verificar si son la misma instancia
        if (objeto1 == objeto2) {
            println("Es la misma instancia" + objeto1 + "" + objeto2);
        } else {
            println("Son instancias diferentes:");
            println("Instancia 1: " + objeto1);
            println("Instancia 2: " + objeto2);
        }
    }
}
