package estructurales.facadebasicoPortatil;

import static java.lang.IO.println;

public class Main {
    // Guía. Comparar las secuencias de encendido y apagado en una interfaz reducida.
    void main() {
        FacadePortatil portatil = new FacadePortatil();

        portatil.encenderPortatil();
        println("******************");
        portatil.apagarPortatil();
    }
}
