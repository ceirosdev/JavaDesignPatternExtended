package retos.documentosmodalidad;

import static java.lang.IO.println;

public class Main {

    // Patrón Abstract Factory: agrupa en una fábrica por modalidad (distancia o
    // presencial) la creación de los dos documentos de la matrícula (confirmación y
    // justificante), para que el proceso de emisión use las mismas dos llamadas con
    // ambas modalidades y rechace una modalidad desconocida.
    void main() {
        EmisorMatricula emisor = new EmisorMatricula();

        emisor.emitir("distancia");
        emisor.emitir("presencial");
        try {
            emisor.emitir("hibrida");
        } catch (IllegalArgumentException e) {
            println(e.getMessage());
        }
    }
}
