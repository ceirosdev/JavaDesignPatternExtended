package estructurales.decorator0;

import static java.lang.IO.println;

public class Main {
    // Guía. Reconstruir la salida siguiendo la concatenación de cada envoltorio.
    void main() {
        Mensaje mensaje = new MensajeBasico("****Pie de página*****");

        // Decorar el mensaje con un encabezado y un pie de página.
        Mensaje mensajeDecorado =
                new MensajeConEncabezado(
                        new MensajeConPiePagina(mensaje, "texto."), "****encabezado*****");

        println(mensajeDecorado.obtenerContenido());
    }
}
