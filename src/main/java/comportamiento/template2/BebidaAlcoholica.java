package comportamiento.template2;

import static java.lang.IO.println;

// Clase abstracta que define el método plantilla.
public abstract class BebidaAlcoholica {

    // Método plantilla.
    public final void prepararReceta() {
        abriendoBotella();
        preparar();
        servirEnCopa();
        agregarCondimentos();
    }

    // Métodos concretos.
    public void abriendoBotella() {
        println("Abriendo la botella de alcohol");
    }

    public void servirEnCopa() {
        println("Sirviendo en la copa");
    }

    // Métodos abstractos que deben ser implementados por las subclases.
    abstract void preparar();

    abstract void agregarCondimentos();
}
