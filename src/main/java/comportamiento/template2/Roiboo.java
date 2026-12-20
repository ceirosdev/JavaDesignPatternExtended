package comportamiento.template2;

import static java.lang.IO.println;

// Guía. Relación con BebidaSinCafeina. En el diagrama, «extiende».
public class Roiboo extends BebidaSinCafeina {

    @Override
    void preparar() {
        println("Mojando el roiboo");
    }

    @Override
    void agregarCondimentos() {
        println("Agregando azúcar");
    }
}
