package estructurales.decorator;

import static java.lang.IO.println;

public class Main {
    // Guía. Distinguir el orden de delegación del orden final de presentación.
    void main() {
        Mensaje mensaje = new MensajeBasico("¡Hola, mundo!");

        // Decorar el mensaje con un encabezado y un pie de página.
        Mensaje mensajeDecorado =
                new MensajeConResumen(
                        new MensajeConEncabezado(
                                new MensajeConPieDePagina(mensaje, "Saludos desde mi programa."),
                                "Mensaje importante:"),
                        "Resumen del mensaje:");

        println(mensajeDecorado.obtenerContenido());
    }
}
