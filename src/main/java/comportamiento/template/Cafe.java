package comportamiento.template;

import static java.lang.IO.println;

// Guía. Relación con BebidaConCafeina. En el diagrama, «extienden y definen los pasos
// variables».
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
