package comportamiento.template2;

import static java.lang.IO.println;

// Guía. Relación con BebidaAlcoholica. En el diagrama, «extiende».
public class BrugalNaranja extends BebidaAlcoholica {

    @Override
    void preparar() {
        println("Sirviendo con hielo y echando fanta de naranja");
    }

    @Override
    void agregarCondimentos() {
        println("Agregando rodaja de naranja");
    }
}
