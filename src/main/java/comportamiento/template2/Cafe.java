package comportamiento.template2;

import static java.lang.IO.println;

// Guía. Relación con BebidaConCafeina. En el diagrama, «extienden».
public class Cafe extends BebidaConCafeina {

    @Override
    void preparar() {
        println("Filtrando el café");
    }

    @Override
    void agregarCondimentos() {
        println("Agregando azúcar y leche");
    }
}
