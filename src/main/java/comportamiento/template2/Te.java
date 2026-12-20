package comportamiento.template2;

import static java.lang.IO.println;

// Clase concreta que implementa los métodos abstractos.

// Guía. Relación con BebidaConCafeina. En el diagrama, «extienden».
public class Te extends BebidaConCafeina {

    @Override
    void preparar() {
        println("Remojando el té");
    }

    @Override
    void agregarCondimentos() {
        println("Agregando limón");
    }
}
