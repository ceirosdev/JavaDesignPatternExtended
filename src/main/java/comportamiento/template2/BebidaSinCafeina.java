package comportamiento.template2;

import static java.lang.IO.println;

// Clase abstracta que define el método plantilla.
public abstract class BebidaSinCafeina {

    // Método plantilla.
    public final void prepararReceta() {
        hervirAgua();
        preparar();
        servirEnTaza();
        agregarCondimentos();
    }

    // Métodos concretos.
    public void hervirAgua() {
        println("Hirviendo agua");
    }

    public void servirEnTaza() {
        println("Sirviendo en la taza");
    }

    // Métodos abstractos que deben ser implementados por las subclases.
    abstract void preparar();

    abstract void agregarCondimentos();
}
