package retos.avisobiblioteca;

import static java.lang.IO.println;

public class Main {

    // Patrón Builder: construye un aviso de biblioteca paso a paso con asunto obligatorio
    // y canal y prioridad opcionales en cualquier orden, aplica valores por defecto,
    // valida las entradas y produce avisos ya finalizados e inmutables.
    void main() {
        AvisoBuilder builder = new AvisoBuilder();

        Aviso devolucion = builder.asunto("Devolución").canal("pantalla").prioridad(3).construir();
        println(devolucion);

        Aviso prestamo = builder.asunto("Préstamo").construir();
        println(prestamo);

        Aviso reserva = builder.asunto("Reserva").canal("pantalla").construir();
        println(reserva);

        Aviso aviso = builder.asunto("Aviso").prioridad(2).construir();
        println(aviso);

        Aviso renovacion = builder.asunto("Renovación").prioridad(1).construir();
        println(renovacion);

        try {
            builder.asunto("").construir();
        } catch (IllegalArgumentException e) {
            println(e.getMessage());
        }

        try {
            builder.asunto("Aviso").prioridad(4).construir();
        } catch (IllegalArgumentException e) {
            println(e.getMessage());
        }
    }
}
