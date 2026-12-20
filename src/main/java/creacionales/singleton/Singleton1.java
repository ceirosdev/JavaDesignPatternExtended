package creacionales.singleton;

import static java.lang.IO.println;

public class Singleton1 {

    private static Singleton1 instance;

    // Constructor privado para evitar la creación de instancias desde fuera de la clase
    private Singleton1() {}

    // Método estático para obtener la única instancia de la clase
    public static Singleton1 getInstance() {
        if (instance == null) {
            instance = new Singleton1();
        }
        return instance;
    }

    // Método de ejemplo para mostrar el funcionamiento del Singleton
    public void mostrarMensaje() {
        println("¡Hola! Soy un Singleton.");
    }

    // Guía. Relacionar el campo estático, el constructor privado y el control de identidad.
    static void main() {
        // Obtener la instancia del Singleton
        Singleton1 singleton = Singleton1.getInstance();
        Singleton1 singleton1 = Singleton1.getInstance();

        // Usar la instancia para llamar al método mostrarMensaje
        singleton.mostrarMensaje();
        singleton1.mostrarMensaje();

        if (singleton1 == singleton) {
            println("Es la misma instancia:");
            println("Instancia 1: " + singleton);
            println("Instancia 1: " + singleton1);
        } else {
            println("es diferente");
        }
    }
}
