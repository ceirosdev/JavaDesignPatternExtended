package creacionales.factoryMethodPersona;

import static java.lang.IO.println;

// Implementación concreta de persona: profesor
// Guía. Relación con Persona. En el diagrama, «implementa».
class Profesor implements Persona {

    @Override
    public void accion() {
        println("El profesor da clases.");
    }
}
