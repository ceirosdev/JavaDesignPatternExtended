package comportamiento.command;

import static java.lang.IO.println;

// Clase receptora
public class Light {

    // Métodos on() y off(): muestran el mensaje.
    public void on() {
        println("La luz está encendida");
    }

    public void off() {
        println("La luz está apagada");
    }
}
