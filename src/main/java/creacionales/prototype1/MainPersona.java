package creacionales.prototype1;

import static java.lang.IO.println;

public class MainPersona {

    // Guía. Explicar qué copia super.clone() cuando un campo mantiene una referencia.
    void main() throws CloneNotSupportedException {
        // Creamos una persona original
        Persona personaOriginal = new Persona("Juan");

        // Clonamos la persona original
        Persona personaClonada = (Persona) personaOriginal.clone();

        // Mostramos los nombres
        println("Persona original: " + personaOriginal.getNombre());
        println("Persona clonada: " + personaClonada.getNombre());

        // Modificamos el nombre de la persona clonada
        personaClonada.setNombre("Pedro");

        // Mostramos los nombres nuevamente para confirmar que la modificación no afecta a la original
        println("Persona original después de modificar el clon: " + personaOriginal.getNombre());
        println("Persona clonada después de modificarla: " + personaClonada.getNombre());
    }
}
